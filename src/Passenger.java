public class Passenger {
    private static int id = 1;
    public int passengerID;
    public String name ;
    public int age ;
    public String gender;
    public String berthPreferance;
    public String allotedBerth ;
    public int number ;

    public Passenger(String name, int age, String gender,String berthPreferance) {
        this.passengerID = id++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.berthPreferance = berthPreferance;
        this.allotedBerth = "";
        this.number = -1;
    }
}
