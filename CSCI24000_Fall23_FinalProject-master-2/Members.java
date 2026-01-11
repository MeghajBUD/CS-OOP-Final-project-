import java.io.Serializable;
import java.util.Scanner;

public class Members implements Serializable{
    private Integer rewardPoints;
    private Integer Movie;
    private Integer rewardsPin;

    String Name;
    transient Scanner cosInputScanner;

    public Members(){
        this.rewardsPin=0;
        this.Movie=0;
        this.Name="";
    }
    
    public void start(){
        System.out.println("");
        System.out.println("Welcome Customer, choose from the following options");
    }
    
    
    public String setCustomerName(){
        cosInputScanner = new Scanner(System.in);
        System.out.println("Please enter your name");
        Name = cosInputScanner.nextLine();
        System.out.println("Name has been set");
        return Name;
    }

    public String getCustomerName(){
        return Name;
    }
    
    public Integer setCostumerPin(){
        cosInputScanner = new Scanner(System.in);
        System.out.println("Set an costumer rewards pin");
        rewardsPin = cosInputScanner.nextInt();
        return rewardsPin;
    }

    public Integer getCostumerPin(){
        return rewardsPin;
    }
    
    public void createCustomer(){
        Name = setCustomerName();
        rewardPoints = 0;
        rewardsPin = setCostumerPin();
        System.out.println("Successfully regsistered as rewards member");
    }
    
    public void updatePoints(Integer points){
        System.out.println("Previous points balence" + rewardPoints);
        rewardPoints= rewardPoints + points;
        System.out.println("Current points balence " + rewardPoints);
    }

    public void usePoints(Integer points){  
        if (rewardPoints < points){
            System.out.println("Sorry you don't have enough points to book tickets. Please pay with card or cash");
            System.out.println("Payment successful with cash/card");
            updatePoints(points);
        } else {
            rewardPoints = rewardPoints - points;
            System.out.println("Total points after transaction: " + rewardPoints);
        }

    }
    
    public void getTotalPoints(){
        System.out.println("Total points : " + rewardPoints);
    }

    public Integer getRewardPoints(){
        return rewardPoints;
    }

}
