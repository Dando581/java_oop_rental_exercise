public class Besen extends Aircraft{

    public Besen(double preis_eingeben, boolean isVerfuegbar) {
        super(preis_eingeben, isVerfuegbar);
        }

    public void loopings() {
        System.out.println("\nSchlage deine Füße einmal zusammen, um einen Looping zu machen. Aber Achtung: Gut Festhalten!\n");
    }

    @Override
    public String toString() {
        return "Feuerblitz 🧹"; }

    @Override
    public double calculateRentalCost(int days) {
        return Math.round(days * getDailyPrice() * 100.0) / 100.0; }
}

