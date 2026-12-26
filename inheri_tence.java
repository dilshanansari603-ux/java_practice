//Super keywore ---> Hold refrence of parent object
public class inheri_tence {
    public static void main(String[] args) {
    System.out.println("Inheritence ---> Inheritence is the acces child class to parents class");
    System.out.println("    --> Code Reusability");
    System.out.println("    --> Support Polymorphism");
    System.out.println("type of inheritence -> ");
    System.out.println("    --> Simple Inheritence");
    System.out.println("    --> Multi-level Inheritence");
    System.out.println("    --> Hierarchical Inheritence");
    System.out.println("    --> Multiple Inheritence(not support java) ---> multiple inheritence(diamond problem) solve problem using by interface ");

      car BMW=new car();
       BMW.start();
       BMW.change_gear();//simple inheritence
       BMW_CAR n_car=new BMW_CAR();
       n_car.start();
       n_car.change_gear();
       n_car.logo();
    bike hero=new bike(); // heirarichy inheritence
    hero.start();
    hero.change_gear();
    
    
    }
}
    /**
     * vehicle
     */
    class vehicle { //generic class
     public void start(){
            System.out.println("Congrats! Drive safely");
        }
        
    }
    /**
     * car
     * void changegear(){
     * System.out.println("Now! You can boost your speed")}
     */
//Simple inheritence
/*
vehichle
|
car
 */
 class car extends vehicle { // hierarichey inheritence
        void change_gear(){
            System.out.println("Now! You can boost your speed");
        }
    }
    class bike extends vehicle { // hierarichey inheritence
        void change_gear(){
            
            System.out.println("Now! You can boost your speed with hero bike ");
        }
    }
//parents (super classes) child (sub classes)
        
//Multi-level inheritence
/*vehicle
|
car
|
BMW-car
*/
/**
 * BMW_CAR
 * void Logo(){
 * System.out.println("This is BMW Car logo!")}
 */

 class BMW_CAR extends car { // multi-level inheritence
    void logo(){
        
        System.out.println("This is BMW Car logo!");
    }

    
}
// Hierarchy inheritence (tree like structure) two  child class extends same parents class
/*
      vehicle
      /     \
    car     bike
 */
    

