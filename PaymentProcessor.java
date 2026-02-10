public class PaymentProcessor {


    public void processPayment(CreditCard c) {
        System.out.println("Paid $" + c.getAmount() + " using credit card: " + c.getCardNumber());
    }


    public void processPayment(PayPal p) {
        System.out.println("Paid $" + p.getAmount() + " using PayPal account: " + p.getEmail());
    }


    public void processPayment(Bitcoin b) {
        System.out.println("Paid $" + b.getAmount() + " using Bitcoin wallet: " + b.getWallet());
    }
}



class CreditCard {
    private String number;
    private double amount;

    public CreditCard(String number, double amount) {
        this.number = number;
        this.amount = amount;
    }

    public String getCardNumber() {
        return number;
    }

    public double getAmount() {
        return amount;
    }
}

class PayPal {
    private String email;
    private double amount;

    public PayPal(String email, double amount) {
        this.email = email;
        this.amount = amount;
    }

    public String getEmail() {
        return email;
    }

    public double getAmount() {
        return amount;
    }
}


class Bitcoin {
    private String wallet;
    private double amount;

    public Bitcoin(String wallet, double amount) {
        this.wallet = wallet;
        this.amount = amount;
    }

    public String getWallet() {
        return wallet;
    }

    public double getAmount() {
        return amount;
    }
}
