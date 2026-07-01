import java.util.Scanner;
public class Main {
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
System.out.println("enter the username");
int username = sc.nextInt();
System.out.println("enter the password");
int password = sc.nextInt();


if(username==1234 && password==12345){
System.out.println("login sucess......");
}
else {
System.out.println("oppssss.......login denied..");
}
}
}