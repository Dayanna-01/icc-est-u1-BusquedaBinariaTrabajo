package controller;

import models.Persona;
import java.util.Arrays;
import java.util.Comparator;

public class BusquedaController {

    private class PersonaEdadComparator implements Comparator<Persona> {
        @Override
        public int compare(Persona p1, Persona p2) {
            if (p1.getEdad() < p2.getEdad()) {
                return -1;
            } else if (p1.getEdad() > p2.getEdad()) {
                return 1;
            } else {
                return 0;
            }
        }
    }

    public void ordenarArreglo(Persona[] arr) {
        Arrays.sort(arr, new PersonaEdadComparator());
    }

    public Persona buscarPersona(Persona[] arr, int edadObjetivo) {
        int bajo = 0;
        int alto = arr.length - 1;
        Persona encontrada = null;
        
        System.out.println("\nValor de la persona de la edad: " + edadObjetivo);
        
        while (bajo <= alto) {
            int centro = bajo + (alto - bajo) / 2;
            int valorCentro = arr[centro].getEdad();

            mostrarPaso(arr, bajo, alto, centro, valorCentro);

            if (valorCentro == edadObjetivo) {
                encontrada = arr[centro];
                alto = centro - 1;
                System.out.print("--> ENCONTRADO (buscando primera ocurrencia)");
            } else if (valorCentro < edadObjetivo) {
                bajo = centro + 1;
                System.out.print("--> DERECHA"); 
            } else { 
                alto = centro - 1;
                System.out.print("--> IZQUIERDA"); 
            }
            System.out.println();
        }
        
        if (encontrada != null) {
            int indiceFinal = bajo;
            System.out.println("\n" + encontrada.getEdad() + " |");
            System.out.print("bajo=" + indiceFinal + " alto=" + indiceFinal + " centro=" + indiceFinal + " valorCentro=" + encontrada.getEdad() + " --> ENCONTRADO");
        }
        
        return encontrada;
    }
    
    private void mostrarPaso(Persona[] arr, int bajo, int alto, int centro, int valorCentro) {
        System.out.print(extraerEdades(arr, bajo, alto));
        System.out.print(" bajo=" + bajo + " alto=" + alto + " centro=" + centro + " valorCentro=" + valorCentro);
    }
    
    private String extraerEdades(Persona[] arr, int start, int end) {
        if (start > end) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = start; i <= end; i++) {
            sb.append(arr[i].getEdad());
            if (i < end) {
                sb.append(" | ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}