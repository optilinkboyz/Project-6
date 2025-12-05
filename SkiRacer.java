import java.util.Objects;

public class SkiRacer
{
    private String name;
    
    public SkiRacer(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        
        SkiRacer other = (SkiRacer)obj;
        
        return Objects.equals(name, other.name);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
}