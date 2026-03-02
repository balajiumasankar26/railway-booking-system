import java.util.*;
public class Main {
    public static void bookTicket(Passenger p){
        if(TicketBooker.waitingListCount == 0){
            System.out.println("No Tickets available to book");
            return ;
        }
        else if(p.gender.equalsIgnoreCase("Female") || p.age>=60 && TicketBooker.lowerBerthCount>0){
            TicketBooker booker = new TicketBooker();
            System.out.println("Preferred lower berth ");
            booker.bookTicket(p,(TicketBooker.lowerBerthList.get(0)),"L");
            TicketBooker.lowerBerthList.remove(0);
            TicketBooker.lowerBerthCount--;
        }
        else{
            TicketBooker booker = new TicketBooker();
            if((p.berthPreferance.equalsIgnoreCase("L") && TicketBooker.lowerBerthCount>0)||
                    (p.berthPreferance.equalsIgnoreCase("M")&&TicketBooker.middleBerthCount>0)||
                    (p.berthPreferance.equalsIgnoreCase("U")&&TicketBooker.upperBerthCount>0)){
                if(p.berthPreferance.equalsIgnoreCase("L")) {
                    System.out.println("Lower Berth Preferred");
                    booker.bookTicket(p,(TicketBooker.lowerBerthList.get(0)),"L");
                    TicketBooker.lowerBerthList.remove(0);
                    TicketBooker.lowerBerthCount--;
                }
                else if(p.berthPreferance.equalsIgnoreCase("M")){
                    System.out.println("Middle Berth Preferred");
                    booker.bookTicket(p,(TicketBooker.middleBerthList.get(0)),"L");
                    TicketBooker.middleBerthList.remove(0);
                    TicketBooker.middleBerthCount--;
                }
                else if(p.berthPreferance.equalsIgnoreCase("U")){
                    System.out.println("Upper Berth Preferred");
                    booker.bookTicket(p,(TicketBooker.upperBerthList.get(0)),"U");
                    TicketBooker.upperBerthList.remove(0);
                    TicketBooker.upperBerthCount--;
                }
            }
            else if(TicketBooker.lowerBerthCount > 0){
                System.out.println("Preferred Ticket Not available only lower berth available");
                booker.bookTicket(p,(TicketBooker.lowerBerthList.get(0)),"L");
                TicketBooker.lowerBerthList.remove(0);
                TicketBooker.lowerBerthCount--;
            }
            else if(TicketBooker.middleBerthCount > 0){
                System.out.println("Preferred Ticket Not available only middle berth available");
                booker.bookTicket(p,(TicketBooker.lowerBerthList.get(0)),"L");
                TicketBooker.lowerBerthList.remove(0);
                TicketBooker.lowerBerthCount--;
            }
            else if(TicketBooker.upperBerthCount > 0){
                booker.bookTicket(p,(TicketBooker.upperBerthList.get(0)),"U");
                TicketBooker.upperBerthList.remove(0);
                TicketBooker.upperBerthCount--;
            }
            else if(TicketBooker.racTicketCount > 0){
                System.out.println("Only RAC ticket available");
                booker.addToRAC(p,(TicketBooker.racList.get(0)),"RAC");
                TicketBooker.racList.remove(0);
                TicketBooker.racTicketCount--;
            }
            else if(TicketBooker.waitingListCount > 0){
                System.out.println("Waiting list ticket only available");
                booker.addToWaitingList(p,(TicketBooker.waitingList.get(0)),"WL");
                TicketBooker.waitingList.remove(0);
                TicketBooker.waitingListCount--;
            }
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean loop = true;
        while(loop){
            System.out.println("Enter your choice");
            System.out.println("1.Book Ticket");
            System.out.println("2.Cancel Ticket");
            System.out.println("3.View Confirmed Ticket");
            System.out.println("4.View Available Ticket");
            System.out.println("5.View RAC Ticket");
            System.out.println("6.View Waiting Ticket");
            System.out.println("7.Exit");
            int choice = scan.nextInt();
            switch(choice){
                case 1 : {
                    System.out.println("Enter your name");
                    String name = scan.next();
                    System.out.println("Enter your age");
                    int age = scan.nextInt();
                    System.out.println("Enter your gender");
                    String gender = scan.next();
                    System.out.println("Enter your berth preferance");
                    String berthPreferance = scan.next();
                    Passenger p = new Passenger(name,age,gender,berthPreferance);
                    bookTicket(p);
                }
                break ;
                case 2 :{
                    System.out.println("Enter passenger ID");
                    int passengerId = scan.nextInt();
                    TicketBooker booker = new TicketBooker();
                    booker.cancelTicket(passengerId);
                }
                break;
                case 3 : {
                    TicketBooker booker = new TicketBooker();
                    booker.printConfirmedTicket();
                }
                break;
                case 4 :{
                    System.out.println("Available Lower Berth Count : "+TicketBooker.lowerBerthCount);
                    System.out.println("Available Middle Berth Count : "+ TicketBooker.middleBerthCount);
                    System.out.println("Available Upper Berth Count : "+ TicketBooker.upperBerthCount);
                }
                break;
                case 5 : {
                    System.out.println("Available RAC ticket Count : "+TicketBooker.racTicketCount);
                }
                break;
                case 6 : {
                    System.out.println("Available Waiting list Count : "+TicketBooker.waitingListCount);
                }
                break;
                case 7 :{
                    loop = false;
                }
                break;
            }
        }
    }
}