
import java.util.Scanner;

class Payment {
    double processPayment(double amount) {
        return amount;
    }
}

class UPIPayment extends Payment {
    @Override
    double processPayment(double amount) {
        return amount * 1.01;
    }
}

class CardPayment extends Payment {
    @Override
    double processPayment(double amount) {
        return amount * 1.02;
    }
}

public class PaymentGateway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment p;
        double rate;

        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
            rate = 1;
        } else {
            p = new CardPayment();
            rate = 2;
        }

        double charge = amount * rate / 100;

        System.out.println("Payment Method: " + type.toUpperCase());
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + p.processPayment(amount));

        sc.close();
    }
}
