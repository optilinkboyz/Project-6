import java.util.ArrayList;


public class Sum
{
    private int sum;    
    public Sum(int sum){
        this.sum = sum;        
    }
    public static boolean reachable(ArrayList<Coin> coins, int sum){
        if(coins == null || coins.isEmpty()){
            return false;
        }
        
        if(sum <= 0){
            return false;
        }
        
        int n = coins.size();
        
        for(int start = 0; start < n; start++){
            int currentSum = 0;
            
            for(int end = start; end < n; end++){
                if(coins.get(end) == null){
                    continue;
                }
                
                currentSum += coins.get(end).getValue();
                
                if(currentSum == sum){
                    return true;
                }
            }
        }
        
        return false;
    }
}