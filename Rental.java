public class Rental {

    private int rentalId;
    private Customer customer;
    private Aircraft aircraft;
    private int rentalDays;

    public Rental(int rentalId_eingeben, Customer customer, Aircraft aircraft, int rentalDays_eingeben) {
        this.rentalId = rentalId_eingeben;
        this.customer = customer;
        this.aircraft = aircraft;
        this.rentalDays = rentalDays_eingeben;
    }

    public int getRentalId() {
        return rentalId;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        return "\nBuchungsnummer: " + getRentalId() + "\nMagisches Transportmittel: " + getAircraft() + getCustomer() + "\nBuchungsdauer: " + getRentalDays() + " Tag(e)";
    }
}