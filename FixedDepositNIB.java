import java.util.Scanner;

public class FixedDepositNIB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continueCalc = true;

        while (continueCalc) {
            System.out.print("Enter Principal (Min Rs. 1000): ");
            double principal = sc.nextDouble();
            System.out.print("Enter Annual Rate (8-12%): ");
            double annualRate = sc.nextDouble();
            System.out.print("Enter Duration (Years, Max 5): ");
            int years = sc.nextInt();

            double monthlyRate = (annualRate / 100) / 12;
            int totalMonths = years * 12;
            double maturityAmount = principal * Math.pow(1 + monthlyRate, totalMonths);
            
            double fee = maturityAmount * 0.005; 
            double finalAmount = maturityAmount - fee;

            System.out.printf("Maturity Amount: Rs. %.2f\n", maturityAmount);
            System.out.printf("Processing Fee: Rs. %.2f\n", fee);
            System.out.printf("Final Received: Rs. %.2f\n", finalAmount);

            System.out.print("Calculate another? (true/false): ");
            continueCalc = sc.nextBoolean();
        }
    }
}