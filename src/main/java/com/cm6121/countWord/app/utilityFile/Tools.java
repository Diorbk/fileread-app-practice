package com.cm6121.countWord.app.utilityFile;
import java.io.File;
import java.util.*;

public class Tools {

    /**
     * This method fetches title and creation date of the document.
     * @param text
     * @return returns the fetched info.
     */
    public Document getInfo(List<String> text) {
        Document info = null;
        if (text.size() > 0) {
            info = new Document();
            for (String i : text) {
                String[] pieces = i.split(",");
                info.setTitle(pieces[0].trim());
                info.setDate(pieces[pieces.length - 1].trim());
            }
        } else {
            System.out.println("error parsing");
        }
        return info;
    }

    /**
     * This method cleans the incoming text, it removes punctuation and replaces it with whitespace.
     * @param text Parameter passed to be cleaned
     * @return returns the cleaned text
     */
    public String cleanText(String text) {
        if (text != null) {
            text = text.replaceAll("\\p{P}", " ");
            text = text.replaceAll("\\s{2}", " ");
            text = text.toLowerCase();
            text = text.replaceAll("TRUE","true");
            text = text.replaceAll("FALSE","false");

        }
        return text;
    }

    /**
     * This method gets the word and number of time it occured into a hashmap variable.
     * @param text
     * @return
     */
    public HashMap<String, Integer> getQuantities(String text) {
        HashMap<String, Integer> wordsAndQuantity = new HashMap<>();
        if (text != null) {
            String[] listOfWords = text.split(" ");
            for (String i : listOfWords) {
                if (i.length() > 1) {
                    if (wordsAndQuantity.containsKey(i)) {
                        wordsAndQuantity.put(i, wordsAndQuantity.get(i) + 1);
                    } else {
                        wordsAndQuantity.put(i, 1);
                    }
                }
            }
        }
        return wordsAndQuantity;
    }

    /**
     * This method takes the sorted keys and values and prints them using loop.
     * @param map
     * @param <K>
     * @param <V>
     */
    public <K, V> void printMap(Map<K, V> map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            System.out.println("The word: '" + entry.getKey() + "' occurred " + entry.getValue() + " times");
        }
    }

    /**
     * This method counts how many times the word has occurred.
     * @param text
     * @param word
     * @return
     */
    public int instanceCounter(String text, String word) {
        int x = 0;
        String[] listOfWords = text.split(" ");
        for (String i : listOfWords) {
            if (i.equals(word)) {
                x++;
            }
        }
        return x;
    }

    /**
     * This method sorts the list.
     * @param hash
     * @return
     */
    public HashMap<String, Integer> ascendingOrder(HashMap<String, Integer> hash) {
        List<Map.Entry<String, Integer>> list = new LinkedList<>(hash.entrySet());

        Collections.sort(list, Comparator.comparing(Map.Entry::getValue));
        HashMap<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> i : list) {
            sortedMap.put(i.getKey(), i.getValue());
        }
        return sortedMap;
    }

    /**
     * This method sorts the list in the descending order.
     * @param hash
     * @return
     */
    public List decendingOrder(HashMap<String, Integer> hash) {
        ascendingOrder(hash);
        List<Map.Entry<String, Integer>> list = new LinkedList<>(hash.entrySet());
        Collections.reverse(list);

        return list;
    }

    /**
     * This method lists out the top 20 words in the entire corpus.
     * @param theList
     */
    public void printTopList(List<String> theList) {
        String[] words;
        String temp = theList.toString();
        if (theList.size() > 0) {
            temp = temp.replaceAll(",", "=");
            temp = temp.replaceAll("\\[", " ").trim();
            temp = temp.replaceAll("]", " ").trim();
            temp = temp.replaceAll("\\s{3}", " ");
            temp = temp.replaceAll("\\s{2}", " ");
            temp = temp.toLowerCase();
            words = temp.split("=");
            int f = 0;
            for (int i = 0; i < words.length - 1; i = i + 2) {
                cleanText(words[i]);
                cleanText(words[i + 1]);
                if (f == 0) {
                    System.out.println("The word: '" + words[i] + " ' occurs " + words[i + 1] + " times");
                } else {
                    System.out.println("The word: '" + words[i] + " ' occurs " + words[i + 1] + " times");
                }
                f++;

                //Ensures it doesnt exceed 20 words.
                if (f > 19) {
                    break;
                }

            }
        } else {
            System.out.println("broke");
        }
    }

    /**
     * This method renames the csv files in the directory.
     * @param stackTrace
     * @param myDirectory
     */
    public void reName(String stackTrace, String myDirectory) {

        FileReader fr = new FileReader();
        Tools tools = new Tools();
        File otherDirsList2 = new File(stackTrace);
        String allWordsList[] = otherDirsList2.list();
        File otherDirsList = new File(System.getProperty("user.home") + myDirectory);
        String contents[] = otherDirsList.list();

        for (int i = 0; i < allWordsList.length; i++) {
            File file = new File(stackTrace + allWordsList[i]);
            List<String> fileq = fr.readFile(myDirectory + "/" + contents[i]);
            Document info = tools.getInfo(fileq);
            String docName = info.getTitle();
            docName = docName.replaceAll(" ","_");
            File newName = new File(stackTrace + docName + "_allWords.csv");

            boolean f = file.renameTo(newName);
            while(f == false){
                new File(stackTrace + allWordsList[i]);
                fileq = fr.readFile(myDirectory + "/" + contents[i]);
                info = tools.getInfo(fileq);
                docName = info.getTitle();
                docName = docName.replaceAll(" ","_");
                newName = new File(stackTrace + docName + "_allWords.csv");
                f = file.renameTo(newName);
            }
        }
    }
}

