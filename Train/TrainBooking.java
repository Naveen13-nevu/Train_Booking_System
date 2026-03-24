
import java.util.Scanner;

public class TrainBooking{

    static int [] seats = new int[10];

     static void viewStatus(){
        System.out.println("seat status is: ");

        for(int i=0;i<seats.length;i++){
            if(seats[i] == 0){
                System.out.println(" seat " + (i+1)+ " is available");
            }
            else{
                System.out.println(" seat " + (i+1)+ " is not available");
            }
        }
    }

     static void bookSeat(int seatNumber){

        if(seatNumber<1 || seatNumber>10){
            System.out.println("Invalid seat Number");
            return;
        }

        if(seats[seatNumber - 1] == 0){
            seats[seatNumber-1] = 1;
            System.out.println("Seat booked successfully");
        }
        else{
            System.out.println("seat already booked ");
        }

    }

     static void cancelSeat(int seatNumber){
        if(seats[seatNumber -1] == 1){

            seats[seatNumber -1]=0;
            System.out.println("booking cancelled successfully");
        }
        else{
            System.out.println("seat is already available");
        }
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while(true){
            System.out.println("1. view seats");
            System.out.println("2. book seats");
            System.out.println("3. cancel seats");
            System.out.println("4. exist");

            int choice  = sc.nextInt();

            switch(choice){
                case 1: 
                viewStatus();
                break;

                case 2: 
                System.out.println("Enter the seat number: ");
                int seat = sc.nextInt();
                bookSeat(seat);
                break;

                case 3: 
                System.out.println("Enter the seat you want to cancel: ");
                int cancel = sc.nextInt();
                cancelSeat(cancel);
                break;

                case 4:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        }

    }
}