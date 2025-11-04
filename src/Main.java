interface Beverage {
    String getDescription();
    double cost();
}

class Coffee implements Beverage {
    public String getDescription() { return "Coffee"; }
    public double cost() { return 500; }
}

abstract class AddonDecorator implements Beverage {
    protected Beverage beverage;
    public AddonDecorator(Beverage beverage) { this.beverage = beverage; }
}

class Milk extends AddonDecorator {
    public Milk(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Milk"; }
    public double cost() { return beverage.cost() + 100; }
}

class Sugar extends AddonDecorator {
    public Sugar(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Sugar"; }
    public double cost() { return beverage.cost() + 50; }
}

interface PaymentSystem {
    void pay(int amount);
}

class PayPal {
    void makePayment(double sum) {
        System.out.println("Оплата через PayPal: " + sum + " тг");
    }
}

class PayPalAdapter implements PaymentSystem {
    private PayPal payPal;
    public PayPalAdapter(PayPal payPal) { this.payPal = payPal; }
    public void pay(int amount) { payPal.makePayment(amount); }
}

class CreditCardPayment implements PaymentSystem {
    public void pay(int amount) {
        System.out.println("Оплата картой: " + amount + " тг");
    }
}

public class Main {
    public static void main(String[] args) {
        Beverage beverage = new Sugar(new Milk(new Coffee()));
        System.out.println("Ваш напиток: " + beverage.getDescription());
        System.out.println("Стоимость: " + beverage.cost() + " тг");
        PaymentSystem card = new CreditCardPayment();
        card.pay((int) beverage.cost());
        PaymentSystem paypal = new PayPalAdapter(new PayPal());
        paypal.pay((int) beverage.cost());
    }
}
