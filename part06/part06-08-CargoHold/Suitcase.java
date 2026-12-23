import java.util.ArrayList;

public class Suitcase {
    private ArrayList<Item> suitcase;
    private int maxWeight;
    
    public Suitcase(int weight) {
        this.suitcase = new ArrayList<>();
        this.maxWeight = weight;
    }
    
    public void addItem(Item item) {
        if (item.getWeight() + totalWeight() <= this.maxWeight) {
            this.suitcase.add(item);
        }
    }
    
    public int totalWeight() {
        int totalWeight = 0;
        for (Item item : this.suitcase) {
            totalWeight += item.getWeight();
        }
        return totalWeight;
    }
    
    public void printItems() {
        for (Item item : this.suitcase) {
            System.out.println(item);
        }
    }
    
    public Item heaviestItem() {
        if (this.suitcase.isEmpty()) {
            return null;
        }
        
        Item heaviest = this.suitcase.get(0);
        for(Item item : this.suitcase) {
            if (heaviest.getWeight() < item.getWeight()) {
                heaviest = item;
            }
        }
        return heaviest;
    }
    
    @Override
    public String toString (){
        if (this.suitcase.size() == 1) {
            return "1 item (" + totalWeight() + " kg)";
        } else if (this.suitcase.isEmpty()) {
            return "no items (0 kg)";
        } else {
            return this.suitcase.size() + " items (" + totalWeight() + " kg)";
        }
    }
}
