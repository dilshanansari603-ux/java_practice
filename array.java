public class array {
    public static void main(String[] args) {
        //1D array
       int arr[] = {1, 2, 3, 4, 5};
       for(int i=0; i<arr.length; i++){
        System.out.println(arr[i]);
    
       }
       //2D array
       int arr2[][] = {{1, 2, 3}, {4, 5, 6}};
         for(int i=0; i<arr2.length; i++){
            for(int j=0; j<arr2[i].length; j++){
                System.out.println(arr2[i]);

            }
         }
         
    }
}