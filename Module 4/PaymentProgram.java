interface PaymentMethod {
    void pay(double amount);
}

class CreditCardPay implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class UPIPay implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

public class PaymentProgram {
    public static void main(String[] args) {
        PaymentMethod p1 = new CreditCardPay();
        PaymentMethod p2 = new UPIPay();
        p1.pay(1000);
        p2.pay(500);
    }
}