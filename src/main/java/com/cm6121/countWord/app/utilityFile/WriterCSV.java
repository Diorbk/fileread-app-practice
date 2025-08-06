package com.cm6121.countWord.app.utilityFile;
import com.opencsv.CSVWriter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Method that will create a directory in your root folder and return the directory as a String.
 * The CSV files that you are saving are expected to be in this path.
 */

public class WriterCSV {

    /**
     * This method creates a folder for the csv files to be stored
     * @return returns the file path
     */
    public String createDirectory() {
        String pathFile = System.getProperty("user.home") + "/StudentCSVSaved/";
        File dir = new File(pathFile);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return pathFile;
    }

    /**
     * This method deletes the contents of the directory if there are any
     */
    public void deleteDirectory() {
        File pathFile = new File(System.getProperty("user.home") + "/StudentCSVSaved/");
        File filesList[] = pathFile.listFiles();
        for (File file : filesList) {
            if (file.isFile()) {
                file.delete();
            }
        }
    }

    /**
     *
     * @param stuSave
     * @param otherDir
     * @throws IOException
     */
    public void creation(String stuSave, String otherDir) throws IOException {
        File otherDirsList = new File(System.getProperty("user.home") + otherDir);
        String contents[] = otherDirsList.list();
        for (int i = 0; i < contents.length; i++) {
            int x = 0;
            String[] name = contents[i].split("\\.");
            File file = new File(stuSave + name[x] + "_allWords.csv");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * This method
     * @param stuSave
     * @param otherDirectory
     */
    public void writeToIndiv(String stuSave, String otherDirectory) {
        File otherDirsList = new File(System.getProperty("user.home") + otherDirectory);
        String contents[] = otherDirsList.list();
        FileReader reader = new FileReader();
        Tools tools = new Tools();
        String rawText = null;
        String[] pieces = null;
        CSVWriter writer;
        File otherDirsList2 = new File(stuSave);
        String allWordsList[] = otherDirsList2.list();
        try {
            for (int i = 0; i < allWordsList.length; i++) {
                writer = new CSVWriter(new FileWriter(stuSave + allWordsList[i]));
                List<String> file = reader.readFile(otherDirectory + "/" + contents[i]);
                Document inf = tools.getInfo(file);
                String line1[] = {inf.getTitle(), inf.getDate()};
                writer.writeNext(line1);
                writer.flush();
                for (String j : file) {
                    pieces = j.split(",");
                }
                for (int k = 1; k < pieces.length - 1; k++) {
                    rawText = rawText + pieces[k];
                }
                String unpuncText = tools.cleanText(rawText);
                HashMap<String, Integer> words = tools.getQuantities(unpuncText);
                HashMap<String, Integer> sortedWords = tools.ascendingOrder(words);
                for (Map.Entry<String, Integer> entry : sortedWords.entrySet()) {
                    String[] line2 = {entry.getKey(), entry.getValue().toString()};
                    writer.writeNext(line2);
                    writer.flush();
                }
                rawText = "";
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * This method creates a csv file for all the documents.
     * This is where info of all documents will be stored.
     * @param stuSave
     */
    public void createAllWords(String stuSave) {
        File allWordDoc = new File(stuSave + "CSVAllDocuments_allWords.csv");
        if (!allWordDoc.exists()) {
            try {
                allWordDoc.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * This method
     * @param stuSave
     * @param myDirectory
     */
    public void writeToAllWords(String stuSave, String myDirectory) {
        File otherDirsList = new File(System.getProperty("user.home") + myDirectory);
        String contents[] = otherDirsList.list();
        FileReader reader = new FileReader();
        String pieces2[] = null;
        String rawText = null;
        Tools tools = new Tools();
        File allWordDoc = new File(stuSave + "CSVAllDocuments_allWords.csv");

        try {
            CSVWriter writer = new CSVWriter(new FileWriter(allWordDoc));
            for (int i = 0; i < contents.length; i++) {
                List<String> file = reader.readFile(myDirectory + "/" + contents[i]);
                for (String j : file) {
                    pieces2 = j.split(",");
                }
                pieces2[0] = "";
                pieces2[pieces2.length -1] = "";
                for (int k = 0; k < pieces2.length; k++) {
                    rawText = rawText + pieces2[k];
                }
                pieces2 = null;
            }
            String cleanText = tools.cleanText(rawText);
            HashMap<String, Integer> words = tools.getQuantities(cleanText);
            HashMap<String, Integer> sortedWords = tools.ascendingOrder(words);
            List reversed = tools.decendingOrder(sortedWords);
            String[] atoms;
            String temp = reversed.toString();
            if (reversed.size() > 0) {
                temp = temp.replaceAll(",", "=");
                temp = temp.replaceAll("\\[", " ").trim();
                temp = temp.replaceAll("]", " ").trim();
                temp = temp.replaceAll("\\s{3}", " ");
                temp = temp.replaceAll("\\s{2}", " ");
                temp = temp.toLowerCase();
                atoms = temp.split("=");

                for (int i = 0; i < atoms.length - 1; i = i + 2) {
                    atoms[i] = atoms[i].trim();
                    String[] line3 = {atoms[i], atoms[i + 1]};
                    writer.writeNext(line3);
                    writer.flush();

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}