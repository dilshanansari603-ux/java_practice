public class recursion {
    static  void printnum(int n){
        if(n==0) return ; //base case ---> for stop recursion
        printnum(n-1); //recursive call
        System.out.println(n);
    }
    public static void main(String[] args) {
        // Recursion ---> if funtion call its self
        System.out.println("Recusion--->");
       printnum(10);
    }
    
}
