// import College.student;// use with import keyword //user define package

// we can use this way to  import all package item 
// import College.*;
// import School.*;
// import College.*;
// import School.*;


public class use_packege {
    public static void main(String[] args) {
        College.student s1 = new College.student();
        s1.print();
        School.student s2=new School.student(); // we can use like this
        s2.print();
        
        
      
        
    }
    
}
