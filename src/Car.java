public class Car extends Vehicle{
    int numberDays;
    double ratePerDay=300;
    double suvPrice=600;
    boolean isSuv;

    public Car(String vehicleId,String vehicleName,String registrationNumber,boolean booked,int numberDays,boolean isSuv){
        super(vehicleId, vehicleName, registrationNumber, booked);
        this.isSuv=isSuv;
        this.numberDays=numberDays;
    }

    @Override
    public double calculateRentalCost() {
        if(isSuv){
            return (300*numberDays)+suvPrice;
        }else{
            return (300*numberDays);
        }
    }

    @Override
    public String toString() {
        return super.getVehicleName()+": "+super.getRegistrationNumber()+" :Amount "+calculateRentalCost()+" :days"+numberDays;
    }
}
