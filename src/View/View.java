package View;

import Controller.*;
import processing.core.*;

import java.util.*;

/**
 * Die Klasse View erweitert die Klasse PApplet und implementiert das View Interface. Sie ist dafuer zustaendig the Processing GUI bereit zu stellen.
 */
public class View extends PApplet implements View_Interface {

    private float rectBreite = 125;
    private float rectHoehe = 100;
    private ArrayList<Chip> chips;
    private Controller_Interface controllerInterface;
    private PImage[] bilder;
    private String[] pfade;
    private PFont schrift;
    private PFont nummerierung;

    /**
     * Der View() Konstruktor erstellt eine Instanz von View
     */
    public View() {

    }

    /**
     * Die Methode void setController() setzt die controllerInterface Variable der View Klasse auf das ueber die Parameter uebergebene Controller_Interface. Sie verbindet den View mit dem Controller,
     * sodass Methoden der Controller-Klasse in dem View aufgerufen werden koennen.
     *
     * @param controllerInterface
     */
    public void setController(Controller_Interface controllerInterface) {
        this.controllerInterface = controllerInterface;
    }

    /**
     * Die Methode void settings() ist fuer die Grafikeinstellungen der GUI verantwortlich. Void fullScreen() setzt die Fenstergroeße des Spiels auf Vollbild.
     */
    public void settings() {
        fullScreen();
    }

