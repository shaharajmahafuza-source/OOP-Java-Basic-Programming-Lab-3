import java.util.Scanner;
public class octaltobinary {
public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input an Octal number:");
String octal = input.next();          
int decimal = Integer.parseInt(octal, 8); 
System.out.println("The Binary value: "  + Integer.toBinaryString(decimal));
input.close(); }  
}    