Task 1 : Calculate Simple Interest
import java.lang.*;
class CSI          //CSI = Calculate Simple Interest
{
   public static void main(String args[]){
      int p = 10000;
      int r = 500;
      int t = 3;
      int si = (p*r*t)/100;
      System.out.println("Principal = " + p);
      System.out.println("Rate = " + r);
      System.out.println("Time = " + t );
      System.out.println("Simple Interest = " + si ); 
}
}