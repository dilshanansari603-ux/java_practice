public class nestedClass {
    public static void main(String[] args) {
    Inner.Outer outer=new Inner.Outer(); 
    outer.fun();
    
    }
    
}
/*Type of NestedClasses --->
1. static nested class
2. inner class
3. local class
4. anonymous class
*/


class Inner{
    // static nested class
   static class Outer{
        void fun(){
            System.out.println("Hello world");
        }
    }
}