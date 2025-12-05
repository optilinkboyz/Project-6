import java.util.Map;
import java.util.List;
import java.util.HashMap;


public class Results
{
    public static Map<SkiRacer, Integer> getBestResult(List<SkiRace> theRaces){
        if(theRaces == null || theRaces.isEmpty()){
            return new HashMap<>();
        }
        
        Map<SkiRacer, Integer> bestResult = new HashMap<>();
        
        for(SkiRace race : theRaces){
            if(race == null){
                continue;
            }
            
            List<SkiRacer> results = race.getResult();
            
            if(results == null || results.isEmpty()){
                continue;
            }
            
            for(int i = 0; i < results.size(); i++){
                SkiRacer racer = results.get(i);
                
                if(racer == null){
                    continue;
                }
                int position = i + 1;
                
                bestResult.put(racer, Math.min(position, bestResult.getOrDefault(racer, Integer.MAX_VALUE)));
            }
        }
        return bestResult;
    }
}