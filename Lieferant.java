
/**
 * The class Supplier
 */
public class Lieferant
{
    private String name;
    
    public Lieferant(String name){
        this.name = name;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Lieferant)) return false;
        Lieferant other = (Lieferant)obj;
        return this.name.equals(other.name);
    }
    
    @Override
    public int hashCode(){
        return name.hashCode();
    }
}