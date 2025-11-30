package org.example.components;
import java.io.File;

public class FileHelper {
    public static boolean isFileDownloaded(String downloadDir, String fileNamePartial) {
        File folder = new File(downloadDir);
        File[] files = folder.listFiles();

        if (files == null) return false;

        for (File file : files) {
            if (file.getName().toLowerCase().contains(fileNamePartial.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}
