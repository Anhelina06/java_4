import java.util.ArrayList;
import java.util.List;

/**
 * Клас Word представляє слово, яке складається з об’єктів типу Letter.
 */
public class Word {
    private List<Letter> letters = new ArrayList<>();

    public Word(String word) {
        for (char c : word.toCharArray()) {
            letters.add(new Letter(c));
        }
    }

    public String getWord() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l);
        }
        return sb.toString();
    }

    public String toLowerCase() {
        return getWord().toLowerCase();
    }

    public String toUpperCase() {
        return getWord().toUpperCase();
    }

    @Override
    public String toString() {
        return getWord();
    }
}
