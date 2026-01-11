import java.io.Serializable;
import java.util.Scanner;

public class Authentication implements Serializable {
    transient Scanner inputScanner;
    String username;
    DataManger data;
    
    public Authentication() {
        inputScanner = new Scanner(System.in);
        username = "";
        data = new DataManger();
    }
    
    public void start(){
        indentifyPeople();
    }

    public void indentifyPeople (){
        System.out.println("Welcome to the directory page! Please enter whether you are a manager or employee.");
        username = inputScanner.nextLine();
        if (username.equals("manager")){
            Manager manager = data.loadState("Manager.ser");
            if (manager == null){
                manager = new Manager();
            }
            manager.start();
            data.writeState(manager);
        } else if (username.equals("employee")){
            employeeAuthentifcation e = new employeeAuthentifcation(){};
            e.start();
        } //else {
        //     Customer c = new Customer();
        //     c.start();
        // }
    }
}
