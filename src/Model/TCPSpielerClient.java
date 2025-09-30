package Model;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

class TCPSpielerClient extends Thread {

    private Socket socket = null;
    private PrintWriter writer = null;
    private String ip;
    private int port;

    /**
     *Erstellt eine Instanz von TCPSpielerClient, welcher ein Port und eine IP zugewiesen wird.
     * @param ip
     * @param port
     * @throws IOException
     */
    public TCPSpielerClient(String ip, int port) throws IOException {
        this.ip = ip;
        this.port = port;
    }

    /**
     * Die Methode run() laeuft parallel zum restlichen Programm.
     * Innerhalb der Methode wird versucht, eine Verbindung zu einem Socket mit der IP-Adresse und dem Port herzustellen.
     * Die Verbindung wird durch Erstellung eines neuen Socket-Objekts mit der new Socket(ip, port) Anweisung hergestellt.
     * Wenn die Verbindung erfolgreich hergestellt wurde, wird ein PrintWriter-Objekt erstellt, um Daten an den Socket zu senden.
     * Dies geschieht durch Aufruf und Uebergabe der Methode socket.getOutputStream(),
     * sowie einer boolean true Wert, welcher angibt dass das Schreiben automatisch geflusht werden soll, an den Konstruktor von PrintWriter.
     * Falls es zu einer IOException kommt, wird eine RuntimeException geworfen, die die urspruengliche IOException als Ursache enthaelt.
     */
    @Override
    public void run() {
        try {
            this.socket = new Socket(ip, port);
            this.writer = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    void sendeDaten(int x, int y, float rectBreite) {
        writer.println(x + "," + y + "," + rectBreite);
    }
}

