package interfaces;

public interface IPayment {

    PaymentResult processPayment(PaymentInfo info) throws PaymentException;

}
