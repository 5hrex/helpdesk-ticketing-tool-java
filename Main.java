import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            ArrayList<Ticket> tickets = new ArrayList<>();
            TIcketService service = new TIcketService();
            int ticketcounter = 1;
            int choice;

            do{
                System.out.println("\n===== HELPDESK TICKETING TOOL =====");
                System.out.println("1. Create Ticket");
                System.out.println("2. View Ticket");
                System.out.println("3. Search Ticket");
                System.out.println("4. Update Ticket");
                System.out.println("5. Delete Ticket");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); 
            

                switch(choice){
                    case 1: 
                        service.createTicket(sc,tickets,ticketcounter++);
                        break;
                    case 2:
                        service.viewTickets(tickets);
                        break;  
                    case 3:
                        System.out.println("Enter the ticket ID to search: ");
                        int searchId = sc.nextInt();
                        service.searchTicket(tickets,searchId);
                        break;
                    case 4:
                        System.out.println("Enter the ticket ID: ");
                        int updateId = sc.nextInt();
                        System.out.println("Enter the new status: ");
                        String newStatus = sc.next();
                        service.updateTicket(tickets,updateId,newStatus);
                        break;
                    case 5:
                        System.out.println("Enter the ticket ID to delete: ");
                        int deleteId = sc.nextInt();
                        service.deleteTicket(tickets,deleteId);
                        break;
                    case 6:
                        System.out.println("Exiting the application. Goodbye!");
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }               
}while(choice != 6);
    sc.close();

    }
}