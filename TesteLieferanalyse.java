import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;

public class TesteLieferanalyse
{
    private Lieferanalyse analyse;
    private Firma firma;
    private Lieferant lieferant1;
    private Lieferant lieferant2;
    private Lieferant lieferant3;
    
    @BeforeEach
    public void setUp(){
    analyse = new Lieferanalyse();
    firma = new Firma();
    lieferant1 = new Lieferant("Supplier A");
    lieferant2 = new Lieferant("Supplier B");
    lieferant3 = new Lieferant("Supplier C");
}
/**
 * Test: multiple suppliers with equal shares
 */
@Test
public void testEinzelnerLieferant(){
    HashMap<Lieferant, Double> lieferanten = new HashMap<>();
    lieferanten.put(lieferant1, 1000.0);
    firma.setLieferanten(lieferanten);
    double anteil = analyse.getUmsatzanteil(firma, lieferant1);
    assertEquals(100.0, anteil, 0.001, "Single supplier should have 100% share");
}

@Test
public void testMehrereLieferantenGleicheAnteile(){
    HashMap<Lieferant, Double> lieferanten = new HashMap<>();
    lieferanten.put(lieferant1, 500.0);
    lieferanten.put(lieferant2, 500.0);
    firma.setLieferanten(lieferanten);
    
    double anteil1 = analyse.getUmsatzanteil(firma, lieferant1);
    double anteil2 = analyse.getUmsatzanteil(firma, lieferant2);
    
    assertEquals(50.0, anteil1, 0.001, "Each supplier should have 50% share");
    assertEquals(50.0, anteil2, 0.001, "Each supplier should have 50% share");
    
}
/**
 * Test empty supplier list
 */
@Test
public void testLeereLieferantenliste(){
    HashMap<Lieferant, Double> lieferanten = new HashMap<>();
    firma.setLieferanten(lieferanten);
    
    double anteil = analyse.getUmsatzanteil(firma, lieferant1);
    assertEquals(0.0, anteil, 0.001, "Empty supplier list should return 0%");
}
/**
 * Test null supplier
 */
@Test
public void testNullLieferantenliste(){
    firma.setLieferanten(null);
    
    double anteil = analyse.getUmsatzanteil(firma, lieferant1);
    assertEquals(0.0, anteil, 0.001, "Null supplier list should return 0%");
}
}