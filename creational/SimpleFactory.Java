// ===================== Good Example =======================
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

// usage
Payment payment = PaymentFactory.create("upi");
payment.pay();
