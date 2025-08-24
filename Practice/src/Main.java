interface Payment {
    void doPayment();
}
class Phonepe implements Payment{
    @Override
    public void doPayment() {
        System.out.println("Payment done through Phonepe");
    }
}
class Paytm implements Payment{
    @Override
    public void doPayment() {
        System.out.println("Payment done through Paytm");
    }
}
class Chekout {
    void checkout(Payment paymet){
        paymet.doPayment();
    }
}

public class Main {
    public static void main(String[] args) {
        Chekout checkout = new Chekout();
        checkout.checkout(new Phonepe());
        checkout.checkout(new Paytm());
    }
}