package bai3;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod cod = new CODPayment();
        processor.process(cod, 500000);

        PaymentMethod card = new CreditCardPayment();
        processor.process(card, 1000000);

        PaymentMethod momo = new MomoPayment();
        processor.process(momo, 750000);

        CardPayable payment = new CreditCardPayment();
        payment.processCreditCard(1000000);

        payment = new CreditCardPayment();
        payment.processCreditCard(1000000);
    }
}
