import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class TestReachable
{
    //Helper method to create arrayList
    
    private ArrayList<Coin> createCoins(int... values){
        ArrayList<Coin> coins = new ArrayList<>();
        for(int value : values){
            coins.add(new Coin(value));
        }
        return coins;
    }
    
    @Test
    public void testExample1_sum20(){
        ArrayList<Coin> coins = createCoins(2, 5, 5, 10, 1);
        assertTrue(Sum.reachable(coins, 20));
    }
    
    @Test
    public void testExample2_sum3(){
        ArrayList<Coin> coins = createCoins(2, 5, 5, 10, 1);
        assertFalse(Sum.reachable(coins, 3));
    }
    
    @Test
    public void testNullList(){
        assertFalse(Sum.reachable(null, 10), "Null list should return false");
    }
    
    @Test
    public void testEmptyList(){
        ArrayList<Coin> coins = new ArrayList<>();
        assertFalse(Sum.reachable(coins, 10), "Empty list should return false");
    }
    
    @Test
    public void testZeroSum(){
        ArrayList<Coin> coins = createCoins(1, 2, 3);
        assertFalse(Sum.reachable(coins, 0), "Zero sum should return false");
    }
    
    @Test
    public void testNegativeSum(){
        ArrayList<Coin> coins = createCoins(1, 2, 3);
        assertFalse(Sum.reachable(coins, -5), "Negative sum should return false");
    }
}