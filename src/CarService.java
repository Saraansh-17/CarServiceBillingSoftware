import java.io.FileNotFoundException;
import java.util.*;

public class CarService {
    private Map<String,User> usersMap;
    private List<Service> availableService;

    public CarService() throws FileNotFoundException{
        this.usersMap = new HashMap<>();
        this.availableService = new ArrayList<>();
        loadServices();
    }

    private void loadServices() {
        availableService.add(new Service("Car Wash",1000));
        availableService.add(new Service("Alloy Wheels",5000));
        availableService.add(new Service("AC repairing",500));
        availableService.add(new Service("New Tyre",2000));
        availableService.add(new Service("Wheel Alignment",300));
    }

    public void addUser(String name, String phone, String carNum, String carModel){
        Car car = new Car(carModel,carNum);
        User user = new User(name,phone,car);
        usersMap.put(carNum,user);
        System.out.println("Customer added successfully...");
    }

    public void createInvoice(String carNum){
        if(!usersMap.containsKey(carNum)){
            System.out.println("You have entered the wrong info..");
        }
        Scanner sc = new Scanner(System.in);
        User user = usersMap.get(carNum);
        Invoice invoice = new Invoice(user);
        System.out.println("Available Services :");
        for (int i = 0; i < availableService.size(); i++) {
            System.out.println((i+1)+".) "+availableService.get(i).getName()+
                    " - Rs."+availableService.get(i).getPrice());
        }
        while(true){
            System.out.println("Enter the number to add the service and 0 to exit");
            int choice = sc.nextInt();
            if(choice == 0) break;
            if(choice > 0 && choice <= availableService.size()){
                invoice.addService(availableService.get(choice-1));
                System.out.println("Service Added Successfully ....");
            }
            else{
                System.out.println("Invalid Choice..");
            }
        }
        invoice.printInvoice();
    }

}
