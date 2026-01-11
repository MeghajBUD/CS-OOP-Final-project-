import java.io.Serializable;

public class Main implements Serializable {

    Scan scannerScan = new Scan();
    public static void main(String[] args) {
        Authentication p = new Authentication();
        p.start();
        ///input = scannerScan.scanText();
        //System.out.println("This is the input string scanned: "+ input);
        //System.out.println("You can chosen: " + result);
    }
}
