import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * ================================================================
 *  TASK 2 — STUDENT GRADE CALCULATOR
 *  Features:
 *   1. Input marks (out of 100) for each subject
 *   2. Calculate Total Marks
 *   3. Calculate Average Percentage
 *   4. Grade Calculation based on average
 *   5. Display Results: total, average, grade + remarks
 * ================================================================
 */
public class StudentGradeCalculator {

    // ── Grade thresholds ─────────────────────────────────────
    private static String calculateGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B+";
        else if (average >= 60) return "B";
        else if (average >= 50) return "C";
        else if (average >= 40) return "D";
        else                    return "F";
    }

    // ── Remarks based on grade ───────────────────────────────
    private static String getRemarks(String grade) {
        switch (grade) {
            case "A+": return "Outstanding! 🌟 Excellent performance.";
            case "A":  return "Excellent! 👏 Keep up the great work.";
            case "B+": return "Very Good! 😊 Almost there to excellence.";
            case "B":  return "Good! 👍 Solid effort shown.";
            case "C":  return "Average. 📘 There's room to improve.";
            case "D":  return "Below Average. ⚠  Study harder next time.";
            default:   return "Fail. ✘  Please seek academic support.";
        }
    }

    // ── Print result table ───────────────────────────────────
    private static void displayResults(List<String> subjects,
                                       List<Integer> marks,
                                       int total,
                                       double average,
                                       String grade) {

        int n = subjects.size();

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║             STUDENT GRADE REPORT                ║");
        System.out.println("╠═══════════════════════════════╦══════════════════╣");
        System.out.println("║  Subject                      ║  Marks (out/100) ║");
        System.out.println("╠═══════════════════════════════╬══════════════════╣");

        for (int i = 0; i < n; i++) {
            System.out.printf("║  %-29s║  %-16d║%n",
                    subjects.get(i), marks.get(i));
        }

        System.out.println("╠═══════════════════════════════╬══════════════════╣");
        System.out.printf ("║  %-29s║  %-16d║%n", "Total Marks", total);
        System.out.printf ("║  %-29s║  %-15.2f%%║%n", "Average Percentage", average);
        System.out.printf ("║  %-29s║  %-16s║%n", "Grade", grade);
        System.out.println("╚═══════════════════════════════╩══════════════════╝");
        System.out.println("  Remarks: " + getRemarks(grade));
        System.out.println();
    }

    // ── Grade scale reference ────────────────────────────────
    private static void printGradeScale() {
        System.out.println("\n  ┌─ Grade Scale ──────────────────────┐");
        System.out.println("  │  90 – 100  →  A+  (Outstanding)   │");
        System.out.println("  │  80 –  89  →  A   (Excellent)      │");
        System.out.println("  │  70 –  79  →  B+  (Very Good)      │");
        System.out.println("  │  60 –  69  →  B   (Good)           │");
        System.out.println("  │  50 –  59  →  C   (Average)        │");
        System.out.println("  │  40 –  49  →  D   (Below Average)  │");
        System.out.println("  │   0 –  39  →  F   (Fail)           │");
        System.out.println("  └────────────────────────────────────┘\n");
    }

    // ── Banner ───────────────────────────────────────────────
    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║                                                  ║");
        System.out.println("║        TASK 2 — STUDENT GRADE CALCULATOR         ║");
        System.out.println("║       Calculate marks, average & grade           ║");
        System.out.println("║                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }

    // ── Main ─────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printBanner();
        printGradeScale();

        // ── Ask number of subjects ────────────────────────────
        int numSubjects = 0;
        while (numSubjects < 1) {
            System.out.print("  Enter number of subjects: ");
            if (scanner.hasNextInt()) {
                numSubjects = scanner.nextInt();
                scanner.nextLine();
                if (numSubjects < 1) {
                    System.out.println("  ⚠  At least 1 subject is required.");
                }
            } else {
                System.out.println("  ⚠  Please enter a valid number.");
                scanner.nextLine();
            }
        }

        List<String> subjects = new ArrayList<>();
        List<Integer> marks   = new ArrayList<>();
        int totalMarks        = 0;

        System.out.println();

        // ── Input marks for each subject ──────────────────────
        for (int i = 1; i <= numSubjects; i++) {
            System.out.printf("  Subject %d name : ", i);
            String subjectName = scanner.nextLine().trim();
            if (subjectName.isEmpty()) {
                subjectName = "Subject " + i;
            }

            int mark = -1;
            while (mark < 0 || mark > 100) {
                System.out.printf("  Marks obtained in %-15s (0–100): ", subjectName);
                if (scanner.hasNextInt()) {
                    mark = scanner.nextInt();
                    scanner.nextLine();
                    if (mark < 0 || mark > 100) {
                        System.out.println("  ⚠  Marks must be between 0 and 100.");
                    }
                } else {
                    System.out.println("  ⚠  Invalid input. Enter an integer between 0 and 100.");
                    scanner.nextLine();
                }
            }

            subjects.add(subjectName);
            marks.add(mark);
            totalMarks += mark;
            System.out.println();
        }

        // ── Calculations ──────────────────────────────────────
        double averagePercentage = (double) totalMarks / numSubjects;
        String grade             = calculateGrade(averagePercentage);

        // ── Display results ───────────────────────────────────
        displayResults(subjects, marks, totalMarks, averagePercentage, grade);

        // ── Pass / Fail summary ───────────────────────────────
        long failedSubjects = marks.stream().filter(m -> m < 40).count();
        if (failedSubjects > 0) {
            System.out.printf("  ⚠  Failed in %d subject%s (below 40 marks).%n",
                    failedSubjects, failedSubjects > 1 ? "s" : "");
        } else {
            System.out.println("  ✔  Passed in all subjects.");
        }

        System.out.println("\n  Thank you for using the Grade Calculator!");
        scanner.close();
    }
}