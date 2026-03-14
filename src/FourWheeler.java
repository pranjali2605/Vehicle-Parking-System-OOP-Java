import java.time.Duration;
import java.time.LocalDateTime;

public class FourWheeler extends Vehicle {

    int parkingFeePerHour = 50;

    public FourWheeler(String vehicleNumber, String ownerName){
        super(vehicleNumber, ownerName);
    }

    public void showParkingFee(LocalDateTime exitTime){

        long hours = Duration.between(entryTime, exitTime).toHours();
        if(hours == 0) hours = 1;

        long totalCost = hours * parkingFeePerHour;

        System.out.println("Vehicle Type : Four Wheeler");
        System.out.println("Parking Hours : " + hours);
        System.out.println("Total Parking Fee : " + totalCost);
    }
}