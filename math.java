public class math {
    public static void main(String[] args) {
       System.out.print("maximum in java--->");
        System.out.println(Math.max(7,84));
        System.out.println("---------------------------------------------------");
System.out.print("minimum in java--->");
System.out.println(Math.min(43,56));
System.out.println("---------------------------------------------------");
System.out.print("squareroot in java--->");
System.out.println(Math.sqrt(25));
System.out.println("---------------------------------------------------");
System.out.println("Power(square in java--->");
System.out.println(Math.pow(5,2));
System.out.println("---------------------------------------------------");
System.out.println("Absolute(positive) value in java--->");        
System.out.println(Math.abs(-25));
System.out.println("---------------------------------------------------");
System.out.println("Rounding method in java--->");
System.out.println("Math.round(x)-> round to the nearest integer");
System.out.println(Math.round(5.06f));
System.out.println(Math.round(5.76));

System.out.println("Math.ceil(y)-> rounds up( return the smallest integer greater than or equal to y");
System.out.println(Math.ceil(4.45));

System.out.println("Math.floor(z)-> rounds down( return the smallest integer less than or equal to z");
System.out.println(Math.floor(7.9));
System.out.println("---------------------------------------------------");
System.out.println("Random Number in java--->");
System.out.println(Math.random());//if you want random number 0 to 100 then you must to use formula
System.out.println("Random Number formula:->");
int ran_num=(int)(Math.random()*100);
System.out.println(ran_num);

    }
    
}
