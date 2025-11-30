package ex1.com.example.tp;

public interface PaymentMethod {

    boolean pay(double amount);


    boolean refund(double amount);

    String getName();
}
