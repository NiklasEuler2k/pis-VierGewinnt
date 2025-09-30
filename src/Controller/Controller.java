package Controller;

import Model.Model_Interface;

/**
 * Die Controller Klasse verwaltet die Benutzereingaben der Anwendung , modifiziert das Modell und den View und entscheidet was und wann in der GUI angezeigt werden soll.
 */
public class Controller implements Controller_Interface {
    private Model_Interface modelInterface;
    private View_Interface viewInterface;
    private SpielStatus status;

    /**
     * Erstellt einen Controller Instanz mit dem angegebenen Model-Interface, welches mit dem Controller Objekt verknuepft wird.
     * Der Status des Programms wird bei dem Aufruf des Konstruktors StartBildschirm gesetzt.
     *
     * @param model
     */
    public Controller(Model_Interface model) {
        this.status = SpielStatus.StartBildschirm;
        this.modelInterface = model;
    }

    /**
     * Setzt die Schnittstelle(das View_Interface) zwischen dem Controller und dem View.
     *
     * @param view
     */
    public void setView(View_Interface view) {
        this.viewInterface = view;
    }

    /**
     * Setzt den Status der Controller Instanz auf den in den Parameter uebergebenen Spielstatus.
     *
     * @param status
     */
    public void setStatus(SpielStatus status) {
        this.status = status;
    }

    /**
     * Die Methode getFuellstandController() gibt ueber das Model_Interface den momentanen Fuellstand des Spielbretts des Models zurueck.
     *
     * @return
     */
    public int[] getFuellstandController() {
        return modelInterface.getFuellstand();
    }

    /**
     * Loest einen Spielzug im Modell und im View aus. Es wird zunaechst ueberprueft, ob die angegebene Spalte(int Spaltennummer) voll ist.
     * Wenn nicht, wird die Methode zugView() ueber das View_Interface aufgerufen, um den Zug in der GUI darzustellen.
     * Anschließend wird die Methode zug() des Model-Interfaces aufgerufen, um den Zug im Modell durchzufuehren.
     * Wenn der Zug einen Gewinner bestimmt hat, wird die Methode positionChips() ueber das View-Interface aufgerufen und der Status des Spiels wird auf SpielVorbei gesetzt.
     * @param spaltenNummer
     * @param listenindex
     */
    public void zugController(int spaltenNummer, int listenindex) {
        if (!istSpalteVollController(spaltenNummer)) {
            viewInterface.zugView(spaltenNummer, listenindex, getSpielerController(), getFuellstandController());
        }
        modelInterface.zug(spaltenNummer);
        if (gewinnCondController() != 0) {
            viewInterface.positionChips();
            status = SpielStatus.SpielVorbei;
        }
    }

    /**
     * Die Methode gewinnCondController() gibt ueber das Model_Interface einen int Wert zurueck, welcher aussagt ob eine Gewinnsituation eingetreten ist.
     * @return
     */
    @Override
    public int gewinnCondController() {
        return modelInterface.gewinnBedingung();
    }

    /**
     * Die Methode getSpielerController() gibt den Namen der aktuellen Spieler-Konstante zurueck, die im Modell gespeichert ist.
     * @return
     */
    @Override
    public String getSpielerController() {
        return modelInterface.getPlayerEnum().toString();
    }

    /**
     *  ueberprueft, ob die angegebene Spalte voll ist, in dem die Methode istSpaltevoll(spaltennummer) zurueckgegeben wird.
     * @param spaltenNummer
     * @return
     */
    public boolean istSpalteVollController(int spaltenNummer) {
        return modelInterface.istSpalteVoll(spaltenNummer);
    }

    /**
     * Die Methode aktualisieren() wird ueber die draw() Methode der View Klasse aufgerufen(controllerInterface.aktualisieren()) und dient dazu,
     * die Anzeige entsprechend dem aktuellen Spielstatus zu aktualisieren. Sie ermoeglicht es, die Anzeige an die aktuelle Situation im Spiel anzupassen.
     */
    @Override
    public void aktualisieren() {
        switch (status) {
            case StartBildschirm -> {
                viewInterface.drawStart();
            }
            case Spiel -> {
                viewInterface.spielFeldErstellen(getSpielerController());
            }
            case SpielVorbei -> {
                viewInterface.drawEnde();
            }
        }
    }

    /**
     * Die Methode benutzerEingabe() wird verwendet,
     * um die Eingaben des Benutzers zu verarbeiten und die entsprechenden Methoden je nach Spielstatus aufzurufen, indem sie ueber die mousePressed(controllerInterface.benutzerEingabe(mouseX, mouseY, rectBreite) Methode in dem View aufgerufen wird.
     * Beim Status StartBildschirm wird zum Bespiel durch das clicken des Play-Buttons des Status zum Status Spiel geaendert.
     * Ist der Status Spiel und man clickt auf eine beliege Spalte des Spielbretts in GUI, wird die Methode loeseTCPSpielerZugAus(x, y, rectBreite) im Modell ueber das Model_Interface ausgeloest.
     * In dieser Methode werden die Daten (x,y und rectBreite) ueber eine TCP-Verbindung von dem TCPSpielerClient an den TCPServer geschickt.
     * Nach einem kleinem Timeout werden die gesendeten Daten wieder zurueckgegeben und weiterverwendet.
     * Ist der Status Spielvorbei, kann man entweder auf einen Play Again-Button clicken, oder auf einen Game Over-Button, der das Programm beendet.
     * Der Play Again-Button setzt das Spielfeld und den Fuellstand ueber das Model_Interface auf ihren Anfangszustand, sowie die Chip ArrayList in der View Klasse ueber das View_Interface.
     * @param x
     * @param y
     * @param rectBreite
     */
    @Override
    public void benutzerEingabe(int x, int y, float rectBreite) {
        switch (status) {
            case StartBildschirm -> {
                if (x >= 380 && x <= 660 && y >= 650 && y <= 790) {
                    status = SpielStatus.Spiel;
                }
            }
            case Spiel -> {
                if (gewinnCondController() == 0) {
                    if (x >= 522.5 && x <= 522.5 + rectBreite * 7 && y >= 250 && y <= 850) {
                        String empfangeneDaten = modelInterface.loeseTCPSpielerZugAus(x, y, rectBreite);
                        String[] arr;
                        arr = empfangeneDaten.split(",");

                        if (Integer.parseInt(arr[0]) >= 522.5 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(1, 35);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 2 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(2, 36);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) * 2 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 3 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(3, 37);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) * 3 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 4 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(4, 38);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) * 4 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 5 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(5, 39);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) * 5 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 6 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(6, 40);
                        }
                        if (Integer.parseInt(arr[0]) >= 522.5 + Float.valueOf(arr[2]) * 6 && Integer.parseInt(arr[0]) <= 522.5 + Float.valueOf(arr[2]) * 7 && Integer.parseInt(arr[1]) >= 250 && Integer.parseInt(arr[1]) <= 850) {
                            zugController(7, 41);
                        }
                    }
                }
            }
            case SpielVorbei -> {
                if (x >= 1400 && x <= 1780 && y >= 320 && y <= 470) {
                    modelInterface.setSpielfeld(new int[42]);
                    modelInterface.setFuellstand(new int[7]);
                    viewInterface.reset();
                    setStatus(SpielStatus.StartBildschirm);
                }
                if (x >= 1400 && x <= 1780 && y >= 620 && y <= 770) {
                    System.exit(0);
                }
            }
        }
    }
}
