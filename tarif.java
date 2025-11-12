import java.util.Scanner;

public class tarif {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();
        
        if (age < 26) {
            System.out.println("Tarif réduit appliqué");
        } else {
            System.out.println("Tarif normal appliqué");
        }
        
        scanner.close();
    }
}