package clases;

import java.util.ArrayList;

public class GestorDeTarea {
    private ArrayList<Tarea> listaTareas = new ArrayList<>();
    
    class Tarea{
        private String nombre;
        private boolean completada;

        public Tarea(String nombre){
            this.nombre = nombre;
            this.completada = false;
        }
        public void marcarCompletada(){
            this.completada = true;
        }
        public String getNombre() {
            return nombre;
        }
        public boolean isCompletada() {
            return completada;
        }

    }
    public ArrayList<Tarea> getListaDeTareas(){
        return listaTareas;
    }
    public void agregarTarea(String nombre){
        listaTareas.add(new Tarea(nombre));
    }
    public void mostrarTarea(){
        for(Tarea t : listaTareas){
            System.out.println("Nombre: "+ t.getNombre() + " Esta completada? " + (t.isCompletada() ? "Si" : "No"));
        }
    }
    public void fitrarTareas(){
        interface Filtro{
            boolean aplicar(Tarea t);
        }
        Filtro filtro = new Filtro() {
            @Override
            public boolean aplicar(Tarea t){
                return t.isCompletada();
            }
        };
        System.out.println("Tareas completadas:");
        for(Tarea t : listaTareas){
            if (filtro.aplicar(t)) {
                System.out.println(t.getNombre());
            }
        }
    }
}