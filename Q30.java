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
return name+":"+grade;
}
}
class Q30{
public static void main(String args[]){
List<student> students=new ArrayList<>();
students.add(new student("Amit","A"));
students.add(new student("Priya","B"));
students.add(new student("Rohan","C"));
List<student> qualified=new ArrayList<>();
for(student s:students){
if(s.grade.equals("A")||s.grade.equals("B")){
qualified.add(s);
}
}
System.out.println("Qualified Student:"+qualified);
}
}