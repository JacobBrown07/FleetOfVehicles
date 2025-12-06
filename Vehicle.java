//Jacob Andrew Brown
public class Vehicle {
    private String manufacturerName;
    private int numberOfCylinders;
    private String ownerName;

    // Default constructor
    public Vehicle() {
        this.manufacturerName = "None";
        this.numberOfCylinders = 1;
        this.ownerName = "None";
    }

    // Parameterized constructor
    public Vehicle(String xManufacturerName, int xNumberOfCylinders, String xOwnerName) {
        this.setManufacturerName(xManufacturerName);
        this.setNumberOfCylinders(xNumberOfCylinders);
        this.setOwnerName(xOwnerName);
    }

    // Accessors
    public String getManufacturerName() {
        return manufacturerName;
    }

    public int getNumberOfCylinders() {
        return numberOfCylinders;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Mutators
    public void setManufacturerName(String xManufacturerName) 
    {
    	this.manufacturerName = xManufacturerName;
    }

    public void setNumberOfCylinders(int xNumberOfCylinders)
    {
        if(xNumberOfCylinders > 0) 
        {
            this.numberOfCylinders = xNumberOfCylinders;
        }
        else
        {
        	System.out.println("Invalid value for number of cylinders");
        }
    }
            

    public void setOwnerName(String xOwnerName) 
    {
    	this.ownerName = xOwnerName;
    }

    // equals method
    public boolean equals(Vehicle v) {
        return this.manufacturerName.equals(v.manufacturerName) && this.numberOfCylinders == v.numberOfCylinders && this.ownerName.equals(v.ownerName);
    }

    // toString method
    public String toString() {
        return "Manufacturer's Name: " + manufacturerName + "\nNumber Of Cylinders: " + numberOfCylinders + "\nOwner's Name: " + ownerName;
    }
}
