import java.util.Scanner;
import java.util.jar.Attributes.Name;
import java.io.Serializable;
import java.util.ArrayList;

public class Manager implements Serializable {
    private static final String Name = null;
    transient Scanner inputScanner;
    String password;
    Integer input;
    ArrayList<Movie> moviesList;
    ArrayList<Members> membersList;
    ArrayList<Booker> bookerList;
    ArrayList<ConessionsWorker> conessionersList;
    Integer ID;

    
    public Manager(){
        inputScanner = new Scanner(System.in);
        moviesList = new ArrayList<>();
        membersList = new ArrayList<>();
        bookerList = new ArrayList<>();
        conessionersList = new ArrayList();
        input =0;
        ID=0;
    }
    public void start(){
        System.out.println("Please enter password");
        authManager();
        managerMenu();
    }
    public void authManager(){
        inputScanner = new Scanner(System.in);
        password = "";
        while ((password.equals("whoismanager")) == false){
            password = inputScanner.nextLine();
            if (password.equals("whoismanager")){
                System.out.println("Welcome Manager, choose from the options below");
                System.out.println("");
            } else {
                System.out.println("");
                System.out.println("Incorrect password");
                System.out.println("Please reenter password");
            }
        } 

    }

    public void managerMenu(){
        inputScanner = new Scanner(System.in);
        do { 
            System.out.println("1- Add Movie");
            System.out.println("2- Delete Movie");
            System.out.println("3- List Movies ");
            System.out.println("4- List Employees");
            System.out.println("5- Add Employee");
            System.out.println("6- Remove Employee");
            System.out.println("7- Add Members");
            System.out.println("8- List Members");
            System.out.println("9- Remove Members");
            System.out.println("0- Exit");
            // System.out.println("5- Rank Employees by Sales");
            input = inputScanner.nextInt();
            switch (input) {
                case 1:
                    if (moviesList.size() < 5){
                        addMovie();
                    } else {
                        System.out.println("Reached max amount of movies shown, try and delete a movie, before adding a new one");
                    }
                    break;
                case 2:
                    if (moviesList.size() > 0){
                        removeMovie();
                    } else {
                        System.out.println("There are no movie showing present for deletion, consider adding movies before deleting");
                    }
                    break;
                case 3:
                    listMovies();
                    break;
                case 4:
                    listEmployees();
                    break;
                case 5:
                    addEmployee();
                    break;
                case 6:
                    removeEmployee();
                    break;
                case 7:
                    addMember();
                    break;
                case 8:
                    listMembers();
                    break;
                case 9:
                    
                    break;    
                case 0:
                    System.out.println("Goodbye Manager");
                    break;
                default:
                    break;
            }
        } while (input != 0);
    }

    public void addMovie(){
        boolean movieExists = false;
        Movie movie = new Movie();
        movie.createMovie();

        for (Integer i = 0; i< moviesList.size(); i++ ){
            if ((movie.getTitle()).equals(moviesList.get(i).getTitle())) {
                System.out.println("Movie already exists, please enter a new title.");
                movieExists = true;
                break;
            }
        }

        if (!movieExists) {
            moviesList.add(movie);
        }

    }
    
    public void listMovies(){
        String movieTitle ="";
        Guidence movieRatings;
        Genre movieGenre;
        Languages movieLanguages;
        System.out.println("Now Showing");
        for (Integer i = 0; i< moviesList.size(); i++ ){
            movieTitle = moviesList.get(i).getTitle();
            movieRatings = moviesList.get(i).getGuide();
            movieGenre = moviesList.get(i).getGenre();
            movieLanguages = moviesList.get(i).getLanguages();
            System.out.println("Id: " + i + "    " + movieTitle + ":  " + movieRatings + "    " + movieGenre + "     " + movieLanguages);
        }

    }

    public void listEmployees(){
        System.out.println("Employees List");
        
        //to see list of employees
        for (Integer i = 0; i< conessionersList.size(); i++ ){
            System.out.println((conessionersList.get(i).getClass()) + " : " + "Id: " + i + " / " + (conessionersList.get(i).name));
        }

        for (Integer i = 0; i< bookerList.size(); i++ ){
            System.out.println((bookerList.get(i).getClass()) +" : " + "Id: "+ i + " / " + (bookerList.get(i).name));;
        }

    }

