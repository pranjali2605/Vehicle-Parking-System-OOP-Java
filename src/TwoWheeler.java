import java.time.Duration;
import java.time.LocalDateTime;

public class TwoWheeler extends Vehicle {

    int parkingFeePerHour = 20;

    public TwoWheeler(String vehicleNumber,String ownerName){
        super(vehicleNumber, ownerName);
    }

    public void showParkingFee(LocalDateTime exitTime){

        long hours = Duration.between(entryTime, exitTime).toHours();
        if(hours == 0) hours = 1;

        long totalCost = hours * parkingFeePerHour;

        System.out.println("Vehicle Type : Two Wheeler");
        System.out.println("Parking Hours : " + hours);
        System.out.println("Total Parking Fee : " + totalCost);
    }
}