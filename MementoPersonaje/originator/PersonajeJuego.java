package originator;

import java.util.*;
import memento.PersonajeMemento;

public class PersonajeJuego {
    private String nombre;
    private String clase;
    private int nivel;
    private int vida;
    private int mana;
    private Map<String, Integer> estadisticas;
    private List<String> items;
    private PersonajeMemento cambiosTemporales;

    public PersonajeJuego(String nombre, String clase) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = 1;
        this.vida = 100;
        this.mana = 50;
        this.estadisticas = new HashMap<>();
        this.estadisticas.put("fuerza", 5);
        this.estadisticas.put("inteligencia", 5);
        this.estadisticas.put("agilidad", 5);
        this.items = new ArrayList<>();
    }

    public void cambiarClase(String clase) {
        this.clase = clase;
        System.out.println(nombre + " ahora es " + clase);
    }

    public void subirNivel() {
        nivel++;
        vida += 10;
        mana += 5;
        System.out.println(nombre + " subió a nivel " + nivel);
    }

    public void distribuirPuntos(String estadistica, int cantidad) {
        if (!estadisticas.containsKey(estadistica)) return;
        int actual = estadisticas.get(estadistica);
        if (actual + cantidad < 0) return;
        estadisticas.put(estadistica, actual + cantidad);
    }

    public void equiparItem(String item) {
        items.add(item);
    }

    public PersonajeMemento guardar() {
        return new PersonajeMemento(nombre, clase, nivel, vida, mana, estadisticas, items);
    }

    public void restaurar(PersonajeMemento memento) {
        this.nombre = memento.getNombre();
        this.clase = memento.getClase();
        this.nivel = memento.getNivel();
        this.vida = memento.getVida();
        this.mana = memento.getMana();
        this.estadisticas = new HashMap<>(memento.getEstadisticas());
        this.items = new ArrayList<>(memento.getItems());
    }

    public void mostrarEstado() {
        System.out.println("\n=== Estado del personaje ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Clase: " + clase);
        System.out.println("Nivel: " + nivel + " | Vida: " + vida + " | Maná: " + mana);
        System.out.println("Estadísticas: " + estadisticas);
        System.out.println("Items: " + items);
    }

    public void aplicarCambiosTemporales() {
        cambiosTemporales = guardar();
    }

    public void cancelarCambiosTemporales() {
        if (cambiosTemporales != null) restaurar(cambiosTemporales);
    }
}
