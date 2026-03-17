/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;
import Modelo.Modelo;
import Vista.Vista;

/**
 *
 * @author kevin y sara
 */
public class Controlador {

    public static void main(String[] args) {
        
                Modelo Modelo = new Modelo();
        Vista Vista = new Vista();
        
        int nota = Vista.pedirNota();
        Modelo.setNota(nota);
        
        String resultado = Modelo.convertirNotaTexto();
        Vista.mostrarResultado(resultado);
        
        
        
    }
}
