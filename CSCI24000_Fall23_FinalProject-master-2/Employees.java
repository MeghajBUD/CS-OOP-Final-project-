import java.io.Serializable;
import java.util.HashMap;
import java.util.Scanner;


public abstract class Employees implements Serializable {
   protected Integer balenceSold;
   protected String name;
   protected Integer pin;
   transient Scanner employeeInput;
   protected Integer fatigueLevel;
   protected String fatigue;
   protected String employeeType;

   public Employees(){
      System.out.println("Welcome to employee landing page");
      this.name="";
      this.pin = 0000;
      this.balenceSold = 0;
      this.fatigueLevel = 1;
      this.fatigue = "";
      this.employeeType ="";
   }

   public String setName(){
      employeeInput = new Scanner(System.in);
      System.out.println("Please enter the name of the employee");
      name = employeeInput.nextLine();
      System.out.println("Name has been set");
      return name;
   }

   public String getName(){
      return name;
   }

   public Integer setPin(){
      pin = 1000;
      pin++;
      return pin;
   }

   public Integer getPin(){
      return pin;
   }


   //Methods to inworks to determine employee fatigue level 
   public String viewFatigueLevel(Integer fatigueLev){
      HashMap<Integer, String> fatigueMap = new HashMap<>(){{
         put(0 ,"Energetic");
         put(1, "Normal");
         put(2, "little Tired");
         put(3, "Tried");
         put(4, "Very Tried");
         put(5, "Sleepy"); 
      }};
      if (fatigueLev <= 0){
         fatigue = fatigueMap.get(0);
      } else if (fatigueLev >= 5){
         fatigue = fatigueMap.get(5);
      } else {
         fatigue = fatigueMap.get(fatigueLev);
      }
      return fatigue;
   }

   public Integer getFatigueLevel() {
       return fatigueLevel;
   }

   public void CreateEmployee(){
      System.out.println("Welcome to an add an employee.");
      name=setName();
      pin= setPin();
      fatigueLevel =0;
      balenceSold =0;
   }
   

}