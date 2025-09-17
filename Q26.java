import java.util.*;
class Employee{
String name;
double salary;
Employee(String name,double salary){
this.name=name;
this.salary=salary;
}
@Override 
public String toString(){
return name+":" +salary;
}
}
class Q26{
public static void main(String args[]){

List <Employee> employee=new ArrayList<>();

employee.add(new Employee("Amit",500000));
employee.add(new Employee("Priya",6000000));
System.out.println("Employee list:"+employee);
}
}