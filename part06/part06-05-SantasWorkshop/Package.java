import java.util.ArrayList;

public class Package {
    private ArrayList<Gift> giftPackage;
    
    public Package() {
        giftPackage = new ArrayList<>();
    }
    
    public void addGift (Gift gift) {
        this.giftPackage.add(gift);
    }
    
    public int totalWeight() {
        int totalWeight = 0;
        for (Gift gift : this.giftPackage) {
            totalWeight += gift.getWeight();
        }
        return totalWeight;
    }
    
}
