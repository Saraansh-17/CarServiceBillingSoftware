public class User {
    private String name;
    private String phn;
    private  Car car;

    public User(String name, String phn, Car car) {
        this.name = name;
        this.phn = phn;
        this.car = car;
    }
    public String getName(){
        return this.name;
    }
    public String getPhn(){
        return this.phn;
    }
    public Car getCar(){
        return this.car;
    }
}
