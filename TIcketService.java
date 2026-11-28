import java.util.ArrayList;
import java.util.Scanner;

public class TIcketService {

    public void createTicket(
            Scanner sc,
            ArrayList<Ticket> tickets,
            int ticketId) {

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Priority (Low/Medium/High): ");
        String priority = sc.nextLine();

        Ticket ticket = new Ticket(
                ticketId,
                title,
                description,
                priority,
                "Open"
        );

        tickets.add(ticket);

        System.out.println("Ticket Created Successfully!");
    }

    public void viewTickets(
            ArrayList<Ticket> tickets) {

        if (tickets.isEmpty()) {
            System.out.println("No Tickets Found.");
            return;
        }

        for (Ticket ticket : tickets) {

            System.out.println("\n---------------------------");
            System.out.println("Ticket ID   : " + ticket.getTicketId());
            System.out.println("Title       : " + ticket.getTitle());
            System.out.println("Description : " + ticket.getDescription());
            System.out.println("Priority    : " + ticket.getPriority());
            System.out.println("Status      : " + ticket.getStatus());
        }
    }

    public void searchTicket(
            ArrayList<Ticket> tickets,
            int ticketId) {

        for (Ticket ticket : tickets) {

            if (ticket.getTicketId() == ticketId) {

                System.out.println("\nTicket Found");
                System.out.println("Ticket ID : " + ticket.getTicketId());
                System.out.println("Title     : " + ticket.getTitle());
                System.out.println("Status    : " + ticket.getStatus());

                return;
            }
        }

        System.out.println("Ticket Not Found.");
    }

    public void updateTicket(
            ArrayList<Ticket> tickets,
            int ticketId,
            String newStatus) {

        for (Ticket ticket : tickets) {

            if (ticket.getTicketId() == ticketId) {

                ticket.setStatus(newStatus);

                System.out.println("Status Updated Successfully!");

                return;
            }
        }

        System.out.println("Ticket Not Found.");
    }

    public void deleteTicket(
            ArrayList<Ticket> tickets,
            int ticketId) {

        for (int i = 0; i < tickets.size(); i++) {

            if (tickets.get(i).getTicketId() == ticketId) {

                tickets.remove(i);

                System.out.println("Ticket Deleted Successfully!");

                return;
            }
        }

        System.out.println("Ticket Not Found.");
    }
}