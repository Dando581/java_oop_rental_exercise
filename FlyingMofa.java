import java.util.Scanner;

public class FlyingMofa extends Aircraft {

    Scanner sc = new Scanner(System.in);

    public FlyingMofa(double preis_eingeben, boolean isVerfuegbar) {
        super(preis_eingeben, isVerfuegbar);
    }

    public void feuerAusloesen() {
        System.out.println("\nBetätige den roten Hebel, um den Feuerwerfer auszulösen!\n");
    }

    @Override
    public String toString() {
        return "Flying Mofa 🏍️";
    }

    @Override
    public double calculateRentalCost(int days) {
        System.out.println("Nimmst du jemanden im Beiwagen mit?: ja (1), nein (2)");
        int auswahl = 0;                //Wenn man im Beiwagen jemanden mitnimmt, erhält man einen 25 % Rabatt
        auswahl = sc.nextInt();

        do {
        }
        while (auswahl < 1 || auswahl > 2);

        double basicPrice = Math.round(days * getDailyPrice() * 100.0) / 100.0;
        double discount = Math.round((basicPrice * 0.25) * 100.0) / 100.0;
        double reducedPrice = Math.round((basicPrice - discount) * 100.0) / 100.0;

        if (auswahl == 1) {
            System.out.println("\nDu erhältst 25 % Rabatt auf den Gesamtpreis!\n");
            return reducedPrice;
        } else {
            return basicPrice;
        }
    }
}
