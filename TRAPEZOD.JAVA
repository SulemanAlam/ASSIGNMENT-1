import java.util.Scanner;

 class TrapezoidArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input for parallel side a
        System.out.print("Enter length of first parallel side (a): ");
        double a = sc.nextDouble();

        // Input for parallel side b
        System.out.print("Enter length of second parallel side (b): ");
        double b = sc.nextDouble();

        // Input for height
        System.out.print("Enter height (h): ");
        double h = sc.nextDouble();

        // Calculate area
        double area = ((a + b) * h) / 2;

        // Print result
        System.out.println("Area of the trapezoid: " + area + " square units");
    }
}
