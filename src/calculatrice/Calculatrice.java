package calculatrice;

import java.util.Scanner;

public class Calculatrice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenue dans la calculatrice");

        System.out.print("Entrez le premier nombre : ");
        double a = sc.nextDouble();

        System.out.print("Entrez le deuxieme nombre : ");
        double b = sc.nextDouble();
        
        System.out.println("Addition : " + (a + b));
        System.out.println("Soustraction : " + (a - b));
        System.out.println("Multiplication : " + (a * b));
        System.out.println("Division : " + (a / b));
        System.out.println("Nombres saisis : " + a + " et " + b);
        
        if (b != 0) {
        System.out.println("Division : " + (a / b));
        } else {
        System.out.println("Erreur : division par zero impossible");
        }

        sc.close();
    }
}