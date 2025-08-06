package com.cm6121.countWord.app;
import com.cm6121.countWord.app.utilityFile.FileReader;
import com.cm6121.countWord.app.utilityFile.Document;
import com.cm6121.countWord.app.utilityFile.Tools;
import com.cm6121.countWord.app.utilityFile.WriterCSV;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Application {
    private static Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        String documentToRead = ClassLoader.getSystemClassLoader().getResource("FolderDocumentsToRead").getPath();
        System.out.println("The counting words application");

        FileReader fileReader = new FileReader();
        Scanner input = new Scanner(System.in);
        Tools tools = new Tools();
        WriterCSV write = new WriterCSV();

        boolean continues = true;
        String rawText = null;
        String[] pieces = null;

        String Directory = "";
        String[] dirWords = documentToRead.split("/");
        for (int x = 4; x < dirWords.length; x++) {
            Directory = Directory + "/" + dirWords[x];
        }
        Directory = Directory + "/";
        Directory = Directory.replaceAll("%20", " ");
        write.deleteDirectory();

        String stackTrace = write.createDirectory();
        try {
            write.creation(stackTrace, Directory);
        } catch (IOException e) {
            e.printStackTrace();
        }
        write.writeToIndiv(stackTrace, Directory);
        tools.reName(stackTrace, Directory);
        write.createAllWords(stackTrace);
        write.writeToAllWords(stackTrace, Directory);

        do {
            int answer;
            answer = 0;
            do {
                try {
                    //choice menu for user
                    System.out.println("1. Display the names and the number of documents\n" +
                            "2. Display the number of occurrences of the words for each document\n" +
                            "3. Display the number of occurrences of a specified word in each document\n" +
                            "4. Display the number of occurrences for the top 20 words in the whole corpus\n" +
                            "Please input your choice: ");
                    String userInput = input.nextLine();

                    //convert user input to integer
                    int intInput = Integer.parseInt(userInput);
                    //input validation
                    if (intInput < 1 | intInput > 4) {
                        System.out.println("Choice must be between 1 - 4");
                    } else {
                        answer = intInput;
                    }
                } catch (NumberFormatException e) {
                    // if user input is not a number
                    System.out.println("Choice must be a number");
                }
            } while (answer == 0);

            /**
             * Option 1
             * Display the name and the number of documents.
             */
            if (answer == 1) {

                File directoryPath = new File(System.getProperty("user.home") + Directory);
                String contents[] = directoryPath.list();
                System.out.println("Number of files in directory is " + contents.length);

                for (int i = 0; i < contents.length; i++) {
                    List<String> file = fileReader.readFile(Directory + "/" + contents[i]);
                    Document inf = tools.getInfo(file);
                    System.out.println("file name: " + contents[i] + ", title: " + inf.getTitle() + ", creation: " + inf.getDate());
                }
                continues = runAgain(continues);
            }

            /**
             * Option 2
             * Display the number of occurrences of the words for each document.
             */
            if (answer == 2) {

                File directoryPath = new File(System.getProperty("user.home") + Directory);
                String contents[] = directoryPath.list();

                for (int i = 0; i < contents.length; i++) {
                    List<String> file = fileReader.readFile(Directory + "/" + contents[i]);
                    for (String j : file) {
                        pieces = j.split(",");
                    }
                    for (int k = 1; k < pieces.length - 1; k++) {
                        rawText = rawText + pieces[k];
                    }
                    String cleanText = tools.cleanText(rawText);
                    HashMap<String, Integer> words = tools.getQuantities(cleanText);
                    HashMap<String, Integer> sortedWords = tools.ascendingOrder(words);
                    System.out.println("In " + contents[i] + ":");
                    tools.printMap(sortedWords);
                    rawText = "";
                }
                continues = runAgain(continues);
            }

            /**
             * Option 3
             * Display the number of occurrences of a specified word in each document.
             */
            if (answer == 3) {

                int total = 0;
                File directoryPath = new File(System.getProperty("user.home") + Directory);
                String contents[] = directoryPath.list();
                System.out.println("Please enter the word: ");
                String word = input.nextLine();

                for (int i = 0; i < contents.length; i++) {
                    List<String> file = fileReader.readFile(Directory + "/" + contents[i]);
                    for (String j : file) {
                        String pieces2[];
                        pieces2 = j.split(",");
                        pieces2[0] = "";
                        pieces2[pieces2.length - 1] = "";
                        pieces = pieces2;

                    }
                    for (int k = 0; k < pieces.length; k++) {
                        rawText = rawText + pieces[k];
                    }
                    String cleanText = tools.cleanText(rawText);
                    int ans = tools.instanceCounter(cleanText, word);
                    total = total + ans;
                    System.out.println("The Number of times the word '" + word + "' occurs in " + contents[i] + " is " + ans);
                    rawText = "";
                }
                System.out.println("The Number of times the word '" + word + "' occurs in the entire corpus is " + total);
                continues = runAgain(continues);
            }

            /**
             * Option 4
             * Display the number of occurrences for each word in the whole corpus.
             */
            if (answer == 4) {

                File directoryPath = new File(System.getProperty("user.home") + Directory);
                String contents[] = directoryPath.list();

                for (int i = 0; i < contents.length; i++) {
                    List<String> file = fileReader.readFile(Directory + "/" + contents[i]);
                    for (String j : file) {
                        String pieces2[];
                        pieces2 = j.split(",");
                        pieces2[0] = "";
                        pieces2[pieces2.length - 1] = "";
                        pieces = pieces2;
                        for (int k = 0; k < pieces.length; k++) {
                            rawText = rawText + pieces[k];

                        }
                    }
                }

                String cleanText = tools.cleanText(rawText);
                HashMap<String, Integer> words = tools.getQuantities(cleanText);
                HashMap<String, Integer> sortedWords = tools.ascendingOrder(words);
                List reversed = tools.decendingOrder(sortedWords);

                System.out.println("Top 20 words and number of instances of them in the entire corpus");
                tools.printTopList(reversed);
                continues = runAgain(continues);
            }

        } while (continues == true);
    }

    /**
     * This is the run again method.
     * It asks the user if they want to continue using the application.
     * @param result
     * @return reutrns the result of the method
     */
    public static boolean runAgain(boolean result) {
        String ans;
        boolean correct = false;
        do {
            System.out.println("Would You Like to Continue Using the Application (y/n):");
            Scanner input = new Scanner(System.in);
            ans = input.nextLine();
            ans = ans.toLowerCase();
            if (ans.equals("y") || ans.equals("n")) {
                correct = true;

                if (ans.equals("y")) {
                    result = true;
                } else {
                    result = false;
                    logger.info("Application closing");
                }

            } else {
                System.out.println("Please enter 'y' or 'n' ");
            }

        } while (!correct);
        return result;
    }

}