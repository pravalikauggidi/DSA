import java.util.Scanner;
public class Main2{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
int empid;
String empname;
String empadd;
int empsal;
public Employee(int empid, String empadd, int empsal){
this.empid = empid;
this.empname = empname;
this.empadd = empadd;
this.empsal = empsal;
}
public Employee(){

}
public String toString(){
return "Employee(empid=" +empid+", empname=" +empname+",empadd=" +empadd+",empsal=" +empsal")
}
}
}