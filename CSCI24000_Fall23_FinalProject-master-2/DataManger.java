import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DataManger {
    public void writeState(Manager managerObject){
        try {
            FileOutputStream fos = new FileOutputStream("Manager.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(managerObject);
            System.out.println("Manager has been saved");
        } catch (FileNotFoundException e) {
            System.out.println("Manager.ser file not found");
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }

    public Manager loadState(String filename){
        Manager manager = null;
        
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            manager = (Manager) in.readObject();
            System.out.println("Manager account has been loaded " + manager);
        } catch (IOException e) {
            // TODO: handle exception
            System.out.println("A manager was not found. Creating a new manager.");
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return manager;
    }
}
