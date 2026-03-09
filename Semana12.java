/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana12;
import java.util.Scanner;

/**
 *
 * @author ORTEL
 */
public class Semana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] asientos = new int[3][4];
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese fila (0 a 2): ");
        int f = leer.nextInt();
        System.out.print("Ingrese columna (0 a 3): ");
        int c = leer.nextInt();

        if (f >= 0 && f < 3 && c >= 0 && c < 4) {
            asientos[f][c] = 1;
            System.out.println("Asiento reservado con éxito.");
        } else {
            System.out.println("Error: Posición inválida.");
        }

        System.out.println("\nEstado de la sala:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }
        
        leer.close();
    }
}
