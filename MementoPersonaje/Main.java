import caretaker.HistorialBuilds;
import memento.PersonajeMemento;
import originator.PersonajeJuego;

public class Main {
    public static void main(String[] args) {
        PersonajeJuego pj = new PersonajeJuego("Aiden", "Guerrero");
        HistorialBuilds historial = new HistorialBuilds();

        pj.mostrarEstado();
        historial.guardarEstado(pj.guardar());

        pj.cambiarClase("Mago");
        pj.distribuirPuntos("inteligencia", 10);
        pj.distribuirPuntos("fuerza", -3);
        pj.equiparItem("Báculo Arcano");
        pj.mostrarEstado();

        historial.guardarBuild("Build PvE", pj.guardar());

        pj.aplicarCambiosTemporales();
        pj.distribuirPuntos("agilidad", 5);
        pj.equiparItem("Túnica ligera");
        pj.mostrarEstado();

        pj.cancelarCambiosTemporales();
        pj.mostrarEstado();

        PersonajeMemento previo = historial.deshacer();
        if (previo != null) pj.restaurar(previo);
        pj.mostrarEstado();

        historial.listarBuilds();
    }
}
