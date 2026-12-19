public class Encapsulation {
    public static void main(String[] args) {
        System.out.println("Let's learn about Oops concept ---> Oops is the real world things can stored  object and their data to class in programming is called Oops ");
        System.out.println("There are Four piller of Oops --->  (Encapsulation , Inheritance , Polymorphism , Abstraction)");
        System.out.println("       Encapsulation --->");
        System.out.println("            1 -> Both data & behavior should be together/encapsulated with an object");
        System.out.println("            2 -> We should not provide unrestricted access of data ");
        System.out.println("Type of Accesses Modifier --->  who can access to variable , class , method & constructor");
        System.out.println("    1 -> public");
        System.out.println("    2 -> default");
        System.out.println("    3 -> private");
        System.out.println("    4 -> protected");
        System.out.println("private -> This is the most restricted accesser,when any veriable is private then we can't access out of class");
        Bank_AC demo=new Bank_AC();
       
       demo.deposit(1000);
       demo.withdraw(200);
       demo.deposit(1200);
       demo.checkBalance();
        System.out.println("default -> A package group of similar class/interface together");
        System.out.println("protected -> This accesser access same package & inherited class(child class)then who aceess other package ");
        System.out.println("public -> This is the most unrestricted accesser,who can anyone access from anywhere");
        
        

    }
    }
    /**
     * InnerEncapsulation
     */
   class Bank_AC{
    private double balance;
    public void deposit(int amount){
        balance+=amount;
        System.out.println("Here!after deposit balance: "+balance);
    }

    public void withdraw(int amount){
        balance-=amount;
      System.out.println("Here! after withdraw balance: "+balance);
     }
     //   getters/setters
    public double checkBalance(){
        return balance;
    }
    }


