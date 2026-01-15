import java.util.Scanner;

 class OriginalPriceCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get discounted price from user
        System.out.print("Enter discounted price: ");
        double discountedPrice = scanner.nextDouble();
        
        // Get discount percentage from user
        System.out.print("Enter discount percentage: ");
        double discountPercentage = scanner.nextDouble();
        
        // Calculate original price
        // Formula: Original Price = Discounted Price / (1 - Discount%/100)
        double originalPrice = discountedPrice / (1 - discountPercentage / 100);
        
        // Print the result
        System.out.println("Original Price: " + originalPrice);
        
        scanner.close();
    }
}
