
public class oops {
     String car_name;
        String model;
        int car_no;
    public   void car_body(String car_name,String model,int car_no){
        this.car_name=car_name;
        this.model=model;
        this.car_no=car_no;
}

    public   void print(){
    System.out.println("Car name:"+car_name+" Car model:"+model+" Car No.:"+car_no);
}
}
class car{
       
    public static void main(String[] args) {
        System.out.println("let's learn Oops in java --->");
        oops  std1=new oops(); // oops std1 ---> refrence variable stored in stack memory to  object heap memory address & new oops(); ---> store object in heap memory
        std1.car_body("BMW","M4",1000);
        std1.print();
        oops std2=new oops();
        std2.car_body("Thar" ,"2026", 1111);
        std2.print();

    }
    
}
