import java.util.List;
import java.util.ArrayList;


public class SkiRace
{
    private List<SkiRacer> results;
    
    public SkiRace(){
        this.results = new ArrayList<>();
    }
    
    public List<SkiRacer> getResult(){
        return results;
    }
    
    public void setResults(List<SkiRacer> results){
        this.results = results;
    }
}