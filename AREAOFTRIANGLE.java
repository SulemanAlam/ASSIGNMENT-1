import java.util.Scanner;

 class TriangleArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input three sides
        System.out.print("Enter side a: ");
        double a = input.nextDouble();

        System.out.print("Enter side b: ");
        double b = input.nextDouble();

        System.out.print("Enter side c: ");
        double c = input.nextDouble();

        // Calculate semi-perimeter
        double s = (a + b + c) / 2;

        // Calculate area using Heron's formula
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        // Print result
        System.out.println("Area of the triangle: " + area);

        input.close();
    }
}
