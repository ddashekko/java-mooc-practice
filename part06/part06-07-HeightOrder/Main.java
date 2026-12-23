
public class Main {

    public static void main(String[] args) {
        Room room = new Room();

        System.out.println("Empty? " + room.isEmpty());
        room.add(new Person("Dasha", 158));
        room.add(new Person("Nastya", 161));
        room.add(new Person("Milana", 170));
        System.out.println("Empty? " + room.isEmpty());
        System.out.println("");
        for (Person person : room.getPersons()) {
            System.out.println(person);
        }
        
        System.out.println("Shortest: " + room.shortest());
    }
}
