import java.util.Scanner;

public class FixedDepositNIB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = 'y';
        
        while (ch == 'y') {
            System.out.print("P: ");
            double P = sc.nextDouble();
            System.out.print("Years: ");
            int y = sc.nextInt();
            System.out.print("Rate: ");
            double r = sc.nextDouble();
            if (P < 1000 || y <= 0 || y > 5 || r < 8 || r > 12) {
                System.out.println("Invalid!");
            } else {
                double A = P * Math.pow(1 + (r / 100 / 12), y * 12);
                double fee = A * 0.005;
                System.out.println("Final: Rs. " + (int)(A - fee));
            }
            System.out.print("Again? (y/n): ");
            ch = sc.next().charAt(0);
            
        }
        sc.close();
    }
}