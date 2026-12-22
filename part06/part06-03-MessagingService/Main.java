
public class Main {

    public static void main(String[] args) {

        MessagingService service = new MessagingService();
        
        Message m1 = new Message("Dasha", "Hello");
        Message m2 = new Message("Antonio", "Byebye");
        
        service.add(m1);
        service.add(m2);
        System.out.println(service.getMessages());
    }
}
