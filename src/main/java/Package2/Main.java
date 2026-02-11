package Package2;

public class Main {

    public static void main(String[] args) {

        Bike rubberRubber = new Bike();
        Truck truck = new Truck();

        rubberRubber.color = "White";
        rubberRubber.brand = "Hajoue";

        rubberRubber.move();
        System.out.println();


        truck.color = "Blue";
        truck.brand = "Nissan";
        truck.move();
    }


    }
