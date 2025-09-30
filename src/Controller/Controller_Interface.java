package Controller;

/**
 *  Das Interface des Controllers von der Perspektive des View Objekts.
 *  Nur die im Interface enthaltenden Methoden sind fuer den View sichtbar.
 */
public interface Controller_Interface {

    int gewinnCondController();

    String getSpielerController();

    void aktualisieren();

    void benutzerEingabe(int x, int y, float rectBreite);

}
