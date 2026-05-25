public class OrderHistoryList {
    private Order head = null;
    private Order tail = null;

    public boolean isEmpty() {
        return head == null;
    }

    public void addOrder(Order newOrder) {
        if (isEmpty()) {
            head = tail = newOrder;
        } else {
            tail.next = newOrder;
            newOrder.prev = tail;
            tail = newOrder;
        }
    }

    public void sortByOrderName() {
        if (isEmpty() || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            Order current = head;
            while (current.next != null) {
                if (current.orderName.compareToIgnoreCase(current.next.orderName) > 0) {
                    int tempCode = current.orderCode;
                    String tempName = current.orderName;
                    int tempPrice = current.price;

                    current.orderCode = current.next.orderCode;
                    current.orderName = current.next.orderName;
                    current.price = current.next.price;

                    current.next.orderCode = tempCode;
                    current.next.orderName = tempName;
                    current.next.price = tempPrice;

                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void printOrderReport() {
        if (isEmpty()) {
            System.out.println("No orders processed yet.");
            return;
        }
        
        sortByOrderName();

        System.out.println("=============================================");
        System.out.println("ORDER REPORT (SORTED BY ORDER NAME)");
        System.out.println("=============================================");
        System.out.printf("%-15s %-20s %-10s\n", "Order Code", "Order Name", "Price");
        
        Order current = head;
        int totalRevenue = 0;
        
        while (current != null) {
            System.out.printf("%-15d %-20s %-10d\n", current.orderCode, current.orderName, current.price);
            totalRevenue += current.price;
            current = current.next;
        }
        System.out.println("---------------------------------------------");
        System.out.println("Total Revenue : Rp " + totalRevenue);
    }
}