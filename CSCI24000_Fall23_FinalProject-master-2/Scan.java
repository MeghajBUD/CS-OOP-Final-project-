import java.util.Scanner;

//how to take an input of anytype and store it??

//@SuppressWarnings ("unchecked") // ignore the typecastinng that is occuring 
public class Scan {
    Scanner inputScanner = new Scanner(System.in);
    public Scan(){

    }
    
    public String scanText(){
        String inputStr = inputScanner.nextLine();
        return inputStr;
    }

    public Integer scanInteger(){
        Integer inputInt = inputScanner.nextInt();
        return inputInt;
    }
}
