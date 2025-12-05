import java.util.HashSet;

public class OfferEvaluation
{
    private HashSet<Offer> availableOffer;
    
    public static HashSet<Offer> getCandidates(HashSet<Offer> offers){
        if(offers == null || offers.isEmpty()){
            return new HashSet<>();
        }
        
        //result for non dominate offer
        HashSet<Offer> candidates = new HashSet<>();
        
        for(Offer currentOffer : offers){
            if(currentOffer == null){
                continue;
            }
            
            //check
            boolean isDominated = false;
            
            for(Offer otherOffer : offers){
                if(otherOffer == null){
                    continue;
                }
                
                if(currentOffer.equals(otherOffer)){
                    continue;
                }
                //check for other offer
                if(dominates(otherOffer, currentOffer)){
                    isDominated = true;
                    break;
                }
            }
            
            if(!isDominated){
                candidates.add(currentOffer);
            }
        }
        return candidates;
    }
    
    //Helper method
    private static boolean dominates(Offer a, Offer b){
        double priceA = a.getPrice();
        double priceB = b.getPrice();
        int deliveryA = a.getDeliveryTime();
        int deliveryB = b.getDeliveryTime();
        
        boolean betterPriceCase = (priceA < priceB) && (deliveryA <= deliveryB);
        
        boolean betterDeliveryCase = (priceA <= priceB) && (deliveryA < deliveryB);
        
        return betterPriceCase || betterDeliveryCase;
        
    }
}