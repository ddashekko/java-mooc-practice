import java.util.ArrayList;

public class Hold {
    private int maxWeight;
    private ArrayList<Suitcase> hold;
    
    public Hold(int weight) {
        this.maxWeight = weight;
        this.hold = new ArrayList<>();
    }
    
    public void addSuitcase(Suitcase suitcase) {
        if (totalWeight() + suitcase.totalWeight() <= this.maxWeight) {
            hold.add(suitcase);
        }
    }
    
    public int totalWeight() {
        int total = 0;
        for (Suitcase suitcase : hold) {
            total += suitcase.totalWeight();
        }
        return total;
    }
    
    public void printItems() {
        for (Suitcase suitcase : hold) {
            suitcase.printItems();
        }
    }
    
    @Override
    public String toString() {
        return hold.size() + " suitcases (" + totalWeight() + " kg)";
    }
}
