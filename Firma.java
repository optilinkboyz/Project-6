import java.util.HashMap;


public class Firma
{
    private HashMap<Lieferant, Double> lieferanten = new HashMap<>();
    
    //given method
    public HashMap<Lieferant, Double> getLieferanten(){
        return lieferanten;
    }
    
    public void setLieferanten(HashMap<Lieferant, Double> lieferanten){
        this.lieferanten = lieferanten;
    }
}