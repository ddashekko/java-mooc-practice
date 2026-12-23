
public class Main {

    public static void main(String[] args) {

        Gift doll = new Gift("Princess", 3);
        
        System.out.println(doll.getName());
        System.out.println(doll.getWeight());
        System.out.println("Gift: " + doll);
        
        Gift book = new Gift("Harry Potter and the Philosopher's Stone", 2);

        Package gifts = new Package();
        gifts.addGift(book);
        System.out.println(gifts.totalWeight());
    }
}
