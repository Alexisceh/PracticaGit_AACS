
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Pomuch 6
 */
public class Do_Edad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int año_n, año_a, edad;
       int n = 1;
       
       do {
           System.out.println("Teclee el año actual: ");
           año_a = scanner.nextInt();
           System.out.println("Teclee su año de nacimiento: ");
           año_n = scanner.nextInt();
           edad = año_a - año_n;
           System.out.println("Su edad es: " + edad);
           n = n + 1;
       } while(n <= 5);
    }
    
}
