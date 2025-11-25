import java.util.Scanner;
public class Main {
    public static double[] getGrades() {
        Scanner input = new Scanner(System.in);
        double[] grades = new double[5];
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter grade #" + (i + 1) + ": ");
            grades[i] = input.nextDouble();
        }
        return grades;
    }

    public static double calculateAverage(double[] grades) {
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

    public static double findHighest(double[] grades) {
        double highest = grades[0];
        for (double g : grades) {
            if (g > highest) {
                highest = g;
            }
        }
        return highest;
    }

    public static double findLowest(double[] grades) {
        double lowest = grades[0];
        for (double g : grades) {
            if (g < lowest) {
                lowest = g;
            }
        }
        return lowest;
    }

    public static void printSummary(double[] grades, double avg, double high, double low) {
        System.out.print("Grades entered: ");
        for (double g : grades) {
            System.out.print(g + " ");
        }
        System.out.println("Average: " + avg);
        System.out.println("Highest: " + high);
        System.out.println("Lowest: " + low);
    }

    public static void main(String[] args) {

        double[] grades = getGrades();
        double average = calculateAverage(grades);
        double highest = findHighest(grades);
        double lowest = findLowest(grades);

        printSummary(grades, average, highest, lowest);
    }
}