public class DeliveryVan extends Vehicle{
    int NumberOfDays;
    public DeliveryVan(String vehicleId,String vehicleName,String registrationNumber,boolean booked,int NumberOfDays){
        super(vehicleId, vehicleName, registrationNumber, booked);
        this.NumberOfDays=NumberOfDays;
    }

    @Override
    public double calculateRentalCost() {
        return 1000*NumberOfDays;
    }

    @Override
    public String toString() {
        return super.getVehicleName()+": "+super.getRegistrationNumber()+" :Amount "+calculateRentalCost();
    }
}
