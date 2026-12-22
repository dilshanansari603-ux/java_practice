public class constructor {

    public static void main(String[] args) {
    System.out.println("Let's learn Constructor: --->");
    student std1=new student("Dilshan Ansari ",101,"B.C.A");
    
    
    // std1.info("Dilshan Ansari ", 101, "B.C.A(A.I)", "JNCU");
    
   
    std1.attedence();
    std1.print();
   

    System.out.println("-----------------------------------------------------------------------------------------------------");
    // int a=10;// local variable --->  have no default value
    System.out.println("Rule of Constructor: --->");
    
    System.out.println("1 -> same name as class ");
    System.out.println("2 -> not return type ");
    System.out.println("3 -> not even void ");
    System.out.println("4 -> Automatically called during object creation");
    System.out.println("5 -> used to initialze an object ");
    System.out.println("6 -> It can also be overloaded");
    System.out.println("-----------------------------------------------------------------------------------------------------");
    System.out.println("Parameterized constructor: ---> ");
    System.out.println("  Constructor chaning --->");
    student std2=new student("Surya ",103,"B.C.A");
    // std2.info("Sanjeev ", 102, null, null);
    std2.attedence();
    std2.print();
    student std3 =new student("Ashish ",45);
    std3.attedence();
    std3.print();
    System.out.println("-----------------------------------------------------------------------------------------------------");
    student std4=new student("Rohit ",104,"B.A","T.D. Inter College");
    std4.attedence();
    std4.print();


    //      all datatype default value
    //         integer = 0
    //         floats = 0.0
    //         char = null character , unicode - '\u0000'
    //         boolean = false

        
    }
}
class student {
    String name; // instance variable  ---> have default value
    int rollNum;
    String course;
     String college;
    // coustructor overloading
  student(){
 
    }
  student(String name){
    this(name,0,null,null);
  }
  student(String name,int rollNum){
    this(name,rollNum,null,null);
  }
  student(String name,int rollNum,String course){
    this(name,rollNum,course,null);

  }
   student( String name,int rollNum,String course,String college){ //constructor creation ---> give value when default value not defined 
        this.name=name; // This keyword ---> Hold refrence of current object
        this.rollNum=rollNum;
        this.course=course;
        this.college=college;
        
    }
  
    

void attedence(){//behaviour
    System.out.println(name+"Attend class today!");
}
//  void info(String name,int rollNum,String course,String college){
//     this.name=name;
//     this.rollNum=rollNum;
//     this.course=course;
//     this.college=college;




void print(){
    System.out.println("Student name: "+name+" | Roll_No.: "+rollNum+" | Course: "+course+" | College/University: "+college);
}
}
