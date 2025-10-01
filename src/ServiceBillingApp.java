import java.io.FileNotFoundException;
import java.util.Scanner;

public class ServiceBillingApp {
    public static void main(String[] args) throws FileNotFoundException {
        CarService carService = new CarService();
        Scanner sc = new Scanner(System.in);

        System.out.println("----------Car Service Center----------");
        while(true){
            System.out.println("1 for Add customer");
            System.out.println("2 for Display Services");
            System.out.println("3 for Exit");
            System.out.println("Enter your choice :");
            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Customer name :");
                    String name = sc.next();
                    System.out.println("Enter your Phone number :");
                    String phone = sc.next();
                    System.out.println("Enter your Car Model :");
                    String carModel = sc.next();
                    System.out.println("Enter your Car Number :");
                    String carNum = sc.next();
                    carService.addUser(name,phone,carNum,carModel);
                    break;

                case 2:
                    System.out.println("Enter your Car number :");
                    String carNo = sc.next();
                    carService.createInvoice(carNo);
                    break;

                case 3:
                    System.out.println("--------------Thank you for visiting--------------");
                    sc.close();
                    break;

                default:
                    System.out.println("Wrong Input Try again!!");
            }
        }

    }
}
