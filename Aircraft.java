abstract class Aircraft {

    private double dailyPrice;
    private boolean isVerfuegbar;

    public static Aircraft createAircraft(String art_eingabe) {

        switch (art_eingabe) {
            case "Besen":
                return new Besen(75.99, true);

            case "Ford Anglia":
                return new FordAnglia(149.50, true);

            case "Testral":
                return new Testral(89.90, true);

            case "Flying Mofa":
                return new FlyingMofa(129.99, true);

            default:
                System.out.println("Unbekanntes Fluggerät!");
                return null;
        }
    }

    public Aircraft() {}

    public Aircraft(double preis_eingeben, boolean isVerfuegbar) {
        this.dailyPrice = preis_eingeben;
        this.isVerfuegbar = true;
    }

    abstract double calculateRentalCost(int days);

    public double getDailyPrice() {
        return dailyPrice;
    }

    public boolean getIsVerfuegbar() {
        return isVerfuegbar; }
}

