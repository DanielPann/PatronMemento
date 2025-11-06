package caretaker;

import java.util.*;
import memento.PersonajeMemento;

public class HistorialBuilds {
    private final Stack<PersonajeMemento> historial = new Stack<>();
    private final Map<String, PersonajeMemento> builds = new HashMap<>();

    public void guardarEstado(PersonajeMemento m) {
        historial.push(m);
    }

    public PersonajeMemento deshacer() {
        if (!historial.isEmpty()) return historial.pop();
        return null;
    }

    public void guardarBuild(String nombre, PersonajeMemento m) {
        builds.put(nombre, m);
    }

    public PersonajeMemento cargarBuild(String nombre) {
        return builds.get(nombre);
    }

    public void listarBuilds() {
        System.out.println("\nBuilds guardadas:");
        builds.keySet().forEach(b -> System.out.println("- " + b));
    }
}
