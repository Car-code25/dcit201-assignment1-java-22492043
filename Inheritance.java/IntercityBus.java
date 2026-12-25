public class IntercityBus extends Vehicle{
    private String company;
    public String getCompany(){
        return company;
    }

    IntercityBus(String registrationNumber, int capacity, double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public double calculateFare(double km){
        return super.calculateFare(km);
    }

    @Override
    public String getDetails(){
        return super.getDetails() + getCompany();
    }
}
