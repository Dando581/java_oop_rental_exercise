import java.util.Scanner;

public class FordAnglia extends Aircraft {

    Scanner sc = new Scanner(System.in);

    public FordAnglia(double preis_eingeben, boolean isVerfuegbar) {
        super(preis_eingeben, isVerfuegbar);
    }

    @Override
    public String toString() {
        return "Ford Anglia 🚙";
    }

    public void unsichtbarMachen() {
        System.out.println("Drücke den roten Knopf und der Ford Anglia wird komplett unsichtbar.\n");
    }

    @Override
    public double calculateRentalCost(int days) {
        System.out.println("\nFunktion 'Unsichtbar machen' für einmalig 25,99 Galleonen dazubuchen?: ja (1), nein (2)");
        int auswahl = 0;
        auswahl = sc.nextInt();

        do {
        }
        while (auswahl < 1 || auswahl > 2);

        double basicPrice = Math.round(days * getDailyPrice() * 100.0) / 100.0;

        if (auswahl == 1) {
            unsichtbarMachen();
            return basicPrice + 25.99;
        } else {
            return basicPrice;
        }
    }
}





