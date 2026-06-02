import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public abstract class Vehicle implements Costs{
    StringProperty vehicleId= new SimpleStringProperty();

    public String getVehicleName() {
        return vehicleName.get();
    }

    public StringProperty vehicleNameProperty() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName.set(vehicleName);
    }

    public String getVehicleId() {
        return vehicleId.get();
    }

    public StringProperty vehicleIdProperty() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId.set(vehicleId);
    }

    public String getRegistrationNumber() {
        return registrationNumber.get();
    }

    public StringProperty registrationNumberProperty() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber.set(registrationNumber);
    }

    public boolean isBooked() {
        return booked.get();
    }

    public BooleanProperty bookedProperty() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked.set(booked);
    }

    StringProperty vehicleName= new SimpleStringProperty();
    StringProperty registrationNumber= new SimpleStringProperty();
    BooleanProperty booked= new SimpleBooleanProperty();

    public Vehicle(String vehicleId,String vehicleName,String registrationNumber,boolean booked){
        this.vehicleId.set(vehicleId);
        this.vehicleName.set(vehicleName);
        this.registrationNumber.set(registrationNumber);
        this.booked.set(booked);
    }

    @Override
    public abstract double calculateRentalCost() ;

    @Override
    public String toString() {
        // Returns a formatted summary of the vehicle for display in the UI details label.
        // Using getter methods (getVehicleName(), etc.) ensures we get the String value 
        // instead of the StringProperty object itself.
        return getVehicleName() + ", " + getRegistrationNumber() + " " + (isBooked() ? "available" : "not available"+ ",R "+calculateRentalCost());
    }
}
