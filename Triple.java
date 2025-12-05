import java.util.HashMap;


public class Triple
{
    public static boolean containsTriple(int[] liste){
        if(liste == null || liste.length < 3){
            return false;
        }
        //create hashMap
        HashMap<Integer, Integer> counts = new HashMap<>();
        
        for(int numb : liste){
            if(counts.containsKey(numb)){
                counts.put(numb, counts.get(numb) + 1);
            }else{
                counts.put(numb, 1);
            }
        }
        
        //check
        for(int count : counts.values()){
            if(count == 3){
                return true;
            }
        }
        return false;
    }
}