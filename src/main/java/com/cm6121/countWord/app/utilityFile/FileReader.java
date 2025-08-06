package com.cm6121.countWord.app.utilityFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileReader {

    /**
     * This method is used in several tests to return a list of files that is contained in a folder
     * This method should not be changed.
     *
     * @param folder String that represent the path of the folder that we want the list of files
     * @return a array of files
     */
    public static File[] getResourceFolderFiles(String folder) {
        return new File(folder).listFiles();
    }

    public List<String> readFile(String... pathDocument) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String i : pathDocument) {
            stringBuffer.append(i);
            stringBuffer.append("/");
        }

        Path p = Paths.get(System.getProperty("user.home"), stringBuffer.toString());
        List<String> strings = null;
        try {
            strings = Files.readAllLines(p);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return strings;
    }


}
