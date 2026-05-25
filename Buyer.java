public class Buyer {
    String name;
    String phoneNumber;
    int queueNumber;
    
    Buyer next;
    Buyer prev;

    public Buyer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}