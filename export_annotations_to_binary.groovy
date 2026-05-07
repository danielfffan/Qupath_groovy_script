def imageData = getCurrentImageData()

// Define output path (relative to project)
def outputDir_cortex = buildFilePath('/Volumes/data/Neptune/cortex_QC/test')
//mkdirs(outputDir_cortex)
def name = GeneralTools.getNameWithoutExtension(imageData.getServer().getMetadata().getName())
def path_cortex = buildFilePath(outputDir_cortex, name + "_cortex.png")

// Define how much to downsample during export (may be required for large images)
double downsample = 16

// Create an ImageServer where the pixels are derived from annotations
def labelServer_cortex = new LabeledImageServer.Builder(imageData)
  .backgroundLabel(255, ColorTools.BLACK) // Specify background label (usually 0 or 255)
  .downsample(downsample)    // Choose server resolution; this should match the resolution at which tiles are exported
  .addLabel('Cortex_QCed', 0)      // Choose output labels (the order matters!)
  .multichannelOutput(false) // If true, each label refers to the channel of a multichannel binary image (required for multiclass probability)
  .build()
  

// Write the image
writeImage(labelServer_cortex, path_cortex)
