/* Abstraction  --->
                    ---> this is use for what ? / how 
 */

public class abstraction {// family of similar object 
    public static void main(String[] args) {
        car c1=new fuelCar();
        c1.start();
        c1.eccelerate();
        c1.Break();
        c1.stop();
    }
    
}
 abstract class car{
    void start(){
        System.out.println("Car is Started,You have to drive safely!");
    }
    abstract void eccelerate();
    abstract void Break();
    void stop(){
        System.out.println("Now Car is Stopped,Congrats! you safely driven the car ");
    }

}
class fuelCar extends car{
    @Override
    void eccelerate() {
       System.out.println("Fuel car eccelerate their speed");
    }
    @Override
    void Break() {
       System.out.println("Fuel car is stoping");
    }
}
class electricCar extends car{
    @Override
    void eccelerate(){
    System.out.println("Electric car eccelerate their speed");
}
    @Override
    void Break() {
       System.out.println("Fuel car is stoping");
    }
}