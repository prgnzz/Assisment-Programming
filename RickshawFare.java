import java.util.Scanner;

public class RickshawFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double baseFare = 50.0;
        double perKmRate = 20.0;
        double perMinRate = 2.0;

        System.out.print("Enter distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Enter time (minutes): ");
        double time = sc.nextDouble();
        
        System.out.print("Are you a local? (true/false): ");
        boolean isLocal = sc.nextBoolean();
        System.out.print("Is it night time? (true/false): ");
        boolean isNight = sc.nextBoolean();

        double totalFare = baseFare + (distance * perKmRate) + (time * perMinRate);

        totalFare = (isLocal && distance > 5) ? totalFare * 0.9 : totalFare;
        totalFare = isNight ? totalFare * 1.2 : totalFare;

        System.out.println("Final Fare: Rs. " + (int)totalFare); 
    }
}