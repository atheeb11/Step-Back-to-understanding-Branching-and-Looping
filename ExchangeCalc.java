import java.util.Scanner;

public class ExchangeCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Total Payment: ");
        double totalPayment = input.nextDouble();

        System.out.print("Enter Money Given: ");
        double money = input.nextDouble();

        if (money >= totalPayment) {
            double exchange = money - totalPayment;
            System.out.println("Exchange Change: " + exchange);
        } else {
            System.out.println("Error: Insufficient funds.");
        }
    }
}