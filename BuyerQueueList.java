public class BuyerQueueList {
    private Buyer head = null;
    private Buyer tail = null;
    private int size = 0;
    private int autoQueueCounter = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void enqueue(Buyer newBuyer) {
        newBuyer.queueNumber = autoQueueCounter++;
        if (isEmpty()) {
            head = tail = newBuyer;
        } else {
            tail.next = newBuyer;
            newBuyer.prev = tail;
            tail = newBuyer;
        }
        size++;
        System.out.println("Queue has been successfully added with number: " + newBuyer.queueNumber);
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("===== QUEUE LIST =====");
        Buyer current = head;
        while (current != null) {
            System.out.println("Queue Number : " + current.queueNumber);
            System.out.println("Buyer Name   : " + current.name);
            System.out.println("Phone Number : " + current.phoneNumber);
            System.out.println("-------------------------------------");
            current = current.next;
        }
        System.out.println("Total Queue: " + size);
    }

    public Buyer dequeue() {
        if (isEmpty()) {
            return null;
        }
        Buyer servedBuyer = head;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        size--;
        return servedBuyer;
    }
}