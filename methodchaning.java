public class methodchaning {
    static String name="Dilshan";// Dynamic variable scope

    static void fun(){
        fun2();
            System.out.println("bye!");
    } 
    static void fun2(){
        fun3();
        System.out.println("good night!");

    }
    static void fun3(){
        fun4();
        System.out.println("genz_coder!");
    }
    static void fun4(){
        System.out.println("Hello!");
    }
    public static void main(String[] args) {
    String name="Dilshan";//local variable scope
    System.out.println("This is local scope: "+name);

        //chaning of function/method
    fun();
    }
    
}
