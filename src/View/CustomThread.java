package View;

import processing.core.PApplet;
import processing.core.PImage;

class CustomThread extends Thread {
    private String name;
    private PImage[] bilder;
    private String[] pfade;
    private PApplet papplet;
    private int index;

    /**
     *  Dieser Konstruktor der Klasse CustomThread dient dazu den erstellten Custom Thread Objekte Argumente, wie einem Namen(String name), eine PImage array(PImage[] bilder),
     *  ein Dateinamen Array(String[] Pfade), ein PApplet objekt(PApplet papplet) und einen index(int index), zu uebergeben.
     *  Diese Argumente werden dann auf die Variablen der Klasse uebertragen.
     * @param name
     * @param bilder
     * @param pfade
     * @param papplet
     * @param index
     */
    public CustomThread(String name, PImage[] bilder, String[] pfade, PApplet papplet, int index) {
        this.name = name;
        this.bilder = bilder;
        this.pfade = pfade;
        this.papplet = papplet;
        this.index = index;
        System.out.println(name + " wird erstellt!");
    }

    /**
     * Die Methode run() ist eine Implementierung der Thread Klasse. Sie wird aufgerufen wenn ein Thread der Klasse CustomThread gestartet wird.
     * Innerhalb der Methode wird der Dateiname des zu ladenen Bildes (entsprechend dem Wert des index-Felds) aus dem Array pfade abgerufen und das Bild mithilfe der Methode loadImage() des papplet-Objekts geladen.
     */
    public void run() {
        String p = pfade[index];
        bilder[index] = papplet.loadImage(p);
        System.out.println("Loaded: " + index);
        System.out.println(this.name + " ist beendet!");
    }

}
