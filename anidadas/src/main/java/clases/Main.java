package clases;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorDeTarea gestor = new GestorDeTarea();
        Scanner sc = new Scanner(System.in);
        int option = 0;
        boolean fun = true;
        while (fun) {
            System.out.println("""
                    --- MENÚ ---
                    1. Agregar tarea
                    2. Mostrar todas
                    3. Marcar tarea como completada
                    4. Mostrar solo completadas
                    5. Salir
                    """);
            option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Dame nombre de la tarea");
                    gestor.agregarTarea(sc.nextLine());
                    break;
                case 2: 
                    gestor.mostrarTarea();
                    break;
                case 3:
                    System.out.println("Dame el nombre de la tarea que quieres marcar");
                    String nombre = sc.nextLine();
                    for(GestorDeTarea.Tarea t : gestor.getListaDeTareas()){
                        if(t.getNombre().equalsIgnoreCase(nombre)){
                            t.marcarCompletada();
                            System.out.println("Tarea completada");
                        }
                    }
                    break;
                case 4:
                    gestor.fitrarTareas();
                    break;
                case 5: 
                    fun = false;
                    break;
                default:
                    System.out.println("Has puesto algo otro");
                    break;
            }
        }
        sc.close();
    }
}