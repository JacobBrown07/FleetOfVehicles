public class Car extends Vehicle {
    private double gasMileage;
    private int numPassengers;

    public Car() {
        super();
        this.gasMileage = 0.0;
        this.numPassengers = 0;
    }

    public Car(String xManufacturerName, int xCylinders, String xOwnerName,
               double xGasMileage, int xNumPassengers) {
        super(xManufacturerName, xCylinders, xOwnerName);
        this.setGasMileage(xGasMileage);
        this.setNumPassengers(xNumPassengers);
    }

    public double getGasMileage() {
        return gasMileage;
    }

    public int getNumPassengers() {
        return numPassengers;
    }

    public void setGasMileage(double xGasMileage) {
        if (xGasMileage >= 0)
            this.gasMileage = xGasMileage;
        else
            System.out.println("Invalid value entered for gas mileage");
    }

    public void setNumPassengers(int xNumPassengers) {
        if (xNumPassengers >= 0)
            this.numPassengers = xNumPassengers;
        else
            System.out.println("Invalid value entered for passenger number");
    }

    
    public boolean equals(Vehicle v) {
        if (!(v instanceof Car))
            return false;

        Car c = (Car) v;

        return super.equals(v)
                && this.gasMileage == c.gasMileage
                && this.numPassengers == c.numPassengers;
    }

    
    public String toString() {
        return super.toString()
                + "\nGas Mileage: " + gasMileage + " gallons"
                + "\nNumber of Passengers: " + numPassengers;
    }
}
