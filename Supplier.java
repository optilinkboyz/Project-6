import java.util.List;
import java.util.ArrayList;


public class Supplier
{
    private String name;
    private List<Product> availableProducts;
    
    public Supplier(String name){
        this.name = name;
        this.availableProducts = new ArrayList<>();
    }
    
    public List<Product> getAvailableProducts(){
        return availableProducts;
    }
    
    public void addProduct(Product product){
        if(product != null && !availableProducts.contains(product)){
            availableProducts.add(product);
        }

        
    }
    
    public String getProductName(){
        return name;
    }
}