import java.util.Scanner;

class PercentageCalculator {
    public static void main(String[] args) {

        // Create Scanner object to take input
        Scanner sc = new Scanner(System.in);

        // Take obtained marks
        System.out.print("Enter obtained marks: ");
        float obtainedMarks = sc.nextFloat();

        // Take maximum marks
        System.out.print("Enter maximum marks: ");
        float maximumMarks = sc.nextFloat();

        // Calculate percentage
        float percentage = (obtainedMarks / maximumMarks) * 100;

        // Print percentage
        System.out.println("Percentage = " + percentage + "%");
    }
}
