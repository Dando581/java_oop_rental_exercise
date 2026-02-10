public class Testral extends Aircraft{

    public Testral(double preis_eingeben, boolean isVerfuegbar) {
        super(preis_eingeben, isVerfuegbar); }

    @Override
    public String toString() {
        return "Testral 💫"; }

    @Override
    public double calculateRentalCost(int days) {
        return Math.round(days * getDailyPrice() * 100.0) / 100.0; }

    public void ortFinden() {
        System.out.println("Sag ihm einfach wo du hin möchtest und sei gewiss: Es findet JEDEN Ort!\n");
    }
}
