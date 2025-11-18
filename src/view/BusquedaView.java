package view;

import models.Persona;
import controller.BusquedaController;

public class BusquedaView {

    private final BusquedaController controller = new BusquedaController();
    private Persona[] generarDatosEjemplo() {

        Persona[] personas = new Persona[9];
        
        personas[0] = new Persona("Pablo", 4);
        personas[1] = new Persona("Maria", 5);
        personas[2] = new Persona("Juan", 18);
        personas[3] = new Persona("David", 60);
        personas[4] = new Persona("Mateo", 25);
        personas[5] = new Persona("Diego", 12);
        personas[6] = new Persona("Ana", 8);
        personas[7] = new Persona("Alicia", 9);
        personas[8] = new Persona("Jaime", 40);
        return personas;
    }


    private void imprimirArreglo(Persona[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i].toString());
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    

    public void iniciarAplicacion() {
        Persona[] listaPersonas = generarDatosEjemplo();
        
        
        System.out.print("Lista inicial (sin ordenar): ");
        imprimirArreglo(listaPersonas);
        System.out.println();
        
        controller.ordenarArreglo(listaPersonas);
        
        System.out.println("\nLista ORDENADA por edad:");
        for (int i = 0; i < listaPersonas.length; i++) {
            System.out.println(i + ": " + listaPersonas[i].getNombre() + " (" + listaPersonas[i].getEdad() + ")");
        }
        
        int edadBuscada = 18;
        Persona resultado = controller.buscarPersona(listaPersonas, edadBuscada);
        System.out.println("\n\n--- RESULTADO FINAL ---");
        if (resultado != null) {
            System.out.println("Elemento encontrado: La persona con la edad " + edadBuscada + " es " + resultado.getNombre());
        } else {
            System.out.println("Elemento no encontrado.");
        }
    }
}