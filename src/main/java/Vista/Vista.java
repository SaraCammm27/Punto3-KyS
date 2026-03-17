/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.util.Scanner;

/**
 *
 * @author kevin y sara
 */
public class Vista {
    
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public int pedirNota() {
        System.out.print("Ingrese una nota numerica entre 0 y 10:");
        return scanner.nextInt();
    }

    public void mostrarResultado(String resultado) {
        System.out.println("La nota en texto es: " + resultado + ".");
    }

}
