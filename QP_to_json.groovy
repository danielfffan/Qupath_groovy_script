import java.io.File;
import qupath.lib.objects.PathAnnotationObject;
import java.util.List;

String saveDirectory = "/Volumes/fanfanemory/KPMP/batch1/QC/2_David/qupath/json/";

// Get all annotation objects
List<PathAnnotationObject> annotations = getAnnotationObjects();

// Use all annotations (no filtering)
List<PathAnnotationObject> filteredAnnotations = annotations;

boolean prettyPrint = true;
def gson = GsonTools.getInstance(prettyPrint);

def server = getCurrentImageData().getServer();
String name2 = getCurrentServer().getMetadata().getName();

// Handle file naming safely
int dotIndex = name2.lastIndexOf('.');
String name = (dotIndex != -1) ? name2.substring(0, dotIndex) : name2;

String path = saveDirectory + "/" + name + ".json";

// Save all annotations
new File(path).write(gson.toJson(filteredAnnotations));

print("Saved annotations to: " + path);