import java.util.Scanner;

public class RickshawFare {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double baseFare = 50;
        double perKmRate = 20;
        double perMinRate = 2;
        
        System.out.print("Enter distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Enter time (minutes): ");
        double time = sc.nextDouble();
        System.out.print("Is the customer a local? (true/false):");
        boolean isLocal = sc.nextBoolean();
        System.out.print("Is it night time? (true/false):");
        boolean isNight = sc.nextBoolean();
        double fare = baseFare + (distance * perKmRate) + (time * perMinRate);
        double discount = (isLocal && distance > 5) ? fare * 0.10 : 0;
        double surcharge = isNight ? fare * 0.15 : 0;
        double totalFare = fare - discount + surcharge;
        System.out.print("Total Fare: " + (int) totalFare);
        sc.close();
    }
}