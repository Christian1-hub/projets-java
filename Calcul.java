import java.util.Scanner;

public class Calcul {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le premier entier : ");
        int a = scanner.nextInt();
        
        System.out.print("Entrez le deuxième entier : ");
        int b = scanner.nextInt();
        
        // pour la  somme
        int somme = a + b;
        System.out.println("Somme : " + somme);
        
        // pour la soustraction
        int difference = a - b;
        System.out.println("Différence : " + difference);
        
        // Calcul de la multiplication  
        int produit = a * b;
        System.out.println("Produit : " + produit);
        
        
        scanner.close();
    }
}