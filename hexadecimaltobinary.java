import java.util.Scanner;
public class hexadecimaltobinary {
public static void main(String[] args) {
Scanner input= new Scanner(System.in);
System.out.println("Input an Hexadecimal number:");
String hexadecimal = input.next();
int decimal = Integer.parseInt(hexadecimal, 16); 
System.out.println("The Binary value: "  + Integer.toBinaryString(decimal));
input.close();}       
}
