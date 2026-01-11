import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ConessionsWorker extends Employees{
    private String favoiteSnack;
    private Integer numOfBeveragesSold;
    private Integer numOfSnacksSold;
    private Integer inputPin;
    Members member;
    Manager manager;
    DataManger data;

    
    public ConessionsWorker(){
        this.inputPin=0;
    }

    public void start(){
        data = new DataManger();
        manager = data.loadState("Manager.ser");
        System.out.println("Welcome back Conessions employee");
        authConnessioner();
        ConessionsMenu();
    }

    public void authConnessioner(){
        employeeInput = new Scanner(System.in);
        while (inputPin != 1000){
            System.out.println("Please enter your pin");
            inputPin = employeeInput.nextInt();
            if (inputPin == 1000){
                System.out.println("Welcome Conession Worker" + name);
                System.out.println("");
            } else {
                System.out.println("");
                System.out.println("Incorrect pin");
                System.out.println("Please reenter pin");
            }
        }
    }

    //order food and cancel order 
    //view cart and checkout
    public void ConessionsMenu(){
        Integer input = 0;
        employeeInput = new Scanner(System.in);
        do {
            System.out.println("What would you like to do " + name + ".");
            System.out.println("1- Buy Conessions");
            //methods are in not functional yet beyond 1
            System.out.println("2- Display Food and Drink Menu"); 
            System.out.println("3- Recommand Favorite Snack");
            System.out.println("4- Print Recipt");
            System.out.println("0- Exit");
            input = employeeInput.nextInt();
            // System.out.println("5- Rank Employees by Sales");
            switch (input) {
                case 1:
                    buyConsessions();
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 0:
                    System.out.println("Goodbye Conession Worker");
                    break;
                default:
                    break;
            }
        } while (input != 0);
    }



    public void buyConsessions(){
        HashMap Conessions = new HashMap<Integer, String>(){{
            put(0 ,"Popcorn");
            put(1, "Cola");
            put(2, "Candy"); 
        }};
        HashMap popcornSizes = new HashMap<Integer, String>(){{
            put(0 ,"Small : $4");
            put(1, "Medium : $6");
            put(2, "Large : $8"); 
        }};
        HashMap colaAndCandySizes = new HashMap<Integer, String>(){{
            put(0 ,"Small : $2");
            put(1, "Medium : $4");
            put(2, "Large : $6"); 
        }};

        Integer menuInput =0; 
        Integer sizeInput =0;
        Integer cosTotal =0;
        employeeInput = new Scanner(System.in);
        System.out.println("Hello, costumer what would you like to order today?");
        for (Integer i =0; i < Conessions.size(); i++){
            System.out.println(i + "- " + (Conessions.get(i)));
        }
        menuInput = employeeInput.nextInt();
        switch (menuInput) {
            case 0:
                System.out.println("Hello, costumer what size Popcorn would you like?");
                for (Integer i =0; i < popcornSizes.size(); i++){
                    System.out.println(i + "- " + (popcornSizes.get(i)));
                }
                sizeInput = employeeInput.nextInt();
                costumerTransactions(sizeInput, menuInput, cosTotal);

                break;
            case 1, 2:
                if (menuInput == 1){
                    System.out.println("Hello, costumer what size Cola would you like?");
                } else {
                    System.out.println("Hello, costumer what size Candy would you like?");
                }
                for (Integer i =0; i < colaAndCandySizes.size(); i++){
                    System.out.println(i + "- " + (colaAndCandySizes.get(i)));
                }
                sizeInput = employeeInput.nextInt();
                costumerTransactions(sizeInput, menuInput, cosTotal);
                break;
            default:
                System.out.println("Invalid choice please try again");
                break;
        }
        
        
    }
    
    public void costumerTransactions(Integer sizeNum, Integer menuInt, Integer cosTot){
        //System.out.println("Your current total is: ", );
        //System.out.println("Would you like to add anything else ?");
        if (menuInt == 0){
            switch (sizeNum) {
                case 0:
                cosTot += 4;
                break;
                case 1:
                cosTot += 6;
                break;
                case 2:
                cosTot += 8;
                break;
                default:
                System.out.println("Invalid size selection!");
                break;
            }
        } else {
            switch (sizeNum) {
                case 0:
                cosTot += 2;
                break;
                case 1:
                cosTot += 4;
                break;
                case 2:
                cosTot += 6;
                break;
                default:
                System.out.println("Invalid size selection!");
                break;
            }
        }
        System.out.println("Your current total is $" + cosTot + " .");
        if (cosTot != 0){
            memberCheck(cosTot);
        }
    }
    
    public void memberCheck(Integer tot){
        String user = "";
        Integer rewardsPinInput;
        String memberUsePoints = "";
        Scanner employeeInput = new Scanner(System.in);
        Scanner memberUseRewards = new Scanner(System.in);
        System.out.println("Are you rewards member? Please enter Yes if you are.");
        user = employeeInput.nextLine();
        if (user.equals("Yes")){
            System.out.println("Please enter rewards pin");
            rewardsPinInput = employeeInput.nextInt();
            System.out.println(rewardsPinInput);
            for (Integer i =0; i < (manager.membersList.size()); i++){
                System.out.println("Member pin: " + (manager.membersList.get(i).getCostumerPin()));
                if (rewardsPinInput.equals(manager.membersList.get(i).getCostumerPin())){
                    System.out.println("Member found!");
                    member = manager.membersList.get(i);
                    System.out.println("Member Name: " + member.getCustomerName());
                    System.out.println("Member Points: " + member.getRewardPoints());
                    System.out.println("Would you like to use your reward points? Type Yes to use, and type No if you dont want to use.");
                    memberUsePoints = memberUseRewards.nextLine();
                    if (memberUsePoints.equals("Yes")){
                        member.usePoints(tot);
                    } else{
                        member.updatePoints(tot);
                    }
                    member.getTotalPoints();
                    break;
                }
            }

        } 
        
    }

    // @Override
    // public void CreateEmployee(ArrayList movieArrayList){
    //     System.out.println("You have successfully added a new Conessions Worker");
    //     System.out.println("Employee Name: " + name);
    //     System.out.println("Employee pin: " + pin);
    //     System.out.println("Intial fatigue level: " + (viewFatigueLevel(fatigueLevel)));
    // }
}
