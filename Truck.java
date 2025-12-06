public class Truck extends Vehicle {
    private double loadCapacity;
    private double towingCapacity;

    public Truck() {
        super();
        this.loadCapacity = 0.0;
        this.towingCapacity = 0.0;
    }

    public Truck(String xManufacturerName, int xCylinders, String xOwnerName,
                 double xLoadCapacity, double xTowingCapacity) {
        super(xManufacturerName, xCylinders, xOwnerName);
        this.setLoadCapacity(xLoadCapacity);
        this.setTowingCapacity(xTowingCapacity);
    }

    public double getLoadCapacity() {
        return this.loadCapacity;
    }

    public double getTowingCapacity() {
        return this.towingCapacity;
    }

    public void setLoadCapacity(double xLoadCapacity) {
        if (xLoadCapacity >= 0)
            this.loadCapacity = xLoadCapacity;
        else
            System.out.println("Invalid value for load capacity");
    }

    public void setTowingCapacity(double xTowingCapacity) {
        if (xTowingCapacity >= 0)
            this.towingCapacity = xTowingCapacity;
        else
            System.out.println("Invalid value for towing capacity");
    }

    
    public boolean equals(Vehicle v) {
        if (!(v instanceof Truck))
            return false;

        Truck t = (Truck) v;

        return super.equals(v)
                && this.loadCapacity == t.loadCapacity
                && this.towingCapacity == t.towingCapacity;
    }

    
    public String toString() {
        return super.toString()
                + "\nLoad Capacity: " + loadCapacity
                + "\nTowing Capacity: " + towingCapacity;
    }
}
