import java.time.LocalDateTime;

public class Vehicle {

    String vehicleNumber;
    String ownerName;
    LocalDateTime entryTime;

    public Vehicle(String vehicleNumber, String ownerName){
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.entryTime = LocalDateTime.now(); // entry time when vehicle enters
    }

    public void displayDetails(){
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Owner Name : " + ownerName);
        System.out.println("Entry Time : " + entryTime);
    }
}