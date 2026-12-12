import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {
    private static int invalidLines = 0;

    public static void main(String[] args) {
        ArrayList<Integer> scores = readScores("scores.txt");
        double avg = calculateAverage(scores);
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }

        writeReport(scores, avg, highest, lowest, "report.txt");
    }

    // Read valid scores and skip blank or invalid lines.
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidLines = 0;
        int lineNumber = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);
                    if (score < 0 || score > 100) {
                        invalidLines++;
                        System.out.println("Warning: line " + lineNumber
                                + " is outside 0-100: " + line);
                    } else {
                        scores.add(score);
                    }
                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.out.println("Warning: line " + lineNumber
                            + " is not an integer: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading " + filename + ": " + e.getMessage());
        }
        return scores;
    }

    // Return zero when there are no valid scores.
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Count grades, then write and print the same summary.
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        String report = "=== Grade Analysis Report ===\n";
        report += String.format("%-24s %d%n", "Total scores processed:", scores.size());
        report += String.format("%-24s %d%n", "Invalid lines skipped:", invalidLines);

        if (scores.isEmpty()) {
            report += "\nNo valid scores found.\n";
            report += String.format("%-24s %.2f%n", "Average score:", avg);
            report += String.format("%-24s %s%n", "Highest score:", "N/A");
            report += String.format("%-24s %s%n", "Lowest score:", "N/A");
        } else {
            report += String.format("%n%-24s %.2f%n", "Average score:", avg);
            report += String.format("%-24s %d%n", "Highest score:", high);
            report += String.format("%-24s %d%n", "Lowest score:", low);
        }

        report += "\nGrade distribution:\n";
        report += String.format("  %-18s %d%n", "A (90-100):", countA);
        report += String.format("  %-18s %d%n", "B (80-89):", countB);
        report += String.format("  %-18s %d%n", "C (70-79):", countC);
        report += String.format("  %-18s %d%n", "D (60-69):", countD);
        report += String.format("  %-18s %d%n", "F (below 60):", countF);

        System.out.print(report);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(report);
        } catch (IOException e) {
            System.out.println("Error writing " + outputFile + ": " + e.getMessage());
        }
    }
}
