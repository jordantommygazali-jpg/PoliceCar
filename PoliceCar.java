public class PoliceCar implements IsEmergency, IsLandVehicle {

    private boolean lightsOn;

    public void soundSiren() {
        System.out.println("Siren sounding!");
    }

    public void enterIsLand() {
        System.out.println("Police car entering isLand");
    }

    public void leaveIsLand() {
        System.out.println("Police car leaving isLand");
    }

    public void turnOnLights() {
        lightsOn = true;
        System.out.println("Police lights turned on");
    }
}