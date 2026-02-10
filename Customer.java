public class Customer {

    private String name;
    private int customerId;

    public Customer(String name, int customerId_eingeben) {
        this.name = name;
        this.customerId = customerId_eingeben;
    }

    @Override
    public String toString() {
        return "\nKundenummer: " + this.customerId + "\nName: " + this.name; }
}
