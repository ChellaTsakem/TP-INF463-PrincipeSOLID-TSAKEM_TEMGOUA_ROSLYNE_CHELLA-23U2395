package dip.avant;

public class Main {
    public static void main(String[] args) {
        System.out.println("++++++++++++++++++++ DIP : AVANT REFACTORING ++++++++++++++++++++");

        OrderProcessor order = new OrderProcessor();
        order.processOrder("'Données à sauvegarder'");
        System.out.println("++++++++++++++++++++ FIN EXÉCUTION DIP AVANT REFACTORING ++++++++++++++++++++\n");

    }
}
