import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private User user;
    private List<Service> serviceList;
    private double totalAmount;

    public Invoice(User user) {
        this.user = user;
        this.serviceList = new ArrayList<>();
        this.totalAmount=0;
    }

    public void addService(Service service){
        serviceList.add(service);
        totalAmount+=service.getPrice();
    }

    public void printInvoice(){
        System.out.println("-------------------Invoice-------------------");
        System.out.println();
        System.out.println("Customer Name : "+user.getName()+" | Phone : "+user.getPhn()+
                " | Car Model : "+user.getCar().getCarModel()+" | Car Number : "+user.getCar().getCarNum());
        System.out.println("Services : ");
        for (int i = 0; i < serviceList.size(); i++) {
            System.out.println((i+1)+" "+serviceList.get(i).getName()+"- Rs."+serviceList.get(i).getPrice());
        }
        System.out.println("Total Amount : Rs."+totalAmount);
        System.out.println("----------------------------Thank You for coming----------------------------");
    }
}
