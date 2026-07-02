package Adapter;

public class MirToVisaAdapter implements VisaPayment {

    private MirCard mirCard;

    public MirToVisaAdapter(MirCard mirCard) {
        if (mirCard == null) {
            throw new IllegalArgumentException("MirCard не может быть null");
        }
        this.mirCard = mirCard;
    }

    @Override
    public void payWithVisa(double amount) {

        mirCard.pay(amount);
    }
}
