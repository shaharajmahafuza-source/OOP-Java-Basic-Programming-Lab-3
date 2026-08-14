import java.util.Scanner;
public class decimaltobinary {
public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input a decimal number:");
int decimal=input.nextInt();
System.out.println("The binary number is:"+ Integer.toBinaryString(decimal));
input.close();
}  
}
