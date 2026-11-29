package objects;

import java.util.Scanner;

public class HomeAreaCalculatorRedo {
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HomeAreaCalculatorRedo calculator = new HomeAreaCalculatorRedo();

        Rectangle room1 = calculator.getRoom();
        double areaOfRoom1 = room1.calculateArea();

        System.out.println("Area of Room 1: " + areaOfRoom1);

        Rectangle room2 = calculator.getRoom();
        double areaOfRoom2 = room2.calculateArea();

        System.out.println("Area of Room 2: " + areaOfRoom2);

        double totalArea = calculator.calculateTotalAreaOfRooms(room1, room2);
        System.out.println("Total Area of the Home: " + totalArea);
    }

    public Rectangle getRoom() {
        System.out.println("Enter the length of the room: ");
        double length = scanner.nextDouble();
        System.out.println("Enter the width of the room: ");
        double width = scanner.nextDouble();

        return new Rectangle(length, width);
    }

    public double calculateTotalAreaOfRooms(Rectangle room1, Rectangle room2) {
        return room1.calculateArea() + room2.calculateArea();
    }
}