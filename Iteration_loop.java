public class Iteration_loop {
    public static void main(String[] args) {
        //loops---> while loop,do-while loop,for loop
        //while loop ->
        int i=1;
        while (i<=10) {
            System.out.println(i);
            i++;
            
        }
        //do-while loop ->
        int a=1;
        do{
            System.out.println(a);
            a++;
        }while(a<=10);
    //for loop ->
    int tabel=2;
    for(int c=1; c<=10; c++){
        System.out.println("Table of 2->"+tabel*c);
    }
//Break & Continue ---->
System.out.println("Break & Continue --->");
System.out.println("Break->");
int[] num={3,43,5,-3,0,7,8,9};
for(int n:num){
        if(n<0){
            continue;//skip the here digit
        }
            if(n==0){
                break;//all digit are terminated after this digit
            }
            System.out.println(n);
}
   
    
    
    }
    
        }
    







    

