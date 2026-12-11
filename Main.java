import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        FileManager = filemanager = new FileManager();

        System.out.print("AI Writing Pattern Detector\n");
        System.out.print("Enter text file name: ");
        String fileName = scanner.nextLine();

        if (!fileManager.readFile(fileName)) {
            scanner.close();
            return;
        }

        int choice = 0;
        while (choice !=8) {

            System.out.print("MAIN MENU");
            System.out.print("1. Count total words");
            System.out.print("2. Count unique words");
            System.out.print("3. Display most frequent words");
            System.out.print("4. Search for a word");
            System.out.print("5. Display sentence statistics");
            System.out.print("6. Detect AI patterns and repeated phrases");
            System.out.print("7. Display final report");
            System.out.print("8. Exit");

            System.out.print("Enter your choice: ");
            choice = scenner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Total words: " + wordAnalyzer.countWords());

            } else if (choice == 2) {
                System.out.println("Unique words: " + wordAnalyzer.countUniqueWords());

            } else if (choice == 3) {
                wordAnalyzer.mostFrequentWords();

            } else if (choice == 4) {
                System.out.print("Enter a word to search: ");
                String word = scanner.nextLine();

                System.out.println("Occurrences: " + wordAnalyzer.searchWord(word));

            } else if (choice == 5) {
                System.out.println("Total sentences: " + wordAnalyzer.countSentences());
                System.out.println("Average sentence length: " + wordAnalyzer.averageSentenceLength());

            } else if (choice == 6) {
                patternDetector.detectAIPatterns();
                patternDetector.findRepeatedPhrases();

            } else if (choice == 7) {
                reportGenerator.generateReport();
                reportGenerator.displayResults();

            } else if (choice == 8) {
                System.out.println("Exiting program.");

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
        }

    }
}
