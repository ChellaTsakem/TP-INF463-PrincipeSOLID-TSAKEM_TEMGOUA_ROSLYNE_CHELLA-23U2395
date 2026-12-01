package dip.apres;

public class OrderProcessor {
    private Database database;

    public OrderProcessor(Database database) {
        this.database = database;
    }

    public void processOrder(String order) {
        System.out.println("Traitement de la commande...");
        database.save(order);
    }
}
