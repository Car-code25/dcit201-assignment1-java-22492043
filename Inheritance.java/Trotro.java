public class Trotro extends Vehicle{
    private String route;

    public String getRoute(){
        return route;
    }

    Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;

    }

    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) + 0.80 * km;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + getRoute();
    }
}
