import java.util.Scanner;
public class octaltohexadecimal {
public static void main(String[] args) {
Scanner input=new Scanner(System.in) ;
System.out.println("Input an Octal number:");
String octal=input.next();
int decimal = Integer.parseInt(octal, 8); 
System.out.println("The Hexadecimal Value is:" +Integer.toHexString(decimal).toUpperCase());
input.close();
}    
}
