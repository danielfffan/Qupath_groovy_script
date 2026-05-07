def newClass = getPathClass("Tubule")

getAnnotationObjects().each { annotation ->
    if (annotation.getPathClass().equals(null))
        annotation.setPathClass(newClass)
        }
        
println("Done!")