package fr.team92.lpm.tp1.src5;

import fr.team92.lpm.tp1.src1.Receiver;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SenderConverterTest {

    private Sender<Integer> iSender;
    private Sender<String>  sSender;
    private Sender<Double>  dSender;

    private Receiver<String>  strReceiver;
    private Receiver<String>  strReceiverBis;
    private Receiver<Double>  dblReceiver;
    private Receiver<Integer> intReceiver;

    private List<String>  histStr;
    private List<String>  histStrBis;
    private List<Double>  histDbl;
    private List<Integer> histInt;

    private Converter<Integer, String> intToStr;
    private Converter<Integer, Double> intToHalfDouble;
    private Converter<String, Integer>  strToLen;

    @BeforeAll
    public void setUp() {
        iSender = new Sender<>();
        sSender = new Sender<>();
        dSender = new Sender<>();

        histStr    = new ArrayList<>();
        histStrBis = new ArrayList<>();
        histDbl    = new ArrayList<>();
        histInt    = new ArrayList<>();

        strReceiver = new Receiver<String>() {
            @Override public void accept(String message) {
                System.out.println("\tstrReceiver a reçu : " + message);
                histStr.add(message);
            }
        };
        strReceiverBis = new Receiver<String>() {
            @Override public void accept(String message) {
                System.out.println("\tstrReceiverBis a reçu : " + message);
                histStrBis.add(message);
            }
        };
        dblReceiver = new Receiver<Double>() {
            @Override public void accept(Double message) {
                System.out.println("\tdblReceiver a reçu : " + message);
                histDbl.add(message);
            }
        };
        intReceiver = new Receiver<Integer>() {
            @Override public void accept(Integer message) {
                System.out.println("\tintReceiver a reçu : " + message);
                histInt.add(message);
            }
        };

        sSender.add(strReceiver);
        sSender.add(strReceiverBis);
        dSender.add(dblReceiver);

        intToStr = new Converter<Integer, String>() {
            @Override public String convert(Integer t) { return "S:" + t; }
        };
        intToHalfDouble = new Converter<Integer, Double>() {
            @Override public Double convert(Integer t) { return t / 2.0; }
        };
        strToLen = new Converter<String, Integer>() {
            @Override public Integer convert(String s) { return s.length(); }
        };
    }

    @Test
    @Order(1)
    public void testAddConverter() {
        System.out.println("\n Ajout d'un convertisseur Integer->String entre iSender et sSender :");
        assertDoesNotThrow(() -> iSender.add(sSender, intToStr));
    }

    @Test
    @Order(2)
    public void testEnvoiApresAddConverter() {
        System.out.println("\n Envoi de 3 Integer (1,2,3) via iSender :");
        List<Integer> msgs = Arrays.asList(1, 2, 3);
        assertDoesNotThrow(() -> iSender.sendAll(msgs));

        assertEquals(3, histStr.size());
        assertEquals(3, histStrBis.size());
        for (int i = 0; i < msgs.size(); i++) {
            assertEquals("S:" + msgs.get(i), histStr.get(i));
            assertEquals("S:" + msgs.get(i), histStrBis.get(i));
        }
    }

        @Test
    @Order(3)
    public void testAddSecondConverter() {
        System.out.println("\n Ajout d'un convertisseur Integer->Double iSender -> dSender");
        assertDoesNotThrow(() -> iSender.add(dSender, intToHalfDouble));

        assertEquals(3, histDbl.size(), "dSender doit contenir 3 éléments rejoués (0.5, 1.0, 1.5)");
        assertEquals(0.5, histDbl.get(0), 1e-9);
        assertEquals(1.0, histDbl.get(1), 1e-9);
        assertEquals(1.5, histDbl.get(2), 1e-9);
    }

    @Test
    @Order(4)
    public void testEnvoiApresAddSecondConverter() {
        System.out.println("\n Envoi de 3 Integer (4,5,6) via iSender");
        List<Integer> msgs = Arrays.asList(4, 5, 6);
        assertDoesNotThrow(() -> iSender.sendAll(msgs));

        assertEquals(6, histStr.size(), "sSender doit avoir 6 éléments au total (S:1..S:6)");
        assertEquals(6, histStrBis.size(), "strReceiverBis doit avoir 6 éléments au total (S:1..S:6)");
        for (int i = 0; i < msgs.size(); i++) {
            assertEquals("S:" + msgs.get(i), histStr.get(i + 3));
            assertEquals("S:" + msgs.get(i), histStrBis.get(i + 3));
        }

        assertEquals(6, histDbl.size(), "dSender doit avoir 6 éléments au total (0.5..3.0)");
        assertEquals(2.0, histDbl.get(3), 1e-9);
        assertEquals(2.5, histDbl.get(4), 1e-9);
        assertEquals(3.0, histDbl.get(5), 1e-9);
    }

    @Test
    @Order(5)
    public void testChainageConvertisseurs() {
        System.out.println("\n Chaînage de convertisseurs iSender -> sSender -> lenSender");
        Sender<Integer> lenSender = new Sender<>();
        lenSender.add(intReceiver);
        sSender.add(lenSender, strToLen);

        iSender.send(99);
        assertEquals("S:99", histStr.get(histStr.size() - 1));
        assertEquals(4, histInt.get(histInt.size() - 1).intValue());
    }

    @Test
    @Order(6)
    public void testGetHistory() {
        System.out.println("\n Récupération de l'historique des messages de sSender");
        List<String> derniers = new ArrayList<>();
        sSender.getHistory(derniers, 3);

        assertEquals(3, derniers.size());
        assertEquals(derniers.get(2), histStr.get(histStr.size() - 1));
        assertEquals(derniers.get(1), histStr.get(histStr.size() - 2));
        assertEquals(derniers.get(0), histStr.get(histStr.size() - 3));
    }

    @Test
    @Order(7)
    public void testExceptions() {
        System.out.println("\n Vérification des exceptions");
        assertThrows(IllegalArgumentException.class, () -> iSender.add(null, intToStr), "destination nulle => exception attendue");
        assertThrows(IllegalArgumentException.class, () -> iSender.add(sSender, null),  "converter nul => exception attendue");
        assertThrows(IllegalArgumentException.class, () -> iSender.getHistory(null, 1), "liste destination null => exception attendue");
        assertThrows(IllegalArgumentException.class, () -> iSender.getHistory(new ArrayList<Integer>(), -1), "n négatif => exception attendue");
    }

}