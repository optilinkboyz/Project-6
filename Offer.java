import java.util.Objects;

public class Offer
{
    private double price;
    private int deliveryTime;
    
    public Offer(double price){
        this.price = price;
        this.deliveryTime = deliveryTime;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getDeliveryTime(){
        return deliveryTime;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        
        Offer other = (Offer)obj;
        
        return Double.compare(other.price, price) == 0 && deliveryTime == other.deliveryTime;
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(price, deliveryTime);
    }
}