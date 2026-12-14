import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        System.out.println("let's learn Array!");
        System.out.println("----------------------------------------------------------");
        //1D array
        //array Declearetion
        // int arr[]={5,6,7,7};
        //DataType variable name [] = new Datatype[size];
        
        // int[] arr3=new int[7];
        // int [] arr4=new int[8];
        // int arr5[]=new int[]{1,2,3,4,5,6};
      
        //now array practice 
        // arr2[0]=10;
        // arr2[1]=20;
        // arr2[2]=30;
        // arr2[3]=40;
        // arr2[4]=50;
        // arr2[5]=60;
        // arr2[6]=70;
        //now give value with input from user 
         System.out.println("Enter size of array:");
        Scanner input= new Scanner(System.in);
        int size_arr=input.nextInt();
        input.close();
        int arr2[]=new int[size_arr];
       
         
        for(int i=0; i<arr2.length;i++){
           /*  also use default value with lot of indexing and with their value
            all datatype default value
            integer = 0
            floats = 0.0
            char = null character , unicode - '\u0000'
            boolean = false
            non-primitives = null */
            System.out.println("This is 1D array:"+arr2[i]);

           
        }
         //how to get max num in array
            int ar[]={7,3,9,4,5,3};
            int max=ar[0];
            int maxIndex=0;
            for(int i=1; i<ar.length;i++){
                if(ar[i]>max){
                    max=ar[i];
                    maxIndex=i;
                }
            }
          System.out.println("max "+max+" maxindex "+maxIndex);          
    }  
}