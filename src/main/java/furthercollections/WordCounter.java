package furthercollections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Unique Word counter using a HashMap.
 */
public class WordCounter {

    private final Map<String, Integer> wordMap = new HashMap<>();

    private void addWord(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }

        if (wordMap.containsKey(word)) {
            wordMap.put(word, wordMap.get(word) + 1);
        } else {
            wordMap.put(word, 1);
        }
    }

    public void addSentence(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return;
        }

        String[] words = sentence.split(" ");

        for (String word : words) {
            addWord(word);
        }
    }

    public Map<String, Integer> getWordMap() {
        return Collections.unmodifiableMap(wordMap);
    }

    public void outputResults() {
        for (String word : wordMap.keySet()) {
            System.out.println(word + " : " + wordMap.get(word));
        }
    }
}
