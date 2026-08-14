import java.util.Scanner;
public class hexadecimaltooctal {
public static void main(String[] args) {    
Scanner input= new Scanner(System.in);
System.out.println("Input an Hexadecimal number:");
String hexadecimal = input.next();
int decimal = Integer.parseInt(hexadecimal, 16);          
System.out.println("The Octal Value:" + Integer.toOctalString(decimal)); 
input.close();      
}
}    
