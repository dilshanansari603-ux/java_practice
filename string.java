public class string {
    public static void main(String[] args) {
        //Concatination
        String name="Dilshan";
        String last_name="Ansari";
        System.out.println("String-->");
        
        System.out.println("Hello!"+","+name+last_name);
        System.out.println("-------------------------------------------------------------------");
        System.out.println("We can also use concatination----> concat()");
        System.out.println(name.concat(last_name));
 System.out.println("-------------------------------------------------------------------");
        System.out.println("Finding a Character in string ---> count index with space & special charecter");
 //Finding a Character in string ---> count index with space & special charecter.
        String exm="Hii! I am Dilshan Ansari,study in B.C.A(A.I)";
        System.out.println(exm.indexOf("I"));
        System.out.println(exm.charAt(3));
    System.out.println("-------------------------------------------------------------------");
//String equals
System.out.println("String equals--->");
String a="This is pen";
String b="This is pen";
System.out.println(a.equals(b));
 System.out.println("-------------------------------------------------------------------");
//Removing whitespacing
System.out.println("Removing Whitespacing--->");
String me="   Dilshan   ";
System.out.println("Before: ["+me+"]");
System.out.println("After: ["+me.trim()+"]");
System.out.println("-------------------------------------------------------------------");
// insert(position, text) inserts text at a position
// replace(start, end, text) replaces the characters from start to end
// delete(start, end) removes the characters from start to end
System.out.println("StringBuilder--->");
StringBuilder u=new StringBuilder("Dilshan Ansari B.C.A");
u.insert(7," study");//insert
u.replace(21,27," B.B.A");//replace
//u.reverse();//reverse
System.out.println(u);




    }
    
}
