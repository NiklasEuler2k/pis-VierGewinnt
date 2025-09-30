package View;


class Chip {
    float rot;
    float gruen;
    float blau;
    float posX;
    float posY;
    float breite;
    float hoehe;

    /**
     * Der Konstruktor Chip versetzt die erstellten Chips Objekte mit einem definierten Anfangszustand. Dazu gehoert ein rot,gruen und blau Wert und eine X-Koordinate und eine Y-Koordinate,
     * welche als Parameter angegeben werden.
     * @param rot
     * @param gruen
     * @param blau
     * @param posX
     * @param posY
     */
    public Chip(float rot, float gruen, float blau, float posX, float posY) {
        this.rot = rot;
        this.gruen = gruen;
        this.blau = blau;
        this.posX = posX;
        this.posY = posY;
        this.breite = 90;
        this.hoehe = 90;
    }

}