import java.util.ArrayList;
import java.util.Scanner;

public class Booker extends Employees{
    private String password;
    private String favoriteMovie;
    private Integer numOfTicketsSold;
    private String movieSelect;
    Manager manager;
    DataManger data;
    Movie movie;
    Members member;
    private Integer inPin;
    private Integer ticketsSold;
    
    
    public Booker(){
        this.employeeInput = new Scanner(System.in);
        this.password = "";
        this.favoriteMovie = "";
        this.numOfTicketsSold =0;
        this.inPin =0; 
        this.ticketsSold = 0;
        
    }
    
    public void start(){
        data = new DataManger();
        manager = data.loadState("Manager.ser");
        System.out.println("Please enter pin");
        authBooker();
        BookerMenu();
        data.writeState(manager);
    }
    public void authBooker(){
        employeeInput = new Scanner(System.in);
        while (inPin != 2000){
            inPin = employeeInput.nextInt();
            if (inPin == 2000){
                System.out.println("Welcome back, what would you like to do?");
                System.out.println("");
            } else {
                System.out.println("");
                System.out.println("Incorrect pin");
                System.out.println("Please reenter pin");
            }
        }
        
    }
    
    
    // add tickets and remove tickets 
    // 
    public void BookerMenu(){
        employeeInput = new Scanner(System.in);
        Integer input =0;
        do {
            System.out.println("What would you like to do " + name + ".");
            System.out.println("1- Book Tickets");
            System.out.println("2- Display Movies");
            System.out.println("3- Add tickets");
            System.out.println("4- Remove tickets");
            System.out.println("0- Exit");
            // System.out.println("5- Rank Employees by Sales");
            input = employeeInput.nextInt();
            switch (input) {
                case 1:
                bookTicket();
                break;
                case 2:
                displayMovies();
                break;
                case 3:
                //addTicket();
                break;
                case 4:
                //addTicket();
                break;
                case 0:
                System.out.println("Goodbye Booker");
                break;
                default:
                break;
            }
        } while (input != 0);
    }
    
    
    public void displayMovies(){
        manager.listMovies();
    }
    
    public void bookTicket(){
        displayMovies();
        employeeInput = new Scanner(System.in);
        System.out.println("Enter the name of the movie you would like to watch");
        movieSelect = employeeInput.nextLine();
        for (Integer i =0; i < (manager.moviesList.size()); i++){
            if (movieSelect.equals(manager.moviesList.get(i).getTitle())){
                System.out.println("How many tickets would like to " + movieSelect);
                ticketsSold = employeeInput.nextInt();
                checkout(ticketsSold);
                break;
            } else if ((i==((manager.moviesList.size())-1)) && (movieSelect.equals(manager.moviesList.get(i).getTitle()) == false)){
                System.out.println("Sorry movie not found try again!");
            }
        } 
    }
    
    public void incrementNumOfTicketsSold(Integer tickets){
        numOfTicketsSold+=tickets;
        
    }
    
    public void checkout(Integer tickets){
        Integer total = tickets*10;
        System.out.println("Your total is $" + (total));
        memberCheck(total);
        incrementNumOfTicketsSold(tickets);
        System.out.println("Enjoy the movie, see you soon!");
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
    
    public void createBooker(ArrayList movieArrayList){
        // employeeInput = new Scanner(System.in);
        
        // System.out.println("Please select your favorite movie");
        // favoriteMovie = employeeInput.nextLine();
        // boolean isMovieInList =false;
        // while (!(isMovieInList)){
        //     if (movieArrayList.contains(favoriteMovie)){
        //         System.out.println("Employee favorite movie has been set! : " + favoriteMovie);
        //         isMovieInList = true;
        //     }
        // }

        // System.out.println("You have successfully added a new Ticket Booker");
    }



    // @Override
    // public void CreateEmployee(ArrayList movieArrayList){
    //     super.CreateEmployee(movieArrayList);
    //     createBooker(movieArrayList);
    //     System.out.println("Employee Name: " + name);
    //     System.out.println("Employee pin: " + pin);
    //     System.out.println("Intial fatigue level: " + (viewFatigueLevel(fatigueLevel)));
    // }


}
