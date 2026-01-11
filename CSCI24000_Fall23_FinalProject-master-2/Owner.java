import java.util.Scanner;

public class Owner {
    Scanner inputScanner;
    String password;
    
    public Owner(){
        password = "";
        inputScanner = new Scanner(System.in);
    }
    
    public void Start(){
        System.out.println("Please enter password");
        authOwner();
        ownerMenu();

    }

    public void authOwner(){
        while ((password.equals("whoistheboss")) == false){
            password = inputScanner.nextLine();
            if (password.equals("whoistheboss")){
                System.out.println("Welcome Owner, choose from the options below");
                System.out.println("");
            } else {
                System.out.println("");
                System.out.println("Incorrect password");
                System.out.println("Please reenter password");
            }
        }

    }

    public void ownerMenu(){
        System.out.println("1- Add");
        System.out.println("2- Remove Theater");
        System.out.println("3- Rank Consession Workers by Sales");
        System.out.println("4- Rank Managers by total employee satisfaction and sales");
        System.out.println("5- Rank Bookers by Sales");
        System.out.println("5- Add Manager");
        System.out.println("6- Remove Manager");
        System.out.println("0- Exit");
        // System.out.println("5- Award Top Employee"); //Determined by 
        // System.out.println("1- Encourage Employees ");
        // System.out.println("4- View Employee Fatigue");
    }

}
