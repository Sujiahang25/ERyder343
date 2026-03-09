public class ERyder {
    String bikeID;
    int batteryLevel;
    boolean isAvailable;
    double kmDriven;

    public ERyder() {
        bikeID = "000";
        batteryLevel = 0
        isAvailable = false;
        kmDriven = 0.0;
    }

    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double kmDriven) {
        this.bikeID = bikeID;
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            System.out.println("Battery error, set to 0");
            this.batteryLevel = 0;
        }
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
    }

    public void ride() {
        if (isAvailable == true && batteryLevel > 0) {
            System.out.println("Bike " + bikeID + " is available");
        } else {
            System.out.println("Bike " + bikeID + " is not available")
        }
    }

    public void printBikeDetails() {
        System.out.println("Bike ID: " + BikeID);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Is Available: " + isAvailable);
        System.out.println("KM Driven: " + kmDriven);
    }
}