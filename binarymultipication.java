import java.util.Scanner;
public class binarymultipication {
public static void main(String[] args) { 
Scanner input = new Scanner(System.in);
 System.out.print("Input first binary number: "); 
String b1 = input.next(); 
System.out.print("Input second binary number: "); 
String b2 = input.next(); 
int n1 = Integer.parseInt(b1, 2); 
int n2 = Integer.parseInt(b2, 2);         
System.out.println("Binary addition:" + Integer.toBinaryString(n1*n2)); 
input.close(); 
} 
}       