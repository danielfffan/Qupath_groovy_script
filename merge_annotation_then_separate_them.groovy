import qupath.lib.objects.PathObjects
import qupath.lib.roi.GeometryTools
import org.locationtech.jts.operation.union.UnaryUnionOp

// Get all annotations with class TE+TL
def annotations = getAnnotationObjects().findAll {
    it.getPathClass() != null &&
    it.getPathClass().toString() == 'TE+TL'
}

if (annotations.isEmpty()) {
    print 'No TE+TL annotations found.'
    return
}

// Convert ROIs to geometries
def geometries = annotations.collect {
    GeometryTools.roiToGeometry(it.getROI())
}

// Merge all geometries
def mergedGeometry = UnaryUnionOp.union(geometries)

// Convert merged geometry back to ROI
def mergedROI = GeometryTools.geometryToROI(
    mergedGeometry,
    annotations[0].getROI().getImagePlane()
)

// Remove old annotations
removeObjects(annotations, true)

// Separate merged geometry into individual annotations
def pathClass = getPathClass('TE+TL')

if (mergedGeometry.getNumGeometries() > 1) {

    for (int i = 0; i < mergedGeometry.getNumGeometries(); i++) {

        def geom = mergedGeometry.getGeometryN(i)

        def roi = GeometryTools.geometryToROI(
            geom,
            annotations[0].getROI().getImagePlane()
        )

        def newAnnotation = PathObjects.createAnnotationObject(roi, pathClass)
        addObject(newAnnotation)
    }

} else {

    def newAnnotation = PathObjects.createAnnotationObject(mergedROI, pathClass)
    addObject(newAnnotation)
}

// Refresh hierarchy
fireHierarchyUpdate()

print 'Finished merging and separating TE+TL annotations.'