public class constructor {
     String car_name;
        int model;
        int car_no;
        Student(){
            System.out.println();
        }
    public   void car_body(String car_name,int model,int car_no){
        this.car_name=car_name;
        this.model=model;
        this.car_no=car_no;
}

    public void print(){
    System.out.println("Car name:"+car_name+" Car model:"+model+" Car No.:"+car_no);
}
}
class car{
       
    public static void main(String[] args) {
        oops  std1=new oops();
        std1.car_body("BMW",220,1000);
        std1.print();

    }
    
}
