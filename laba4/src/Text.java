
import java.util.ArrayList;
import java.util.List;

/**
 * Клас Text представляє текст, який складається з масиву речень.
 */
public class Text {
    private List<Sentence> sentences = new ArrayList<>();

    public Text(String rawText) {
        // Замінюємо кілька пробілів або табуляцій одним пробілом
        rawText = rawText.replaceAll("\\s+", " ");
        String[] parts = rawText.split("(?<=[.!?])\\s*");
        for (String s : parts) {
            if (!s.isEmpty()) {
                sentences.add(new Sentence(s));
            }
        }
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s).append(" ");
        }
        return sb.toString().trim();
    }
}
