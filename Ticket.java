public class Ticket {

    private int ticketId;
    private String title;
    private String description;
    private String priority;
    private String status;

    public Ticket(
            int ticketId,
            String title,
            String description,
            String priority,
            String status) {

        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

