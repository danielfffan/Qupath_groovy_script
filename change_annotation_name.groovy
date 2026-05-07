// Loop through all annotations
getAnnotationObjects().each { annotation ->

    // Get current classification
    def currentClass = annotation.getPathClass()

    // Check if the annotation name/class contains 'Tubule'
    if (currentClass != null && currentClass.toString().contains('Tubule')) {

        // Change classification to 'TE+TL'
        annotation.setPathClass(getPathClass('TE+TL'))
    }
}

// Refresh QuPath viewer
fireHierarchyUpdate()