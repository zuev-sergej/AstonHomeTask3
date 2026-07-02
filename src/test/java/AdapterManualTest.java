import Adapter.MirCard;
import Adapter.MirToVisaAdapter;
import Adapter.OnlineStore;
import Adapter.VisaPayment;

public class AdapterManualTest {
    public static void main(String[] args) {

        MirCard mirCard = new MirCard();

        VisaPayment adapter = new MirToVisaAdapter(mirCard);

        OnlineStore store = new OnlineStore(adapter);

        store.checkout(3500);

        System.out.println();

        try {
            MirCard mirCard2 = null;

            VisaPayment adapter2 = new MirToVisaAdapter(mirCard2);
            OnlineStore store2 = new OnlineStore(adapter);

            store.checkout(3500);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }
    }
}
