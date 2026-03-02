import java.util.*;
public class TicketBooker {
    static int lowerBerthCount = 1;
    static int middleBerthCount = 1;
    static int upperBerthCount = 1;
    static int racTicketCount = 1;
    static int waitingListCount = 1;
    static Queue<Integer> racQueue = new LinkedList<>();
    static Queue<Integer> waitingQueue = new LinkedList<>();
    static List<Integer> bookedTicketList = new ArrayList<>();
    static List<Integer> lowerBerthList = new ArrayList<>(Arrays.asList(1));
    static List<Integer> middleBerthList = new ArrayList<>(Arrays.asList(1));
    static List<Integer> upperBerthList = new ArrayList<>(Arrays.asList(1));
    static List<Integer> racList = new ArrayList<>(Arrays.asList(1));
    static List<Integer> waitingList = new ArrayList<>(Arrays.asList(1));
    static Map<Integer , Passenger> passenger = new HashMap<>();
    public void bookTicket(Passenger p,int number,String alloted){
        p.number = number;
        p.allotedBerth = alloted;
        passenger.put(p.passengerID,p);
        bookedTicketList.add(p.passengerID);
        System.out.println("-------------Ticket Booked Successfully");
    }
    public void addToRAC(Passenger p,int number,String alloted){
        p.number = number;
        p.allotedBerth = alloted;
        passenger.put(p.passengerID,p);
        racQueue.add(p.passengerID);
        System.out.println("----------Added to RAC List");
    }
    public void addToWaitingList(Passenger p,int number,String alloted){
        p.number = number;
        p.allotedBerth = alloted;
        passenger.put(p.passengerID,p);
        waitingQueue.add(p.passengerID);
        System.out.println("---------Added to Waiting List");
    }
    public void cancelTicket(int passengerId) {
        if (!passenger.containsKey(passengerId)) {
            System.out.println("No passenger details found");
            return;
        }

        Passenger p = passenger.get(passengerId);
        passenger.remove(passengerId);
        bookedTicketList.remove(Integer.valueOf(passengerId));

        int number = p.number;
        String alloted = p.allotedBerth;

        if (alloted.equals("L")) {
            lowerBerthCount++;
            lowerBerthList.add(number);
        } else if (alloted.equals("M")) {
            middleBerthCount++;
            middleBerthList.add(number);
        } else if (alloted.equals("U")) {
            upperBerthCount++;
            upperBerthList.add(number);
        }

        // Handle RAC and WL promotions safely
        if (!racQueue.isEmpty()) {
            Integer racId = racQueue.poll();
            Passenger racPassenger = passenger.get(racId);
            if (racPassenger != null) {
                racPassenger.allotedBerth = alloted; // promote to confirmed
                racPassenger.number = number;
                bookedTicketList.add(racPassenger.passengerID);
                racTicketCount++;

                if (!waitingQueue.isEmpty()) {
                    Integer waitId = waitingQueue.poll();
                    Passenger waitingPassenger = passenger.get(waitId);
                    if (waitingPassenger != null) {
                        waitingPassenger.allotedBerth = "RAC";
                        racQueue.add(waitingPassenger.passengerID);
                        racTicketCount--;
                        waitingListCount++;
                    }
                }
            }
        }
    }
    public void printConfirmedTicket() {
        if (bookedTicketList.isEmpty()) {
            System.out.println("No confirmed tickets.");
            return;
        }

        // Print header once
        System.out.printf("%-12s %-15s %-5s %-10s %-15s%n",
                "PassengerID", "Name", "Age", "Gender", "Alloted Number");

        // Print passenger details
        for (int id : bookedTicketList) {
            Passenger p = passenger.get(id);
            System.out.printf("%-12s %-15s %-5s %-10s %-15s%n",
                    p.passengerID, p.name, p.age, p.gender, p.number + p.allotedBerth);
        }
    }

}
