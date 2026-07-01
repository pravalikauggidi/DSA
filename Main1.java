import java.util.Scanner;
public class Main1 {
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
String name[] = {"Keerthi","pravalika","latha"};
{
System.out.println(name[0]); 
System.out.println(name[1]); 
System.out.println(name[2]);
System.out.println("................................");
for(int i=0;i<3;i++){
System.out.println(name[i]+" "); 
}
System.out.println("..................................");
for(int i=0;i<name.length;i++){
System.out.println(name[i]+" ");
}
System.out.println("........................................");
for(int i = name.length-1;i>=0;i--){
System.out.println(name[i]+" ");
}
}
}

