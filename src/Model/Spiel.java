package Model;

import java.io.IOException;

/**
 * Die Klasse Spiel implemntiert das Model_Interface und verwaltet die Spiellogik in meinem Programm.
 * Der Controller kann nur ueber das Model_Interface auf sie zugreifen.
 */
public class Spiel implements Model_Interface {
    // Globale Variablen
    private final int reihenUndSpalten = 42;
    private final int spalten = 7;
    private int[] spielfeld;
    private int[] fuellstand;
    private Spieler spieler;
    private TCPSpielerClient TCPSpielerClient;
    private TCPServer TCPServer;
    private String gesendeteDaten;

    private boolean withNetwork = true;


    /**
     * Der Konstruktor Spiel() verstetzt das Modell in einen Anfangszustand, wenn es instanziert wird.
     * Ein neues Spielfeld- und Fuellstand Array wird erstellt die Enumaration Spieler wird auf Spieler1 gesetzt.
     * Außerdem wird der Server- und der Client-Thread gestartet.
     */
    public Spiel(boolean withNetwork) {
        this.withNetwork = withNetwork;
        this.spieler = Spieler.Spieler1;
        this.spielfeld = new int[reihenUndSpalten];
        this.fuellstand = new int[spalten];
        if(withNetwork){
            try {
                TCPServer = new TCPServer(9494, this);
                TCPServer.start();
                TCPSpielerClient = new TCPSpielerClient("127.0.0.1", 9494);
                TCPSpielerClient.start();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Spiel(){
        this(true);
    }

    // getter und setter

    /**
     * Die Methode getSpielfeld() gibt das Array spielfeld zurueck.
     *
     * @return
     */
    public int[] getSpielfeld() {
        return spielfeld;
    }

    /**
     * Die Methode getFuellstand() gibt das Array fuellstand zurueck.
     *
     * @return
     */
    @Override
    public int[] getFuellstand() {
        return fuellstand;
    }

    /**
     * Die Methode getSpielerEnum() gibt die Variable spieler zurueck.
     *
     * @return
     */
    @Override
    public Spieler getPlayerEnum() {
        return spieler;
    }

    /**
     * Die Methode getGesendeteDaten() gibt die Variable gesendeteDaten zurueck.
     *
     * @return
     */
    @Override
    public String getGesendeteDaten() {
        return gesendeteDaten;
    }

    /**
     * Die Methode setPlayerEnum(Spieler spielerEnum) setzt den Wert der Variable spieler auf den uebergebenen Spieler spielerEnum.
     *
     * @param spielerEnum
     */
    public void setPlayerEnum(Spieler spielerEnum) {
        this.spieler = spielerEnum;
    }

    /**
     * Die Methode setSpielfeld(int[] spielfeld) setzt den Wert der Variable spielfeld auf das uebergebene int[] Spielfeld Array.
     *
     * @param spielfeld
     */
    public void setSpielfeld(int[] spielfeld) {
        this.spielfeld = spielfeld;
    }

    /**
     * Die Methode setFuellstand(int[] fuellstand) setzt den Wert der Variable fuellstand auf das uebergebene int[] fuellstand Array.
     *
     * @param fuellstand
     */
    public void setFuellstand(int[] fuellstand) {
        this.fuellstand = fuellstand;
    }

    /**
     * Die Methode setGesendeteDaten(String s) setzt den Wert der Variable gesendeteDaten auf den uebergebenen String s.
     *
     * @param s
     */
    @Override
    public void setGesendeteDaten(String s) {
        this.gesendeteDaten = s;
    }


    //Spielerwechsel
    private void spielerWechsel() {
        switch (spieler) {
            case Spieler1 -> {
                setPlayerEnum(Spieler.Spieler2);
            }
            case Spieler2 -> {
                setPlayerEnum(Spieler.Spieler1);
            }
        }
    }

    /**
     * Die Methode zug() nimmt eine Spaltennummer als Parameter entgegen. Zuerst wird ueberprueft ob die uebergebene Spalte voll ist (durch Abfrage des Fuellstands des Arrays fuellstand).
     * Ist dies nicht der Fall, wird je nachdem welcher Spieler an der Reihe ist, eine 1 fuer Spieler1 , oder eine -1 fuer Spieler2, in das Array spielfeld platziert(this.getSpielfeld()[spaltenNummer + 34 - this.getFuellstand()[spaltenNummer - 1] * 7] = 1(oder -1).
     * Anschließend wird der Fuellstand der Spalte um 1 erhoeht(getFuellstand()[spaltenNummer - 1]++) und es wird ueberprueft ob eine Gewinnbedingung besteht.
     * Wenn ja, wird das Spielfeld mit printSpielfeld() geprintet und die Methode gameOver() aufgerufen. Ansonsten wird das Spielfeld geprintet und der Spieler gewechselt mit spielerWechsel().
     *
     * @param spaltenNummer
     */
    // Spielerzug
    @Override
    public void zug(int spaltenNummer) {
        // 1 fuer Spieler 1 und 2 fuer Spieler 2
        if (this.getFuellstand()[spaltenNummer - 1] < 6) {
            if (getPlayerEnum() == Spieler.Spieler1) {
                getSpielfeld()[spaltenNummer + 34 - getFuellstand()[spaltenNummer - 1] * 7] = 1;
                getFuellstand()[spaltenNummer - 1]++;
            } else if (getPlayerEnum() == Spieler.Spieler2) {
                getSpielfeld()[spaltenNummer + 34 - getFuellstand()[spaltenNummer - 1] * 7] = -1;
                getFuellstand()[spaltenNummer - 1]++;
            }

            switch (spaltenNummer) {
                case 1, 2, 3, 4, 5, 6, 7 -> {
                    if (gewinnBedingung() >= 1 && gewinnBedingung() <= 3) {
                        printSpielfeld();
                        gameOver();
                    } else {
                        printSpielfeld();
                        spielerWechsel();
                    }
                }
            }
        } else {
            System.out.println("Spalte " + spaltenNummer + " ist voll!");
        }
        // nach jedem erfolgreichen Zug wird Grid geprintet, der Spieler gewechselt und ein erneuter Zug gestartet. Ist die ausgewaehlte Spalte voll, dann wird der else-Block ausgefuehrt

    }

    /**
     * In dieser Methode werden die Daten (int x,int y und float rectBreite) ueber eine TCP-Verbindung von dem TCPSpielerClient an den TCPServer geschickt.
     * Nach einem kleinem Timeout werden die gesendeten Daten wieder zurueckgegeben und weiterverwendet. Ist dies nicht der Fall wird null returned und der Zug kann nicht ausgeloest werden.
     * @param x
     * @param y
     * @param rectBreite
     * @return
     */
    @Override
    public String loeseTCPSpielerZugAus(int x, int y, float rectBreite) {
        setGesendeteDaten(null);
        TCPSpielerClient.sendeDaten(x, y, rectBreite);
        synchronized (this) {
            try {
                this.wait(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (getGesendeteDaten() == null) {
            System.out.println("Timeout wurde erreicht, Daten wurden nicht erhalten");
            return null;
        }
        return getGesendeteDaten();
    }


    // Spielfeld ausgeben
    private void printSpielfeld() {

        System.out.println("\n| " + 1 + " | " + 2 + " | " + 3 + " | " + 4 + " | " + 5 + " | " + 6 + " | " + 7 + " | ");

        for (int i = 1; i < 43; i++) {
            if (i % 7 == 1) {
                for (int k = 0; k < 7; k++) {
                    System.out.print(k == 0 ? "|" + "___" + "|" : "___" + "|");
                }
                System.out.println();
            }
            switch (getSpielfeld()[i - 1]) {
                case 0 -> System.out.print(i % 7 == 1 ? "|   |" : "   |");
                case 1 -> System.out.print(i % 7 == 1 ? "| 1 |" : " 1 |");
                case -1 -> System.out.print(i % 7 == 1 ? "|-1 |" : "-1 |");
            }
            if (i % 7 == 0) {
                System.out.println();
            }
            if (i == 42) {
                for (int j = 0; j < 7; j++) {
                    System.out.print(j == 0 ? "|" + "___" + "|" : "___" + "|");
                }
            }
        }
        System.out.println();
    }

    interface Lamda {
        int check(int a, int b, int c, int d);
    }


    /**
     * Die Methode gewinnBedingung() prueft das aktuelle Spielfeld auf Gewinnbedingungen.
     * Es wird durch das Spielfeld iteriert und dabei ueberprueft, ob es vertikal, horizontal oder diagonal vier gleiche int Werte(-1 oder 1) gibt.
     * Dies wird mithilfe einer Lambda-Funktion durchgefuehrt, die die Werte der vier Werte addiert und das Ergebnis zurueckgibt.
     * Wenn das Ergebnis 4 ist, bedeutet dies, dass der erste Spieler gewonnen hat.
     * Wenn das Ergebnis -4 ist, bedeutet dies, dass der zweite Spieler gewonnen hat.
     * Wenn keine Gewinnbedingungen erfuellt sind und das Spielfeld voll ist, gibt die Methode 3 zurueck, was auf ein Unentschieden hinweist.
     * Ansonsten wird eine 0 zurueckgegeben.
     * @return
     */
    @Override
    public int gewinnBedingung() {
        int bedingung = 0;
        int unentschiedenZaehler = 0;
        for (int i = 1; i <= spalten; i++) {
            if (istSpalteVoll(i)) {
                unentschiedenZaehler++;
            }
        }
        if (unentschiedenZaehler == spalten) {
            return 3;
        }
        for (int i = 0; i < reihenUndSpalten; i++) {
            Lamda lamda = (int wert1, int wert2, int wert3, int wert4) -> wert1 + wert2 + wert3 + wert4;
            //vertikal
            if (i < 21) {
                switch (lamda.check(getSpielfeld()[i], getSpielfeld()[i + 7], getSpielfeld()[i + 2 * 7], getSpielfeld()[i + 3 * 7])) {
                    case 4 -> bedingung = 1;
                    case -4 -> bedingung = 2;
                }
                // horizontal
            }
            if (i % 7 < 4) {
                switch (lamda.check(getSpielfeld()[i], getSpielfeld()[i + 1], getSpielfeld()[i + 2], getSpielfeld()[i + 3])) {
                    case 4 -> bedingung = 1;
                    case -4 -> bedingung = 2;
                }
            }
            // diagonal rechts
            if (i > 20 && i % 7 < 4) {
                switch (lamda.check(getSpielfeld()[i], getSpielfeld()[i - 6], getSpielfeld()[i - 2 * 6], getSpielfeld()[i - 3 * 6])) {
                    case 4 -> bedingung = 1;
                    case -4 -> bedingung = 2;
                }
            }
            // diagonal links
            if (i > 23 && i % 7 > 2) {
                switch (lamda.check(getSpielfeld()[i], getSpielfeld()[i - 8], getSpielfeld()[i - 2 * 8], getSpielfeld()[i - 3 * 8])) {
                    case 4 -> bedingung = 1;
                    case -4 -> bedingung = 2;
                }
            }
        }
        return bedingung;
    }

    /**
     * Diese Methode ueberprueft, ob eine bestimmte Spalte (angegeben durch die Spaltennummer) voll ist.
     * Sie gibt true zurueck, wenn der Fuellstand der Spalte 6 oder hoeher ist, andernfalls gibt sie false zurueck.
     *
     * @param spaltenNummer
     * @return
     */
    @Override
    public boolean istSpalteVoll(int spaltenNummer) {
        if (getFuellstand()[spaltenNummer - 1] >= 6) {
            return true;
        }
        return false;
    }

    private boolean gameOver() {
        if (gewinnBedingung() == 1 || gewinnBedingung() == 2) {
            System.out.println(spieler + " wins");
        } else if (gewinnBedingung() == 3) {
            System.out.println("Unentschieden!");
        }
        return true;
    }

}

