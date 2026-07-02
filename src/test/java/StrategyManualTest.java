import Strategy.*;

public class StrategyManualTest {
    public static void main(String[] args) {

        Football russia = new Football(new RussiaShout(), new RussiaWhistle());
        russia.beatTheDrumm();
        russia.whistle();
        russia.shout();

        System.out.println();

        Football argentina = new Football(new ArgentinaShout(), new ArgentinaWhistle());
        argentina.beatTheDrumm();
        argentina.shout();

        System.out.println();

        try {
            Football argentina1 = new Football(new ArgentinaShout(), null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
