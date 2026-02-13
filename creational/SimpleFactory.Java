// ===================== Bad Example =======================
class BadPaymentService {
    public void process(String type) {
        Payment payment;

        if (type.equals("creditcard")) {
            payment = new CreditCardPayment();
        } else if (type.equals("upi")) {
            payment = new UPIPayment();
        } else {
            throw new RuntimeException("Invalid type");
        }

        payment.pay();
    }
}
// Object creation logic scattered
// Hard to maintain
// Tight coupling

// ===================== Good Example =======================
class PaymentFactory {
    public static Payment create(String type) {
        if (type.equalsIgnoreCase("creditcard"))
            return new CreditCardPayment();
        else if (type.equalsIgnoreCase("upi"))
            return new UPIPayment();

        throw new IllegalArgumentException("Invalid type");
    }
}
// Centralized creation
// Cleaner code
// Still violates OCP when adding new type

// usage
Payment payment = PaymentFactory.create("upi");
payment.pay();
