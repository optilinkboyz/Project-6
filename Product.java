import java.util.Objects;

public class Product
{
    private String name;
    private double price;
    
    public Product(double price, String name){
        this.price = price;
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;
        
        Product other = (Product) obj;
        
        return Objects.equals(this.name, other.name);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
}