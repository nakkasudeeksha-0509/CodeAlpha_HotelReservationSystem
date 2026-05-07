import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    boolean isBooked;

    Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room[] rooms = new Room[3];

        rooms[0] = new Room(101, "Standard");
        rooms[1] = new Room(102, "Deluxe");
        rooms[2] = new Room(103, "Suite");

        int choice;

        do {

            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    for(Room room : rooms) {
                        System.out.println(
                            "Room " + room.roomNumber +
                            " | Type: " + room.roomType +
                            " | Booked: " + room.isBooked
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int roomNo = sc.nextInt();

                    for(Room room : rooms) {
                        if(room.roomNumber == roomNo) {

                            if(!room.isBooked) {
                                room.isBooked = true;
                                System.out.println("Room booked successfully!");
                            } else {
                                System.out.println("Room already booked!");
                            }

                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelNo = sc.nextInt();

                    for(Room room : rooms) {
                        if(room.roomNumber == cancelNo) {

                            if(room.isBooked) {
                                room.isBooked = false;
                                System.out.println("Booking cancelled!");
                            } else {
                                System.out.println("Room is not booked.");
                            }

                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");

            }

        } while(choice != 4);

        sc.close();
    }
}