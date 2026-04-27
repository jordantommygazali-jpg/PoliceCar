import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<IsLandVehicle> myList = new ArrayList<>();

        PoliceCar policeCar = new PoliceCar();

        myList.add(policeCar);

        policeCar.soundSiren();
        policeCar.enterIsLand();
        policeCar.leaveIsLand();
        policeCar.turnOnLights();
    }
}