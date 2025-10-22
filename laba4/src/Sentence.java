import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Клас Sentence представляє речення, що складається зі слів та розділових знаків.
 */
public class Sentence {
    private List<Word> words = new ArrayList<>();
    private List<PunctuationMark> punctuationMarks = new ArrayList<>();

    public Sentence(String sentence) {
        String[] wordParts = sentence.trim().split("\\W+");
        for (String w : wordParts) {
            if (!w.isEmpty()) {
                words.add(new Word(w));
            }
        }

        for (char c : sentence.toCharArray()) {
            if (",.!?;:".indexOf(c) != -1) {
                punctuationMarks.add(new PunctuationMark(c));
            }
        }
    }

    public Set<String> getUniqueWordsLowerCase() {
        Set<String> set = new HashSet<>();
        for (Word w : words) {
            set.add(w.toLowerCase());
        }
        return set;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Word w : words) {
            sb.append(w).append(" ");
        }
        for (PunctuationMark p : punctuationMarks) {
            sb.append(p);
        }
        return sb.toString().trim();
    }
}
