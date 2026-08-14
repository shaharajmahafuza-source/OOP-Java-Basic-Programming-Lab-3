import java.util.Scanner;
public class binarytodecimal {
public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input a binary number:");
String binary = input.next();  
int decimal = Integer.parseInt(binary, 2);          
System.out.println("The decimal number is:" + decimal); 
input.close();      
}
}
