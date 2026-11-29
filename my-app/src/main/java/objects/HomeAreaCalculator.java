package objects;

public class HomeAreaCalculator {
    public static void main(String[] args) {
        Rectangle room1 = new Rectangle();
        room1.setLength(50);
        room1.setWidth(20);
        double areaOfRoom1 = room1.calculateArea();

        System.out.println("Area of Room 1: " + areaOfRoom1);

        Rectangle room2 = new Rectangle(30, 15);
        double areaOfRoom2 = room2.calculateArea();

        System.out.println("Area of Room 2: " + areaOfRoom2);

        double totalArea = areaOfRoom1 + areaOfRoom2;
        System.out.println("Total Area of the Home: " + totalArea);
    }
}