    public void removeMovie(){
        Movie movie = new Movie();
        Scanner inputnum = new Scanner(System.in);
        Integer selectId = 0;

        listMovies();
        System.out.println("Please enter the ID number of the movie you like to stop showing?");
        selectId = inputnum.nextInt();

        if ((0 > selectId) || (selectId > ((moviesList.size())-1))){
            System.out.println("Sorry invalid movie id, please try again");
        } else {
            movie = moviesList.get(selectId);
            moviesList.remove(movie);
            System.out.println("Movie removed successfully");
            
        }
    }

    public void addEmployee(){
        boolean bookerExists = false;
        boolean conessionerExists = false;

        System.out.println("Which type of employee would you like to add? 1: Ticket Booker 2: Conessions Stand Worker");
        Integer employeeSelection = 0;
        employeeSelection = inputScanner.nextInt();
        switch (employeeSelection) {
            case 1:
                Booker booker = new Booker();
                booker.CreateEmployee();
                for (Integer i = 0; i< bookerList.size(); i++ ){
                    if ((booker.name).equals(bookerList.get(i).name)) {
                        System.out.println("Booker already exists.");
                        bookerExists = true;
                        break;
                    }
                }

                if (!bookerExists) {
                    bookerList.add(booker);
                }
                    
                break;
            case 2:
                ConessionsWorker conessionsWorker = new ConessionsWorker();
                conessionsWorker.CreateEmployee();

                for (Integer i = 0; i< conessionersList.size(); i++ ){
                    if ((conessionsWorker.name).equals(conessionersList.get(i).name)) {
                        System.out.println("Concession staff already exists.");
                        conessionerExists = true;
                        break;
                    }
                }

                if (!conessionerExists) {
                    conessionersList.add(conessionsWorker);
                }

                break;
            default:
                System.out.println("Invalid number option, please try again.");
                break;
        }
    }

    public void removeEmployee(){
        Booker booker = new Booker();
        ConessionsWorker conessionsWorker = new ConessionsWorker();
        
        inputScanner = new Scanner(System.in);
        input =0;
        System.out.println("Choose a type of employee to be terminated. 1: Ticket Booker, 2: Conession Employee");
        input = inputScanner.nextInt();
        if (input == 1){
            
            for (Integer i = 0; i< bookerList.size(); i++ ){
                System.out.println((bookerList.get(i).getClass()) +" : " + "Id: "+ i + " / " + (bookerList.get(i).name));;
            }
            System.out.println("Choose a employee to be terminated by entering id number");
            Scanner inputnum = new Scanner(System.in);
            Integer selectId = 0;
            selectId = inputnum.nextInt();
            if ((0 > selectId) || (selectId > ((bookerList.size())-1))){
                System.out.println("Sorry invalid employee id, please try again");
            } else {
                booker = bookerList.get(selectId);
                bookerList.remove(booker);
                System.out.println("Removed successfully");
                
            }
        }
        else if (input == 2){
            for (Integer i = 0; i< conessionersList.size(); i++ ){
                System.out.println((conessionersList.get(i).getClass()) + " : " + "Id: " + i + " / " + (conessionersList.get(i).name));
            }
            System.out.println("Choose a employee to be terminated by entering id number");
            Scanner inputnum = new Scanner(System.in);
            Integer selectIds = 0;
            selectIds = inputnum.nextInt();
            if ((0 > selectIds) || (selectIds > ((conessionersList.size())-1))){
                System.out.println("Sorry invalid employee id, please try again");
            } else {
                conessionsWorker = conessionersList.get(selectIds);
                conessionersList.remove(conessionsWorker);
                System.out.println("Removed successfully");
                
            }
        } else {
            System.out.println("Invaild option, please try again");
        }


        //to see list of employees


    }

    
    public void addMember(){
        Members customer = new Members();
        customer.createCustomer();
        membersList.add(customer);
        // out to see list of employees
            for (Integer i = 0; i< membersList.size(); i++ ){
                //System.out.println(customerList.get(i));
                System.out.println(membersList.get(i).Name);
            }
    }

    public void listMembers(){
        System.out.println("Members List");
        
        //to see list of employees
        for (Integer i = 0; i< membersList.size(); i++ ){
            System.out.println("Id: " + i + " / " + "Name: " + (membersList.get(i).getCustomerName()) +  " / Balence: " + (membersList.get(i).getRewardPoints())+ " / " + "Pin: " + membersList.get(i).getCostumerPin());
        }
    }
    
    public Integer getListSize(ArrayList list){
        return list.size();
    }

}