    /**
     * Die Methode void setup() ist dafuer verantwortlich die benoetigten Variablen, Instanzen etc., welche fuer die Erstellung der GUI benoetigt werden, zu initalisieren.
     * Zunaechst wird eine ArrayList mit Objekten der Klasse Chip befuellt, welche alle standardmaeßig weiß sind. Danach wird ein PImage Array der Laenge 4 erzeugt und ein String Array der Laenge 4, welches die Dateinamen
     * der zu ladenen Bilder beeinhaltet. Fuer jedes dieser Bilder wird ein Thread der Klasse CustomThread erzeugt, um jeweils ein Bild zu laden.
     * Zu guter letzt werden 2 Schriftarten der Klasse PFont erstellt.
     */
    public void setup() {
        chips = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                chips.add(new Chip(255, 255, 255, 585 + j * rectBreite, 300 + i * rectHoehe));
            }
        }

        bilder = new PImage[4];
        pfade = new String[]{"data/VierGewinnt.png", "data/startBildschirm.png", "data/hintergrund.png", "data/ende.png"};
        var t = new CustomThread[4];
        for (int i = 0; i < 4; i++) {
            t[i] = new CustomThread("Thread" + (i + 1), bilder, pfade, this, i);
            t[i].start();
        }

        schrift = createFont("Georgia Bold", 100, true);
        nummerierung = createFont("Arial Bold", 80, true);
    }

    /**
     * Die Methode void zugView() wurde durch das View_Interface implementiert und hat 4 Parameter. Einmal den momentanen Spieler(String spieler), einen Spaltennummer(int spaltennummer), einen Index (int listenindex)
     * und ein Fuellstand Array(int[] fuellstand). Mithilfe der Berechnung "listenindex - 7 * fuellstand[spaltennummer - 1" wird die Position des Chips herausgefunden an dem der Chip in der Gui gesetzt werden soll.
     * Die Farbe dieses Chips wird dann je nach Spieler gelb oder rot gefaerbt.
     *
     * @param spaltenNummer
     * @param listenindex
     * @param spieler
     * @param fuellstand
     */
    @Override
    public void zugView(int spaltenNummer, int listenindex, String spieler, int[] fuellstand) {
        switch (spieler) {
            case "Spieler1" -> {
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).rot = 255;
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).gruen = 0;
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).blau = 0;
            }
            case "Spieler2" -> {
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).rot = 255;
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).gruen = 225;
                chips.get(listenindex - 7 * fuellstand[spaltenNummer - 1]).blau = 0;
            }
        }
    }

    /**
     * Die Methode void draw() wird in Processing verwendet, um graphische Inhalte auf dem Bildschirm zu zeigen.
     * Hier wird ueber die Controller_Interface Instanz die aktualisieren() Methode in dem Controller aufgerufen, welche letztendlich entscheidet was
     * und wann graphisch durch die draw() Methode angezeigt werden soll.
     */
    public void draw() {
        controllerInterface.aktualisieren();
    }

    /**
     * Die Methode void drawStart() wird durch das View_Interface implementiert und ist dafuer zustaendig die graphischen Inhalte des Startbildschirms anzuzeigen.
     * Hier wird einmal der Hintergrund festgelegt, 2 Bilder werden platziert und die Methode Startdesign() wird aufgerufen, in der weitere graphische Inhalte gezeichnet werden.
     */
    @Override
    public void drawStart() {
        if (bilder[1] != null && bilder[0] != null) {
            background(255, 250, 205);
            image(bilder[1], 0, 0);
            startDesign();
            image(bilder[0], 270, 90);
        }
    }

    /**
     * Die Methode void drawEnde() wird durch das View_Interface implementiert und ist dafuer zustaendig die graphischen Inhalte des Endbildschirms anzuzeigen.
     * Hier wird einmal der Hintergrund aktualisiert, ein Bild wird gezeigt und 2 weiter Methode werden aufgerufen, welche weiter graphische Inhalte zeichnen.
     */
    @Override
    public void drawEnde() {
        background(255, 250, 205);
        if (bilder[3] != null) {
            image(bilder[3], -50, 30);
        }
        drawChips();
        endeDesign();
    }

    /**
     * Die mousePressed() Methode ist eine Methode von Processing, welche aufgerufen wird wenn eine Maustaste gedrueckt wird.
     * Hier wird ueber die Controller_Interface Instanz die benutzerEingabe() Methode in dem Controller aufgerufen, welche letztendlich entscheidet was
     * passiert, wenn eine Maustaste gedrueckt wird.
     */
    @Override
    public void mousePressed() {
        controllerInterface.benutzerEingabe(mouseX, mouseY, rectBreite);
    }

    /**
     * Die Methode void spielFeldErstellen() wird durch das View_Interface implementiert und ist dafuer zustaendig die graphischen Inhalte des Spiels zu zeichnen.
     * Sie aktualisiert den Hintergrund, zeigt ein Bild an, stellt das Spielbrett dar und ruft weitere Methode auf, die zusaetzliche graphische Inhalte anzeigen.
     *
     * @param spieler
     */
    @Override
    public void spielFeldErstellen(String spieler) {
        background(255);
        strokeWeight(5);
        if (bilder[2] != null) {
            image(bilder[2], 200, 0);
        }
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                stroke(0);
                fill(25, 25, 112);
                rect(522.5f + j * rectBreite, 250 + i * rectHoehe, 125, 100);
            }
        }
        anzeige(spieler);
        zeilenHover();
        drawChips();
        nummerierung();
    }

    private void nummerierung() {
        textFont(nummerierung);
        for (int i = 0; i < 7; i++) {
            fill(0);
            text(i + 1, 522.5f + (rectBreite / 2 - 20) + i * rectBreite, 230);
        }
    }

    /**
     * Die Methode void reset() wird durch das View_Interface implementiert und ist dafuer zustaendig die Chips Objekte der ArrayList chips in ihren Anfangszustand zu versetzen.
     */
    @Override
    public void reset() {
        chips = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                chips.add(new Chip(255, 255, 255, 585 + j * rectBreite, 300 + i * rectHoehe));
            }
        }
    }


    private void drawChips() {
        strokeWeight(8);
        for (Chip chip : chips) {
            fill(chip.rot, chip.gruen, chip.blau);
            ellipse(chip.posX, chip.posY, chip.breite, chip.hoehe);
        }
    }

    private void startDesign() {
        fill(250, 219, 135);
        strokeWeight(10);
        ellipse(510, 295, 450, 450);
        strokeWeight(5);
        textFont(schrift, 60);
        if (mouseX >= 380 && mouseX <= 660 && mouseY >= 650 && mouseY <= 790) {
            fill(255, 0, 0);
            rect(380, 650, 280, 140);
            fill(255, 225, 0);
            text("PLAY", 435, 745);
        } else {
            rect(380, 650, 280, 140);
            fill(0);
            text("PLAY", 435, 745);
        }
        spielRegeln();
    }

    private void endeDesign() {
        textFont(schrift);
        switch (controllerInterface.gewinnCondController()) {
            case 1 -> {
                fill(255, 0, 0);
                text("Player 1 wins!", 295, 160);
            }
            case 2 -> {
                fill(255, 225, 0);
                text("Player 2 wins!", 295, 160);
            }
            case 3 -> {
                fill(0);
                text("Unentschieden!", 230, 160);
            }
        }
        strokeWeight(10);
        fill(255, 250, 205);
        ellipse(1588, 550, 600, 750);
        textFont(schrift, 55);
        strokeWeight(5);
        if (mouseX >= 1400 && mouseX <= 1780 && mouseY >= 320 && mouseY <= 470) {
            fill(255, 225, 0);
            rect(1400, 320, 380, 150);
            fill(255, 0, 0);
            text("PLAY AGAIN", 1405, 416);
        } else {
            fill(255, 0, 0);
            rect(1400, 320, 380, 150);
            fill(255, 225, 0);
            text("PLAY AGAIN", 1405, 416);
        }

        if (mouseX >= 1400 && mouseX <= 1780 && mouseY >= 620 && mouseY <= 770) {
            fill(255, 225, 0);
            rect(1400, 620, 380, 150);
            fill(255, 0, 0);
            text("Sure?", 1520, 716);
        } else {
            fill(255, 0, 0);
            rect(1400, 620, 380, 150);
            fill(255, 255, 0);
            text("Game Over", 1432, 716);
        }
        fill(0);
        textFont(schrift, 110);
        text("||", 1552, 577);
    }

    private void spielRegeln() {
        fill(0);
        text("Game Rules:", 1150, 380);
        textFont(schrift, 40);
        textFont(schrift, 25);
        text("Connect 4 is a two-player game in which players take \n turns dropping colored chips into a grid. \n A chip is placed by clicking on one of the grid's 7 columns. \n By hovering over a certain column, a chip preview \n appears on top of the column, and you can see \n in which column you will place the chip when clicking.", 1015, 460);
    }

    private void anzeige(String spieler) {
        textFont(schrift, 55);
        fill(0);
        text("Current Turn:", 620, 930);
        switch (spieler) {
            case "Spieler1" -> {
                fill(255, 0, 0);
                text("Player 1", 1040, 930);
            }
            case "Spieler2" -> {
                fill(255, 225, 0);
                text("Player 2", 1040, 930);
            }
        }
    }

    private void zeilenHover() {
        for (int i = 0; i < 8; ++i) {
            if (mouseX >= 522.5 && mouseX <= 522.5 + rectBreite * i && mouseY >= 250 && mouseY <= 850) {
                if ("Spieler1".equals(controllerInterface.getSpielerController())) {
                    fill(255, 0, 0);
                    ellipse(585 + rectBreite * --i, 200, 90, 90);
                    break;
                } else {
                    fill(255, 225, 0);
                    ellipse(585 + rectBreite * --i, 200, 90, 90);
                    break;
                }
            }
        }
    }

    /**
     * Die Methode void positionChips() verschiebt die X-Koordinate der Chips um 300, bevor der Endbildschirm angezeigt wird.
     */
    public void positionChips() {
        for (Chip chip : chips) {
            chip.posX = chip.posX - 300;
        }
    }


}