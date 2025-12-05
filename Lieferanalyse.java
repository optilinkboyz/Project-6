import java.util.HashMap;

/**
 * This class returns the percentage of Lieferant 
 * of the total volume delivered to company
 */
public class Lieferanalyse
{
    public double getUmsatzanteil(Firma firma, Lieferant lieferant){
        HashMap<Lieferant, Double> lieferanten = firma.getLieferanten();
        
        //Handle null or empty case
        if(lieferant == null || lieferanten.isEmpty()){
            return 0.0;
        }
        
        if(!lieferanten.containsKey(lieferant)){
            return 0.0;
        }
        
        Double lieferantVolume = lieferanten.get(lieferant);
        
        //handle null
        if(lieferantVolume == null || lieferantVolume <= 0){
            return 0.0;
        }
        //Calculate total delivery
        double totalVolume = 0.0;
        for(Double volume : lieferanten.values()){
            if(volume != null && volume > 0){
                totalVolume += volume;
            }
        }
        if(totalVolume == 0.0){
            return 0.0;
        }
        return (lieferantVolume / totalVolume) * 100.0;
    }
}