# 🎮 VierGewinnt – Connect Four

Dieses Projekt entstand im 2. Semester im Modul **Programmierung Interaktiver Systeme (PIS)** an der THM.  
Ziel war die Umsetzung des Spiels *Vier Gewinnt* in Java mit **MVC-Architektur** und **Processing-GUI**.  

---

## Überblick

- Zwei-Spieler-Modus (abwechselnde Züge per Maus)  
- Hover-Vorschau: zeigt an, wo der nächste Stein fällt  
- Gewinnprüfung (horizontal, vertikal, diagonal)  
- Unentschieden bei vollem Spielfeld  
- Bewusst verwendete Programmierkonzepte:
   - **Threads**:  
      - Model: TCP-Server & -Client (Kursvorgabe)  
      - View: eigene Threads zum parallelen Laden von Bildern  
   - **JUnit-Tests**: getestet wurde ausschließlich die zentrale Spiellogik (Klasse Spiel). Die Netzwerk-Komponenten (TCP-Server &                     TCP-Client) wurden bewusst nicht getestet, da sie Threads, Ports und asynchrone Kommunikation verwenden.
                      Solche Tests fallen in den Bereich von Integrationstests und waren im Rahmen der Aufgabe nicht gefordert.
   - **Lambda-Ausdruck** (Gewinnprüfung)

---

## 📸 Screenshots

![Startbildschirm](docs/startbildschirm.png)  
![Spieler 1 ist dran mit Hover-Effekt](docs/player1-hover.png)
![Spieler 2 ist dran ](docs/player2-istdran.png)  
![Gewinnanzeige](docs/endbildschirm.png)  

---

## Architektur

- **Model**: Spiellogik und enthält TCP-Server und -Client, die beim Start automatisch in eigenen Threads laufen. Züge werden lokal über Sockets verschickt und wieder empfangen. Dadurch wird einfache Netzwerk-Kommunikation simuliert, auch wenn beide Endepunkte im selben Programm laufen.
- **View**: Processing-GUI, Rendering, Bildlade-Threads  
- **Controller**: verbindet Eingaben mit der Spiellogik  
- **JUnit-Tests**: konzentrieren sich darauf die Spiellogik des Modells zu testen

---

## Starten

1. **Voraussetzungen**  
   - Empfohlen: **Java 17 oder höher**  
   - Processing-Bibliotheken (`core.jar`, `controlP5.jar`) im Ordner `lib/`

2. **Run-Konfiguration**  
   - Main-Klasse: `Main`  
   - Arbeitsverzeichnis: Projektordner `VierGewinnt/`  

3. **Starten**  
   - `Run → Run 'Main'` in IntelliJ
   - Alternativ über Konsole:
    ```bash
    javac -cp "lib/core.jar;lib/controlP5.jar;src" -d out src/Main.java
    java -cp "out;lib/core.jar;lib/controlP5.jar" Main

---

## Bewertungskriterien / Anforderungen

Das Projekt orientiert sich an folgenden Kriterien:

- **Benutzerschnittstelle**: intuitive Bedienung, sofort verständlich, visuelles Feedback.  
- **Dokumentation**: README mit Beschreibung, Screenshots und Startanleitung; JavaDoc für zentrale Klassen.  
- **Programmdesign**: saubere Trennung nach MVC; Kommunikation über Interfaces; Threads für GUI und Netzwerk.  
- **Tests**: Unit-Tests für die Spiellogik, Netzwerk bewusst ausgeschlossen.  
- **Codeumfang**(Lines of Code)  
- **Gesamteindruck**: klare Struktur, verständlicher Code, funktionierende Umsetzung.

---

## Struktur
- VierGewinnt/
- lib/ # Bibliotheken (Processing)
- src/ # MVC-Pakete + Main
- Tests/ # JUnit-Tests
- data/ # Bilder für GUI
- docs/ # Screenshots für README
- README.md

## Hinweis

Das Projekt ist ein **Studienprojekt** und wurde nach Abgabe lediglich auf GitLab gestellt, um die Arbeitsweise und Umsetzung zu demonstrieren.