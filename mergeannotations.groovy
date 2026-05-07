//Select the objects where the class was manually changed and merge them
def cortex = getPathClass('Cortex_0')
def ifta = getPathClass('IFTA_0')
def preifta = getPathClass('PRE_IFTA_0')

selectObjectsByClassification("Cortex_0");
mergeSelectedAnnotations();
getSelectedObjects()[0].setPathClass(cortex)

selectObjectsByClassification("IFTA_0");
mergeSelectedAnnotations();
getSelectedObjects()[0].setPathClass(ifta)

selectObjectsByClassification("PRE_IFTA_0");
mergeSelectedAnnotations();
getSelectedObjects()[0].setPathClass(preifta)