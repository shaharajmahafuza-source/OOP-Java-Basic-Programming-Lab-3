import java.util.Scanner;
public class decimaltooctal {
 public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input a decimal number:");
int decimal=input.nextInt();
System.out.println("The Octal number is:"+ Integer.toOctalString(decimal));
input.close();
}  
}   

