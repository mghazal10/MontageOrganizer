import java.io.File;

public class MediaFile {
    private String fileName;
    private String fileType;
    private File fileObject;

    // مُنشئ الكلاس (Constructor)
    public MediaFile(File fileObject) {
        this.fileObject = fileObject;
        this.fileName = fileObject.getName();
        this.fileType = extractExtension(this.fileName);
    }

    // دالة لمعرفة نوع الملف (امتداده)
    private String extractExtension(String name) {
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return ""; 
        }
        return name.substring(lastIndexOf).toLowerCase();
    }

    public String getFileType() {
        return fileType;
    }

    public File getFileObject() {
        return fileObject;
    }
}