import java.util.Scanner;

 class PowerCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read voltage in volts
        System.out.print("Enter voltage (in volts): ");
        double volts = sc.nextDouble();

        // Read current in amps
        System.out.print("Enter current (in amps): ");
        double amps = sc.nextDouble();

        // Calculate power in watts
        double watts = volts * amps;

        // Print result
        System.out.println("Power consumption: " + watts + " watts");
    }
}
