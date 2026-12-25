public class Taxi extends Vehicle{
    public boolean airConditioned;
    private static int capacity = 4;

    Taxi(String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber, capacity, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if(airConditioned==true){
            return super.calculateFare(km) * 1.2;
        }
        else{
            return super.calculateFare(km);
        }

    }

    @Override
    public String getDetails(){
        return super.getDetails() + airConditioned;

    }

}
