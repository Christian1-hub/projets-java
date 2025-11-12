import java.util.Scanner;

public class tarifbas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez la quantité d'articles achetés : ");
        int quantite = scanner.nextInt();
        
        double tarifUnitaire;
        
        if (quantite < 10) {
            tarifUnitaire = 150.0; // Prix unitaire si < 10
        } else if (quantite >= 10 && quantite < 50) {
            tarifUnitaire = 135.0; // Prix unitaire si entre 10 et 49
        } else {
            tarifUnitaire = 125.0; // Prix unitaire si >= 50
        }
        
        double total = quantite * tarifUnitaire;
        
        System.out.println("Tarif unitaire : " + tarifUnitaire + " €");
        System.out.println("Montant total : " + total + " €");
        
        scanner.close();
    }
}