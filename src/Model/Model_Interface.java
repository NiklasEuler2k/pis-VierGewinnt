package Model;

/**
 * Das Interface des Modells von der Perspektive des Controller Objekts.
 * Nur die im Interface enthaltenden Methoden sind für die Controller Klasse sichtbar.
 */
public interface Model_Interface {


    void setGesendeteDaten(String s);

    int[] getFuellstand();

    Spieler getPlayerEnum();

    String getGesendeteDaten();

    void zug(int spaltenNummer);

    int gewinnBedingung();

    boolean istSpalteVoll(int spaltenNummer);

    String loeseTCPSpielerZugAus(int x, int y, float rectBreite);

    void setSpielfeld(int[] Spielfeld);

    void setFuellstand(int[] fuellstand);

}
