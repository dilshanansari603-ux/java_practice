public class autoboxing_unboxing {
    public static void main(String[] args) {
        // this is use of wrapper class in autoboxing & unboxing 
    // Autoboxing
   //Assigment
    int x=10;
    Integer y=x;// this is Autoboxing , change primitive data type into wrapper class automatically
    System.out.println(y);//Unboxing
    //internely java compiler change as like --
    // Integer y=new Integer(x); this is old java method 
    // Integer y=Integer.valueof(x); this is modern java method , valueof() is static with parameter

    //Unboxing
    Integer a=50; //autoboxing
    int b=a; //unboxing //this is unboxing,change wrapper class into primitive data type by compiler
    System.out.println(b);
    // internaly java compiler change as like --
    // int b= a.intvalue(); intvalue()not static without parameter

    /*
    when apply autoboxing & unboxing automatically --->
     -> assignment
     -> arithmetic operation
     -> method calls
    */
   
     //arithmetic 
   Integer s1=87;//boxing
   Integer s2=76;//boxing
   int sum= s1+s2;//unboxing
   System.out.println(sum);
   
   //method call
     int num=70;
     printInteger(60);
     printInteger(num);
    
     // == operator use for check equality of refrenceses 
    Integer t=80; // -128 to 127 values ger true , because this value stored caching (pehle se exisit krta hai isiliye jab bhi hm iske range me value dete hai to output false aata hai)
    Integer g=80;
    System.out.println(t==g);
    Integer r=200;
    Integer l=200;
    System.out.println(r==l);// this is false because r,l store its heap allocation address so,address is deffrent 
    
    // solution
    System.out.println(r.intValue()==l.intValue());
    // other method to check equality with wrapper class 
    // equals method to check equality of values
    System.out.println(r.equals(l));

    }
   static void printInteger(Integer nm){
    System.out.println(nm);
   }
}
