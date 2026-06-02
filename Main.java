import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BuyerQueueList queueList = new BuyerQueueList();
        OrderHistoryList orderHistory = new OrderHistoryList();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("ROYAL DELISH QUEUE SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Add Queue");
            System.out.println("2. Print Queue");
            System.out.println("3. Remove Queue and Order");
            System.out.println("4. Order Report");
            System.out.println("5. Cancel");
            System.out.println("0. Exit");
            System.out.print("Choose menu : ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Buyer Name   : ");
                    String name = scanner.nextLine();
                    System.out.print("Phone Number : ");
                    String phone = scanner.nextLine();
                    
                    Buyer newBuyer = new Buyer(name, phone);
                    queueList.enqueue(newBuyer);
                    break;

                case 2:
                    queueList.printQueue();
                    break;

                case 3:
                    Buyer served = queueList.dequeue();
                    if (served == null) {
                        System.out.println("The queue is completely empty!");
                        break;
                    }
                    
                    System.out.println("\nServed Buyer:");
                    System.out.println("Queue Number : " + served.queueNumber);
                    System.out.println("Buyer Name   : " + served.name);
                    System.out.println("Phone Number : " + served.phoneNumber);
                    System.out.println("-------------------------------------");
                    
                    System.out.print("Order Code : ");
                    int code = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Order Name : ");
                    String orderName = scanner.nextLine();
                    System.out.print("Price      : ");
                    int price = scanner.nextInt();
                    
                    Order newOrder = new Order(code, orderName, price);
                    orderHistory.addOrder(newOrder);
                    System.out.println("Order has been successfully added.");
                    break;

                case 4:
                    orderHistory.printOrderReport();
                    break;
                case 5:
                    System.out.print("Enter Queue Number to Cancel: ");
                    int cancelNum = scanner.nextInt();
                    scanner.nextLine();
                    queueList.cancelQueue(cancelNum);
                    System.out.println("Cancel process completed - back to main menu.");
                    break;
                case 0:
                    System.out.println("Thank you for using Royal Delish System.");
                    break;

                default:
                    System.out.println("Invalid selection option. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}