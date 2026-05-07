String annotation_dir = '/Volumes/data/KPMP/WSI/iteration1/Qupath_pathologist-done_DD/Qupath_pathologist/json_hovernet_nuclei/qupath_json/'
boolean use_annotation_dir = true
def server = getCurrentImageData().getServer()

String name = getCurrentServer().getMetadata().getName()
print(name)
name = name.lastIndexOf('.').with {it != -1 ? name[0..<it] : file.name}
print(name)

if (use_annotation_dir) {
jsonFilename = annotation_dir + File.separator + name + '.json'
} else {
jsonFilename = path + File.separator + name + '.json'
}

print(use_annotation_dir)
print(jsonFilename)

def gson = GsonTools.getInstance(true)

def json = new File(jsonFilename).text
//println json


// Read the annotations
def type = new com.google.gson.reflect.TypeToken<List<qupath.lib.objects.PathObject>>() {}.getType()
def deserializedAnnotations = gson.fromJson(json, type)

// Set the annotations to have a different name (so we can identify them) & add to the current image
// deserializedAnnotations.eachWithIndex {annotation, i -> annotation.setName('New annotation ' + (i+1))}   # --- THIS WON"T WORK IN CURRENT VERSION
addObjects(deserializedAnnotations)   