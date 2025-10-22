import java.util.*;
class main {

    public static void main(String[] args) {
        try {
            String inputText = """
                    Java is a popular programming language used by millions of developers. 
                    Python is known for its simplicity and readability. 
                    Java and Python are both powerful languages used in data science and web development. 
                    C++ is often used for system software and high-performance applications. 
                    Java is widely used in Android development and enterprise systems. 
                    Many beginners start learning programming with Python because it is easy to read and write. 
                    C++ offers great control over memory and system resources.
                    """;

            Text text = new Text(inputText);

            List<Sentence> sentences = text.getSentences();
            if (sentences.isEmpty()) {
                throw new IllegalArgumentException("Текст не містить речень!");
            }

            List<Set<String>> wordSets = new ArrayList<>();
            for (Sentence s : sentences) {
                wordSets.add(s.getUniqueWordsLowerCase());
            }

            int maxCount = 0;
            List<Sentence> relatedSentences = new ArrayList<>();
            Set<String> commonWords = new HashSet<>();

            for (int i = 0; i < wordSets.size(); i++) {
                int count = 1;
                List<Sentence> tempGroup = new ArrayList<>();
                tempGroup.add(sentences.get(i));
                Set<String> currentCommon = new HashSet<>();

                for (int j = i + 1; j < wordSets.size(); j++) {
                    Set<String> intersection = new HashSet<>(wordSets.get(i));
                    intersection.retainAll(wordSets.get(j));
                    if (!intersection.isEmpty()) {
                        count++;
                        tempGroup.add(sentences.get(j));
                        currentCommon.addAll(intersection);
                    }
                }

                if (count > maxCount) {
                    maxCount = count;
                    relatedSentences = tempGroup;
                    commonWords = currentCommon;
                }
            }

            System.out.println("Найбільша кількість речень з однаковими словами: " + maxCount);
            System.out.println("\nРечення, що мають спільні слова:");
            for (Sentence s : relatedSentences) {
                System.out.println("- " + s);
            }

            System.out.println("\nСпільні слова: " + commonWords);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Непередбачена помилка: " + e.getMessage());
        }
    }
}
