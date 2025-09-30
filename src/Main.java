import Controller.Controller;
import Model.Spiel;
import View.View;
import processing.core.PApplet;

/**
 * Die Klasse Main enthaelt die Main Methode welche das Programm ausfuehrt.
 */
public abstract class Main {
    /**
     *  Die Main methode erstellt eine Modell, Controller und View Instanz.
     *  Es verknuepft sie und startet das Programm.
     * @param args
     */
    public static void main(String[] args) {
        var model = new Spiel();
        var controller = new Controller(model);
        var view = new View();
        controller.setView(view);
        view.setController(controller);
        PApplet.runSketch(new String[]{"View"}, view);
    }
}
