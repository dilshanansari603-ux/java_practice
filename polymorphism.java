/* Polymorphism
         |
    many + forms

 ---> same object behave/response diffrently on same command if one parameter is changed

                 Polymorphism
                /           \
            Compiletime     Runtime
    (method overloading)     (method overriding)

Static ---> they belongs to class,not an object
private ---> private method can not be overriden
final keyword ---> final keyword can not be overriden
field/variable ---> variable can't be polymorphism
 */



public class polymorphism {
    public static void main(String[] args) {
         //  method use with parameter  call it overloading of polymorphism
        bird  d=new bird();
        d.fly();
        d.fly(true);
        
        // run method use every class so we can call it overriding of polymorphism
        animal d2=new Dog();
        d2.run();
        animal human=new Human();
        human.run();
        animal duck =new Duck();
        duck.run();
        
    }
   //  method use with parameter  call it overloading of polymorphism 
}
class bird{
    void fly(){
        System.out.println("bird is flying");
    }
    
    void fly(boolean isdog){
        if(true){
            System.out.println("bird is flying very fast");
        }
    }


}
// run method use every class so we can call it overriding of polymorphism
abstract class animal{
        abstract void run();
}
class Dog extends animal{
   
    void run(){
        System.out.println("Dog is running");
    }
 
   
}
class Human extends Dog{
    void run(){
        System.out.println("Human is running");
    }
   
}
class Duck extends Human{
    void run(){
        System.out.println("Duck is running");
    }
}