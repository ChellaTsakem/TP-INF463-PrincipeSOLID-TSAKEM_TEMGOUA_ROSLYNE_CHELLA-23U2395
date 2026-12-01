package dip.apres;

public class Main {
    public static void main(String[] args) {
        System.out.println("++++++++++++++++++++ DIP : APRÈS REFACTORING ++++++++++++++++++++");
        Database database;
        database = new MySQLDatabase();

        OrderProcessor order = new OrderProcessor(database);
        order.processOrder("'Données à sauvegarder'");


        database = new MongoDBDatabase();

        OrderProcessor order1 = new OrderProcessor(database);
        order1.processOrder("'Données à sauvegarder'");

        database = new FirebaseDatabase();

        OrderProcessor order2 = new OrderProcessor(database);
        order2.processOrder("'Données à sauvegarder'");
        System.out.println("++++++++++++++++++++ FIN EXÉCUTION DIP APRÈS REFACTORING ++++++++++++++++++++\n");

    }
}
