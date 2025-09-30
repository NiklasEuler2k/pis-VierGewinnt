import Model.*;
import org.junit.*;


import static org.junit.Assert.*;

public class VierGewinntTests {

    Spiel spiel;

    @Before
    public void setUp() {
        spiel = new Spiel(false);
    }


    @Test
    public void spieler2Sieg() {
        for (int j = 1; j < 5; j++) {
            for (int i = 1; i <= 7; i++) {
                if (spiel.gewinnBedingung() == 0) {
                    spiel.zug(i);
                    assertEquals(j, spiel.getFuellstand()[i - 1]);
                }
            }
        }
    }

    @Test
    public void spieler1Sieg() {
        spiel.setPlayerEnum(Spieler.Spieler2);
        for (int j = 1; j < 5; j++) {
            for (int i = 1; i <= 7; i++) {
                if (spiel.gewinnBedingung() == 0) {
                    spiel.zug(i);
                    assertEquals(j, spiel.getFuellstand()[i - 1]);
                }
            }
        }
    }

    @Test
    public void testFillColumn() {
        spiel.getFuellstand()[0] = 6;
        assertTrue(spiel.istSpalteVoll(1));
    }

}