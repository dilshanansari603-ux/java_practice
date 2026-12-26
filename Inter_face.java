/*Interface --->
                ---> Responsbility,Capability,Role
                ---> As like Contract
                ---> This is not create an object | create pure what ?(pure abstract class)

*/
public class Inter_face {
    public static void main(String[] args) {
    // this is not an object , it is follow the ruel of interface WHAT ? , it is not follow HOW 
        Icar c1=new diselCar();
        c1.start();
        c1.change_gear();
        c1.eccelerate();
        c1.Break();
        c1.stop();
        System.out.println("--------------------------------------------------------------------");
        Icar c2=new eCar();
        c2.start();
        c2.change_gear();
        c2.eccelerate();
        c2.Break();
        c2.stop();
    }
    
}
interface Icar{
    void start();
    void change_gear();
    void eccelerate();
    void Break();
    void stop();
}
 class diselCar implements Icar{
    @Override
    public void start(){
        System.out.println("Disel Car is started,you have to drive safely");
    }
    @Override
    public void change_gear(){
        System.out.println("Now!You can Change gear for drive your car");
    }
    @Override
    public void eccelerate(){
        System.out.println("Disel car eccelerate their speed");
    }
    @Override
    public void Break(){
        System.out.println("Disel car is stopping");
    }
    @Override
    public void stop(){
        System.out.println("Now your Car is Stopped,Congrats!you driven car safely");
    }
}
class eCar implements Icar{
    @Override
    public void start(){
        System.out.println("Electric Car is started,you have to drive safely");
    }
    @Override
    public void change_gear(){
        System.out.println("Now!You can Change gear for drive your car");
    }
    @Override
    public void eccelerate(){
        System.out.println("Electric car eccelerate their speed");
    }
    @Override
    public void Break(){
        System.out.println("Electric car is stopping");
    }
    @Override
    public void stop(){
        System.out.println("Now your Car is Stopped,Congrats!you driven car safely");
    }
}