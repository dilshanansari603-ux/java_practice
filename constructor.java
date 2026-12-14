public class constructor {

    public static void main(String[] args) {
    student std1=new student();
    std1.info("Dilshan Ansari", 101, "B.C.A(A.I)", "JNCU");
    std1.attedence();
    std1.print();


        
    }
}
class student {
    String name;
    int rollNum;
    String course;
    String college;


    

void attedence(){//behaviour
    System.out.println(name+"Attend class today!");
}
 void info(String name,int rollNum,String course,String college){
    this.name=name;
    this.rollNum=rollNum;
    this.course=course;
    this.college=college;



}
void print(){
    System.out.println("Student name: "+name+" | Roll_No.: "+rollNum+" | Course: "+course+" | College/University: "+college);
}
}
