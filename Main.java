public class Main {
    public static void main(String[] args){

/*Bird bird = new Bird();
bird.makeSound();
bird.fly();
System.out.println();

Animal dog = new Dog();
Animal cat = new Cat();

dog.makeSound();
cat.makeSound();
 */
PaymentProcessor processor = new PaymentProcessor();
CreditCard myCard = new CreditCard("1234-5678-9012-3456", 120);
PayPal myPayPal = new PayPal("user@gmail.com", 50);
Bitcoin myBitcoin = new Bitcoin("1A3x9ZkQwBitcoinWallet", 300 );

processor.processPayment(myCard);
processor.processPayment(myPayPal);
processor.processPayment(myBitcoin);

    }
}
