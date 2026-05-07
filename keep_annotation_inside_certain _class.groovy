// Get objects within newROI annotation
def parentAnno = getAnnotationObjects().findAll{it.getPathClass() == getPathClass("Cortex_need_reg")}
def parentROI = parentAnno[0].getROI() // for now works when you only have one newROI
def annotations = getCurrentHierarchy().getObjectsForROI(null, parentROI) // null to get all objects, otherwise specify classname by using below line 
// def annotations = getCurrentHierarchy().getObjectsForROI(qupath.lib.objects.PathAnnotationObject, parentROI).findAll{it.getPathClass() == getPathClass("className")}

// Delete all annotations
clearAnnotations()

// Restore the annotations identified within newROI
addObjects(annotations)