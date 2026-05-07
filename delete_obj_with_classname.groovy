//Clean up objects with certain class name
def Cortex = getAnnotationObjects().findAll{it.getPathClass() == getPathClass("Cortex_QCed")}
def ifta = getAnnotationObjects().findAll{it.getPathClass() == getPathClass("IFTA")}
def preifta = getAnnotationObjects().findAll{it.getPathClass() == getPathClass("PRE_IFTA")}
def Cortex_need_reg = getAnnotationObjects().findAll{it.getPathClass() == getPathClass("Cortex_need_reg")}

removeObjects(Cortex, true)
removeObjects(ifta, true)
removeObjects(preifta, true)
removeObjects(Cortex_need_reg, true)