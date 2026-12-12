import java.util.Scanner;

public class method {
    //without static create method
    void withoutStatc(){
        System.out.println("using non static method");
    }
    //no return type without parameter
    static void myMethod() {
        System.out.println("I just got executed!");
    }
    //no return type with parameter
    static void voidMethod(int kiraya) {
        System.out.println("This is the rent of my house: " + kiraya);
    }
    //return type without parameter
    static int returnMethod() {
        return 10;
    }
     //return type with parameter
    static int return_withParameterMethod(int paise) {
        return paise;
    }
    public static void main(String[] args) {
        System.out.println("let's learn Method!");
        System.out.println("---------------------------------------------------------------");
        //calling the methods
        method.myMethod();
        //calling the method with parameter

        voidMethod(1500);
        //calling the method with return type

        int result = returnMethod();
        System.out.println("The return value of the method is without parameter: " + result);

        //calling the method with return type and parameter
        int result2 = return_withParameterMethod(2000);
        System.out.println("The return value of the method with parameter is: " + result2);

        //Static --> by name call hoga
        //Non-static --> object create krna padega
        //how to create object 
        System.out.println("how to create object for call non static method --->");
        //  Scanner withstatic = new Scanner();
        method obj=new method();
       obj.withoutStatc();
    }
    
}
