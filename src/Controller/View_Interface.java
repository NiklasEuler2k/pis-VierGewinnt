package Controller;

/**
 * Diese Interface enthaelt alle noetigen Methoden der View Klasse auf welche der Controller Zugriff haben muss.
 * Der View enthaelt natuerlich auch Methoden, auf welche der Controller nicht zugreifen muss.
 */
public interface View_Interface {
    void zugView(int spaltenNummer, int Listenindex, String spieler, int[] fuellstand);

    void drawStart();

    void drawEnde();

    void spielFeldErstellen(String spieler);

    void setController(Controller_Interface controller);

    void reset();

    void positionChips();

}
