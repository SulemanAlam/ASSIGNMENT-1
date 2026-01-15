import java.util.Scanner;

 class Discount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input original selling price
        System.out.print("Enter original selling price: ");
        double originalPrice = sc.nextDouble();

        // Input discount percentage
        System.out.print("Enter discount percentage: ");
        double discountPercent = sc.nextDouble();

        // Calculate discount amount
        double discountAmount = (discountPercent / 100) * originalPrice;

        // Calculate discounted selling price
        double discountedPrice = originalPrice - discountAmount;

        // Print result
        System.out.println("Discounted Selling Price: " + discountedPrice);
    }
}
