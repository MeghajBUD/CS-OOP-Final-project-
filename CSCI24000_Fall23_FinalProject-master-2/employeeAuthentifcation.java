
import java.io.Serializable;
import java.util.Scanner;

public class employeeAuthentifcation implements Serializable{
    transient Scanner inputScanner ;
    String position;
    String empName;
    Manager manager;
    Booker booker;
    ConessionsWorker conessionsWorker;
    DataManger data;
    
    public employeeAuthentifcation(){
        inputScanner = new Scanner(System.in);
        position = "";
        data = new DataManger();
        empName = "";
    }
    
    public void start(){
        manager = data.loadState("manager.ser");
        if (manager == null){
            System.out.println("Manager is not active, consider activating manager.");
        } else{
            indentifyEmployee();
        }
    }
    
    public void indentifyEmployee(){
        inputScanner = new Scanner(System.in);
        while (((position.equals("1")) == false) && ((position.equals("2")) == false)){
            System.out.println("Welcome Employee, enter 1 for Booker or 2 for Concession staff");
            position = inputScanner.nextLine();
            if (position.equals("1")){
                System.out.println("");
                verifyName(position);
                
                
            }else if (position.equals("2")){
                System.out.println("");
                verifyName(position);
                
            }else {
                System.out.println("");
                System.out.println("Incorrect employee username");
                System.out.println("Please reenter employee username");
            }
        }

    }
    
    public void verifyName(String empPosition){
        System.out.println("Please enter your name");
        empName = inputScanner.nextLine();
        if (empPosition.equals("2")){
            for (Integer i = 0; i<(manager.conessionersList.size()); i++){
                //System.out.println(manager.conessionersList.get(i).name);
                if (empName.equals((manager.conessionersList.get(i).getName()))){
                    System.out.println("Employee name found. Welcome back " + empName + "!");
                    conessionsWorker = manager.conessionersList.get(i);
                    conessionsWorker.start();
                } else{
                    System.out.println("Employee name not found, please try again");
                }
            }
        }else{
            for (Integer i = 0; i<(manager.bookerList.size()); i++){
                //System.out.println(manager.conessionersList.get(i).name);
                if (empName.equals((manager.bookerList.get(i).getName()))){
                    System.out.println("Employee name found. Welcome back " + empName + "!");
                    booker = manager.bookerList.get(i);
                    booker.start();
                } else{
                    System.out.println("Employee name not found, please try again");
                }
            }
        }
    }
}
