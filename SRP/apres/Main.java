package srp.apres;

public class Main {
    public static void main(String[] args) {
        System.out.println("++++++++++++++++++++ SRP : APRÈS REFACTORING ++++++++++++++++++++");

        // Création du livre (responsabilité : données)
        BookSRP book = new BookSRP(
                "Les principes SOLID",
                "Etudiants de M1-GL",
                "Révision des principes SOLID pour une architecture logicielle robuste"
        );

        // Affichage (responsabilité : présentation)
        BookPrinter printer = new BookPrinter();
        printer.printToScreen(book);
        printer.printToHTML(book);


        // Sauvegarde (responsabilité : persistance)
        BookSaver saver = new BookSaver();
        saver.saveToDatabase(book);
        saver.saveToFile(book, "solid_book.txt");


        // Logique métier (responsabilité : métier)
        BookBusinessLogic businessLogic = new BookBusinessLogic();
        businessLogic.emprunter(book, "Marcial");

        System.out.println("++++++++++++++++++++ FIN EXÉCUTION SRP APRÈS REFACTORING ++++++++++++++++++++\n");

    }
}
