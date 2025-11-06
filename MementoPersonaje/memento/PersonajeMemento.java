package memento;

import java.util.*;

public class PersonajeMemento {
    private final String nombre;
    private final String clase;
    private final int nivel;
    private final int vida;
    private final int mana;
    private final Map<String, Integer> estadisticas;
    private final List<String> items;

    public PersonajeMemento(String nombre, String clase, int nivel, int vida, int mana, Map<String, Integer> estadisticas, List<String> items) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = nivel;
        this.vida = vida;
        this.mana = mana;
        this.estadisticas = new HashMap<>(estadisticas);
        this.items = new ArrayList<>(items);
    }

    public String getNombre() { return nombre; }
    public String getClase() { return clase; }
    public int getNivel() { return nivel; }
    public int getVida() { return vida; }
    public int getMana() { return mana; }
    public Map<String, Integer> getEstadisticas() { return estadisticas; }
    public List<String> getItems() { return items; }
}
