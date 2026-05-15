import java.util.ArrayList;

/**
 * This program manages a music festival using Java classes and objects.
 *
 * @author Alex Le
 */
public class Festival {

    private static final int TOTAL_ATTENDEES = 600000;
    private static final int VIP_ATTENDEES = 120000;
    private static final int TICKET_PRICE = 500;
    private static final int BUSY_ATTENDANCE_LIMIT = 1000000;

    public static void main(String[] args) {
        ArrayList<Attendee> attendees = createAttendees();
        ArrayList<Stage> stages = createStages();
        ArrayList<Artist> artists = createArtists();

        System.out.println("===== MUSIC FESTIVAL REPORT =====");
        System.out.println("Total attendees: " + attendees.size());
        System.out.println("VIP attendees: " + countVipAttendees(attendees));

        Stage biggestStage = findBiggestStage(stages);
        System.out.println("Biggest stage: " + biggestStage);

        System.out.println("Total ticket revenue: $" 
                + calculateTotalTicketRevenue(attendees));

        printArtistSchedule(artists);
        printFestivalStatus(attendees.size());
    }

    private static ArrayList<Attendee> createAttendees() {
        ArrayList<Attendee> attendees = new ArrayList<>();

        for (int i = 1; i <= TOTAL_ATTENDEES; i++) {
            boolean isVip = i <= VIP_ATTENDEES;
            attendees.add(new Attendee("Attendee" + i, isVip, TICKET_PRICE));
        }

        return attendees;
    }

    private static ArrayList<Stage> createStages() {
        ArrayList<Stage> stages = new ArrayList<>();

        stages.add(new Stage("Main Stage", 1000000));
        stages.add(new Stage("Cosmic Meadow", 1000000));
        stages.add(new Stage("EDM Stage", 1000000));

        return stages;
    }

    private static ArrayList<Artist> createArtists() {
        ArrayList<Artist> artists = new ArrayList<>();

        artists.add(new Artist("DJ Martin Garrix", "Main Stage", "8:00 PM"));
        artists.add(new Artist("David Guetta", "Cosmic Meadow", "9:30 PM"));
        artists.add(new Artist("DJ Afrojack", "EDM Stage", "11:00 PM"));

        return artists;
    }

    private static int countVipAttendees(ArrayList<Attendee> attendees) {
        int count = 0;

        for (Attendee attendee : attendees) {
            if (attendee.isVip()) {
                count++;
            }
        }

        return count;
    }

    private static Stage findBiggestStage(ArrayList<Stage> stages) {
        Stage biggestStage = stages.get(0);

        for (Stage stage : stages) {
            if (stage.getCapacity() > biggestStage.getCapacity()) {
                biggestStage = stage;
            }
        }

        return biggestStage;
    }

    private static long calculateTotalTicketRevenue(ArrayList<Attendee> attendees) {
        long total = 0;

        for (Attendee attendee : attendees) {
            total += attendee.getTicketPrice();
        }

        return total;
    }

    private static void printArtistSchedule(ArrayList<Artist> artists) {
        System.out.println("\n===== ARTIST SCHEDULE =====");

        for (Artist artist : artists) {
            System.out.println(artist);
        }
    }

    private static void printFestivalStatus(int attendance) {
        System.out.println("\n===== FESTIVAL STATUS =====");

        if (attendance >= BUSY_ATTENDANCE_LIMIT) {
            System.out.println("The festival is very crowded.");
        } else {
            System.out.println("The festival still has space for more people.");
        }
    }
}

class Attendee {
    private String name;
    private boolean vip;
    private int ticketPrice;

    public Attendee(String name, boolean vip, int ticketPrice) {
        this.name = name;
        this.vip = vip;
        this.ticketPrice = ticketPrice;
    }

    public boolean isVip() {
        return vip;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public String toString() {
        return name + " | VIP: " + vip + " | Ticket: $" + ticketPrice;
    }
}

class Stage {
    private String name;
    private int capacity;

    public Stage(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public String toString() {
        return name + " | Capacity: " + capacity;
    }
}

class Artist {
    private String name;
    private String stage;
    private String time;

    public Artist(String name, String stage, String time) {
        this.name = name;
        this.stage = stage;
        this.time = time;
    }

    public String toString() {
        return name + " performs at " + stage + " at " + time;
    }
}