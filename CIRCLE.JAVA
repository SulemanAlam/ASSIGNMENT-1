import java.util.Scanner;

 class Circle {
    public static void main(String[] args) {
        
        // Create Scanner object to take input
        Scanner sc = new Scanner(System.in);

        // Input radius
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        // Calculate area and circumference
        double area = 3.14159 * radius * radius;
        double circumference = 2 * 3.14159 * radius;

        // Print results
        System.out.println("Area of the circle: " + area+ " square units");
        System.out.println("Circumference of the circle: " + circumference+" units");
        
    }
}