import java.util.Scanner;
public class decimaltohexadecimal {
 public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input a decimal number:");
int decimal=input.nextInt();
System.out.println("The Hexadecimal number is:"+ Integer.toHexString(decimal).toUpperCase());
input.close();
}  
}