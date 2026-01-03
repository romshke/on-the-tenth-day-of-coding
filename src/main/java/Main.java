import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<String> parseBeats(File file) {
        List<String> beatsList = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                if (line.isBlank()) {
                    break;
                }

                beatsList.add(line.replaceAll(",", ""));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return beatsList;
    }

    static int findLongestContiguousSequence(List<String> beatsList) {
        String beat = beatsList.getFirst();

        for (int i = 0; i < beat.length(); i++) {
            for (int j = 0; j < i; j++) {
                boolean isContiguousSequence = true;
                String currentSequence = beat.substring(j, beat.length() - i + j);

                for (int k = 1; k < beatsList.size(); k++) {
                    isContiguousSequence &= beatsList.get(k).contains(currentSequence);
                }

                if (isContiguousSequence) {
                    System.out.println(currentSequence);
                    return currentSequence.length();
                }
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        File file = new File("src/main/resources/hyperskill-dataset-119179939.txt");
        System.out.println(findLongestContiguousSequence(parseBeats(file)));
    }
}
