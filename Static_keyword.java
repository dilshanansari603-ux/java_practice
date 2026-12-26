public class Static_keyword {
    public static void main(String[] args){
        //static keyword use for access without class object       ..
        // Static method 
        System.out.println("Let's learn rule of static method --->");
        System.out.println("       1 -> one satic method can call only other static method ");
        System.out.println("       2 -> static method can only access static variable");
        System.out.println("       3 -> don't have access to this keyword");
        
        
        demo s1 = new demo();
        demo s2=new demo("Dilshan");
        demo s3=new demo("Sanjeev",102);
        demo s4=new demo("Rohit",103);
        System.out.println("Name: "+s1.name+" | RollNo.: "+s1.rollNum+" | college: "+demo.college+" Address: "+demo.add);
         System.out.println("Name: "+s2.name+" | RollNo.: "+s2.rollNum+" | college: "+demo.college+" Address: "+demo.add);
          System.out.println("Name: "+s3.name+" | RollNo.: "+s3.rollNum+" | college: "+demo.college+" Address: "+demo.add);
           System.out.println("Name: "+s4.name+" | RollNo.: "+s4.rollNum+" | college: "+demo.college+" Address: "+demo.add);
       
    }
    }


    /**
     * demo
     */
 class demo {
    
                
                    String name;
                    int rollNum;
                    static String college;
                   static String add;
                demo(){

                }
                demo(String name){
                    this(name,0,null,null);
                }
                demo(String name,int rollNum){
                    this(name,rollNum,null,null);
                }
                demo(String name,int rollNum,String college){
                    this(name,rollNum,null,null);
                }
                demo(String name,int rollNum,String college,String add){
                    this.name=name;
                    this.rollNum=rollNum;
                    
                    
}
static { ///Initialize static veriable
    college="Jananyak Chandrashekhar University | ";
    add="Ballia";
}
}

