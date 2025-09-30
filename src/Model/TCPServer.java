package Model;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

class TCPServer extends Thread {

    private int port;
    private Socket socket = null;
    private ServerSocket server = null;
    private Model_Interface modelInterface;

    /**
     * Erstellt eine Instanz von TCPSpielerServer, welcher ein Port zugewiesen wird.
     * Die Modell Instanz (Spiel model) wird auf das Model_Interface modelInterface uebertragen.
     *
     * @param port
     * @param model
     * @throws IOException
     */
    public TCPServer(int port, Spiel model) throws IOException {
        this.port = port;
        modelInterface = model;
    }

    /**
     * Die Methode run() laeuft parallel zum restlichen Programm.
     * Innerhalb der Methode wird versucht, einen ServerSocket auf dem angegebenen Port zu erstellen.
     * Dies geschieht durch Erstellung eines neuen ServerSocket-Objekts mit der new ServerSocket(port) Anweisung.
     * Anschließend wird auf eine Verbindungsanfrage von einem Client gewartet.
     * Sobald ein Client verbunden ist, wird eine Schleife gestartet, die die einkommenden Daten von dem Client liest und diese an das Modell ueber das ModelInterface-Objekt sendet.
     * Dies geschieht durch Erstellung eines BufferedReader-Objekts, welches die Daten aus dem InputStream des Sockets liest.
     * Der InputStream wird in einen InputStreamReader umgewandelt, bevor er an den BufferedReader Konstruktor uebergeben wird.
     * Die gelesenen Daten werden in einer String Variable gespeichert und anschließend an die Methode modelInterface.setGesendeteDaten(empfangeneDaten) uebergeben.
     * Im finally block wird versucht, den ServerSocket zu schließen und falls es zu einer IOException kommt, wird eine RuntimeException geworfen.
     */
    @Override
    public void run() {
        try {
            server = new ServerSocket(port);
            System.out.println("WAITING FOR CLIENT");
            socket = server.accept();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("CLIENT CONNECTED");

        try {
            String empfangeneDaten;
            while (true) {
                var reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                empfangeneDaten = reader.readLine();
                modelInterface.setGesendeteDaten(empfangeneDaten);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                server.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}