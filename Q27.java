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
return name+" :"+salary;
}
}
class Q27{
public static void main(String args[]){
List<Employee> employee=new ArrayList<>();
employee.add(new Employee("Amit",50000));
employee.add(new Employee("Priya",45000));
employee.add(new Employee("ROhan",600000));
employee.sort(Comparator.comparingDouble(emp->emp.salary));
System.out.println("Sorted by Salary: "+employee);
}
}