import java.util.ArrayList;
import java.util.Iterator;

public class ParkingLot {

    int capacity;
    ArrayList<Vehicle> parkedVehicles;

    public ParkingLot(int capacity){
        this.capacity = capacity;
        parkedVehicles = new ArrayList<>();
    }

    public void parkVehicle(Vehicle v){

        if(parkedVehicles.size() >= capacity){
            System.out.println("Parking Full!");
            return;
        }

        parkedVehicles.add(v);
        System.out.println("Vehicle Parked Successfully");
    }

    public Vehicle removeVehicle(String vehicleNumber){

        Iterator<Vehicle> it = parkedVehicles.iterator();

        while(it.hasNext()){
            Vehicle v = it.next();

            if(v.vehicleNumber.equals(vehicleNumber)){
                it.remove();
                return v;
            }
        }

        return null;
    }

    public void showParkedVehicles(){

        if(parkedVehicles.isEmpty()){
            System.out.println("No vehicles parked");
            return;
        }

        for(Vehicle v : parkedVehicles){
            v.displayDetails();
            System.out.println("----------------");
        }
    }
}