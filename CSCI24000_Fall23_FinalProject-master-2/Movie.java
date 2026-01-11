import java.util.Scanner;
import java.io.Serializable;


public class Movie implements Serializable{
    private Languages language;
    private Guidence guideRatings;
    private Genre genre; 
    private String title;
    private Integer tickets;
    transient Scanner inputInt;
    private Integer langNum;
    private Integer guideNum;
    private Integer genreNum;
    Manager manager;
    DataManger data;

    public Movie(){
        this.title = "";
        this.inputInt = new Scanner(System.in);
        this.tickets = 0;
    } 
    
    public void createMovie(){
        this.guideNum = 0;
        this.langNum = 0;
        this.genreNum = 0;
        title = setTitle();
        this.language = setLanguages();
        this.guideRatings = setGuide();
        this.genre = setGenre();
        tickets = setTickets();

    }

    public Languages setLanguages(){
        while ((langNum != 1) && (langNum != 2) && (langNum != 3) && (langNum != 4) && (langNum != 5)){
            System.out.println("What language is the movie in? Choose from following options: 1: Hindi, 2: Nepali, 3: French, 4: Japanese, 5: English");
            langNum = inputInt.nextInt();
            switch (langNum) {
                case 1:
                    language = Languages.HINDI;
                    break;
                case 2:
                    language = Languages.NEPALI;
                    break;
                case 3:
                    language = Languages.FRENCH;
                    break;
                case 4:
                    language = Languages.JAPANESE;
                    break;
                case 5:
                    language = Languages.ENGLISH;
                    break;
                default:
                    System.out.println("Error Movie language is not available, please try again");
                    break;
            }
        }
        System.out.println(language);
        return language;
    }

    public Languages getLanguages(){
        return language;
    }

    public Guidence setGuide(){
        while ((guideNum != 1) && (guideNum != 2) && (guideNum != 3) && (guideNum != 4) && (guideNum != 5)){

            System.out.println("What is the movie's guidence rating? 1: G, 2: PG, 3: PG-13, 4: R, 5: NC17");
            guideNum = inputInt.nextInt();
            switch (guideNum) {
                case 1:
                    guideRatings = Guidence.G;
                    break;
                case 2:
                    guideRatings = Guidence.PG;
                    break;
                case 3:
                    guideRatings = Guidence.PG13;
                    break;
                case 4:
                    guideRatings = Guidence.R;
                    break;
                case 5:
                    guideRatings = Guidence.NC17;   
                    break;
                default:
                    System.out.println("Error Movie rating is invalid, please try again");
                    break;
            }
        }
        System.out.println(guideRatings);
        return guideRatings;
    }

    public Guidence getGuide(){
        return guideRatings;
    }

    public Genre setGenre(){
        while ((genreNum != 1) && (genreNum != 2) && (genreNum != 3) && (genreNum != 4) && (genreNum != 5) && (genreNum != 6)){

            System.out.println("What the is movie's genre? 1: Action and Adventure, 2: Sci-fi, 3: Drama, 4: Biopic/Documentary, 5: Romance, 6: Horror");
            genreNum = inputInt.nextInt();
            switch (genreNum) {
                case 1:
                    genre = Genre.ACTION_AND_ADVENTURE;
                    break;
                case 2:
                    genre = Genre.SCI_FI;
                    break;
                case 3:
                    genre = Genre.DRAMA;
                    break;
                case 4:
                    genre = Genre.BIOPIC;
                    break;
                case 5:
                    genre = Genre.ROMANACE;   
                    break;
                case 6:
                    genre = Genre.HORROR;   
                    break;
                default:
                    System.out.println("Error Movie genre is invalid or unavailable, please try again");
                    break;
            }
        }
        System.out.println(genre);
        return genre;
    }

    public Genre getGenre(){
        return genre;
    }

    public String setTitle(){
        System.out.println("What is the name of the Movie?");
        title = inputInt.nextLine();
        return title;
    }

    public String getTitle(){
        return title;
    }

    public Integer setTickets(){
        System.out.println("How many tickets would you like to add to the movie showing?");
        tickets = inputInt.nextInt();
        System.out.println("There are " + tickets + " tickets available.");
        return tickets;
    }

    
    //these are some methods to chnage the amount of tickets added and removed depending on tickets sold or by Booker issuing more tickets
    public Integer decrementTickets(Integer ticketsSold){
        tickets= tickets - ticketsSold;
        return tickets;
    }

    public Integer incrementTickets(Integer ticketsAdded){
        tickets = tickets + ticketsAdded;
        return tickets;
    }

}
