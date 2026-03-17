/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author kevin y sara
 */
public class Modelo {
    
        private int nota;

    public Modelo() {
    }
 
 public Modelo(int nota) {
        this.nota = nota;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String convertirNotaTexto() {
        if (nota == 1) {
            return "Uno";
        } else if (nota == 2) {
            return "Dos";
        } else if (nota == 3) {
            return "Tres";
        } else if (nota == 4) {
            return "Cuatro";
        } else if (nota == 5) {
            return "Cinco";
        } else if (nota == 6) {
            return "Seis";
        } else if (nota == 7) {
            return "Siete";
        } else if (nota == 8) {
            return "Ocho";
        } else if (nota == 9) {
            return "Nueve";
        } else if (nota == 10) {
            return "Diez";
        } else {
            return "Nota inválida";

        }
    }
}
