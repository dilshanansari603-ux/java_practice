public class super_keyword {
    public static void main(String[] args) {
        B b=new B();
        b.Attendlab();
        
    }
    
}
/**
 * A
 * void markattendence(){
 * }
 */
 class A {
    void markattendence(){
        int x=45;
        System.out.println("Attend in class"+x);
    }

    
}
/**
 * B
 */
//super keyword --->
// 1-> use for access parents class variable
// 2-> I can call parents class method using super keyword
// 3-> Call parents class constructor
 class B extends A {
void Attendlab(){
    super.markattendence();
    System.out.println("Attend lab");
}
    
}
/**
 * student
 *
 */
 class student {
    string name;
    int rollNum;
    String course;
student(){
    
}

    
}
/**
 * Engeenering
 */
 class Engeenering extends student {

    
}
