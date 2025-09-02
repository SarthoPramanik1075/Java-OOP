interface PaymentMethod {
    void pay(double amount) throws Main.PaymentException;
}

public class Main {

    static class PaymentException extends Exception {
        public PaymentException(String message) {
            super(message);
        }
    }
    static abstract class AbstractPayment implements PaymentMethod {
        protected double balance = 1000;

        protected void validateAmount(double amount) throws PaymentException {
            if (amount <= 0) {
                throw new PaymentException("Invalid amount. Amount must be greater than 0.");
            }
            if (amount > balance) {
                throw new PaymentException("Insufficient balance.");
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    static class BkashPayment extends AbstractPayment {
        @Override
        public void pay(double amount) throws PaymentException {
            validateAmount(amount);
            balance -= amount;
            System.out.println("Bkash payment successful. Paid: " + amount + ", Remaining balance: " + balance);
        }
    }

    static class CreditCardPayment extends AbstractPayment {
        @Override
        public void pay(double amount) throws PaymentException {
            validateAmount(amount);
            balance -= amount;
            System.out.println("Credit Card payment successful. Paid: " + amount + ", Remaining balance: " + balance);
        }
    }



    static class PaymentService {
        private PaymentMethod method;

        public PaymentService(PaymentMethod method) {
            this.method = method;
        }

        public void processPayment(double amount) {
            try {
                method.pay(amount);
            } catch (PaymentException e) {
                System.err.println("Payment failed: " + e.getMessage());
            }
        }
    }


    public static void main(String[] args) {
        PaymentMethod bkash = new BkashPayment();
        PaymentMethod creditCard = new CreditCardPayment();

        PaymentService bkashService = new PaymentService(bkash);
        PaymentService creditService = new PaymentService(creditCard);

        bkashService.processPayment(1050);
        creditService.processPayment(250);

    }
}




