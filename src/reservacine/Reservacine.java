/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reservacine;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Reservacine {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
           // 1. Crear matriz 3x4 (3 filas x 4 columnas)
        int[][] asientos = new int[3][4];
        Scanner leer = new Scanner(System.in);

        // 2. Pedir datos al usuario
        System.out.println("--- Reserva de Asientos ---");
        System.out.print("Ingrese fila (0 a 2): ");
        int f = leer.nextInt();
        System.out.print("Ingrese columna (0 a 3): ");
        int c = leer.nextInt();

        // 3. Marcar el asiento como reservado
        if (f >= 0 && f <= 2 && c >= 0 && c <= 3) {
            asientos[f][c] = 1;
            System.out.println("\n¡Asiento reservado con éxito!\n");
        } else {
            System.out.println("\nError: Fila o columna inválida.\n");
        }

        // 4. Mostrar la sala usando bucles anidados
        System.out.println("Estado de la sala:");
        for (int i = 0; i < 3; i++) { // Bucle para filas
            for (int j = 0; j < 4; j++) { // Bucle para columnas
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }
        
        leer.close();
    }
}