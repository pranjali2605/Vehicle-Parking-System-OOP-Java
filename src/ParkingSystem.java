import java.time.LocalDateTime;
import java.util.Scanner;

public class ParkingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(5);

        while(true){

            System.out.println("\n==== Vehicle Parking System ====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Show Parked Vehicles");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.println("1. Two Wheeler");
                    System.out.println("2. Four Wheeler");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();

                    if(type == 1){
                        lot.parkVehicle(new TwoWheeler(number,owner));
                    }
                    else if(type == 2){
                        lot.parkVehicle(new FourWheeler(number,owner));
                    }

                    break;

                case 2:

                    System.out.print("Enter Vehicle Number to Exit: ");
                    String vno = sc.nextLine();

                    Vehicle v = lot.removeVehicle(vno);

                    if(v == null){
                        System.out.println("Vehicle Not Found");
                    }
                    else{

                        LocalDateTime exitTime = LocalDateTime.now();

                        if(v instanceof TwoWheeler){
                            ((TwoWheeler)v).showParkingFee(exitTime);
                        }
                        else if(v instanceof FourWheeler){
                            ((FourWheeler)v).showParkingFee(exitTime);
                        }

                        System.out.println("Vehicle Removed Successfully");
                    }

                    break;

                case 3:

                    lot.showParkedVehicles();
                    break;

                case 4:

                    System.out.println("Thank you!");
                    return;
            }
        }
    }
}