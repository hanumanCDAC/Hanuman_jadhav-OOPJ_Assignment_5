import java.util.*;
class student{
String name;
String grade;
student(String name,String grade){
this.name=name;
this.grade=grade;
}
@Override
public String toString(){
return name+ ":"+grade;
}
}
class Q29{
public static void main(String args[]){
Map <String,String> record=new HashMap<>();
student s1=new student("Amit","A");
student s2=new student("Priya","B");
record.put(s1.name,s1.grade);
record.put(s2.name,s2.grade);
System.out.println("Studnet Records:"+record);

}
}