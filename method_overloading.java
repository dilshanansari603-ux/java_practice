public class method_overloading {
    static int sum(int a,int b){
        return (a+b);
    }
    static int sum(int a,int b,int c){
        return (a+b+c);
    }
    static int sum(double a,double b){
        return (int)(a+b);
    }
    static void greet(String name ,int age){
        System.out.println("Hii "+name+" your age is "+age);

    }
     static void greet(int age ,String name){
        System.out.println("Hii "+name+" your age is "+age);

    }
    public static void main(String[] args) {
        int add=sum(45,45);
        System.out.println(add);
    //method overloading ---> hm do mathod ka naam same rakh sakte hai pr dono ka kaam ek jaisa aur parameter alag hona chaiye
        int add2=sum(45,45,45);
        System.out.println(add2);
        int add3=sum(56.87887,38.877);
        System.out.println(add3);
         greet(22, "Dilshan");
         greet("Re***a", 22);
       

    }
    
}
