import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;


public class OrderSystem
{
    private List<Supplier> suppliers;
    //Constructor
    public OrderSystem(List<Supplier> sups){
        if(sups == null){
            this.suppliers = new ArrayList<>();
        }else{
            this.suppliers = sups;
        }
    }
    
    //return map of arbitary supplier
    public HashMap<Product, Supplier> getOrderProposition(List<Product> orders){
        if(orders == null){
            return null;
        }
        
        if(orders.isEmpty()){
            return new HashMap<>();
        }
        
        //hashMap to store the product
        HashMap<Product, Supplier> result = new HashMap<>();
        
        for(Product product : orders){
            Supplier foundSupplier = findSupplierForProduct(product);
            
            if(foundSupplier == null){
                return null;
            }
            
            result.put(product, foundSupplier);
        }
        return result;
    }
    
    //Helper method
    private Supplier findSupplierForProduct(Product product){
        for(Supplier supplier : suppliers){
            List<Product> availableProducts = supplier.getAvailableProducts();
            
            if(availableProducts != null && availableProducts.contains(product)){
                return supplier;
            }
        }
        return null;
    }
    
    
}