package srp.avant;

// Utilisation de la classe Book
 public class Main {

 public static void main(String[] args) {
     System.out.println("++++++++++++++++++++ SRP : AVANT REFACTORING ++++++++++++++++++++");
   Book book = new Book(
           "Les principes SOLID",
           "Etudiants de M1-GL",
           "Révision des principes SOLID"
   );

   book.printToScreen();

   book.saveToDatabase();

   book.emprunter("Marcial");
     System.out.println("++++++++++++++++++++ FIN EXÉCUTION SRP AVANT REFACTORING ++++++++++++++++++++\n");

 }
}
//SRP : Une classe = une responsabilité