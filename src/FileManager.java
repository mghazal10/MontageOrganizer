import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class FileManager {
    private String targetPath;

    public FileManager(String targetPath) {
        this.targetPath = targetPath;
    }

    // دالة الفرز وإنشاء المجلدات
    public void startSorting() {
        File sourceFolder = new File(targetPath);
        File[] files = sourceFolder.listFiles();
        
        if (files == null) return;

        File videoDir = new File(sourceFolder, "Videos");
        File audioDir = new File(sourceFolder, "Audio");
        File imageDir = new File(sourceFolder, "Images");

        for (File f : files) {
            if (f.isFile()) {
                // استخدام كلاس MediaFile لمعرفة النوع
                MediaFile mediaFile = new MediaFile(f);
                String ext = mediaFile.getFileType();
                
                try {
                    // فرز الفيديوهات
                    if (ext.equals(".mp4") || ext.equals(".mov")) {
                        if (!videoDir.exists()) videoDir.mkdir();
                        Files.move(f.toPath(), new File(videoDir, f.getName()).toPath(), StandardCopyOption.REPLACE_EXISTING);
                    } 
                    // فرز الصوتيات
                    else if (ext.equals(".mp3") || ext.equals(".wav")) {
                        if (!audioDir.exists()) audioDir.mkdir();
                        Files.move(f.toPath(), new File(audioDir, f.getName()).toPath(), StandardCopyOption.REPLACE_EXISTING);
                    } 
                    // فرز الصور
                    else if (ext.equals(".jpg") || ext.equals(".png")) {
                        if (!imageDir.exists()) imageDir.mkdir();
                        Files.move(f.toPath(), new File(imageDir, f.getName()).toPath(), StandardCopyOption.REPLACE_EXISTING);
                    }
                } catch (Exception e) {
                    System.out.println("حدث خطأ في نقل ملف: " + f.getName());
                }
            }
        }
        System.out.println("System.out.println(\"Files sorted successfully! Check your folder.\");");
    }
}