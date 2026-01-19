import java.util.Scanner;

public class DiscountCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Total Payment: ");
        double totalPayment = input.nextDouble();

        System.out.print("Enter Money Given: ");
        double money = input.nextDouble();

        double discount = 0;

        // Discount Logic: Order matters (check largest first)
        if (totalPayment > 200000) {
            discount = 0.20 * totalPayment;
        } else if (totalPayment > 50000) {
            discount = 0.10 * totalPayment;
        }

        double finalPrice = totalPayment - discount;
        double exchange = money - finalPrice;

        System.out.println("--- Receipt ---");
        System.out.println("Discount Applied: " + discount);
        System.out.println("Total to Pay: " + finalPrice);
        System.out.println("Change Returned: " + exchange);
    }
}