import java.util.*;
class Q1{
public static void main(String args[]){
Collection <String> roster=new ArrayList<>();
roster.add("Amit");
roster.add("Priya");
roster.add("Rohan");
System.out.println(roster);
roster.remove("Priya");
System.out.print("Students: ");
for(String students:roster){
System.out.print(students + ", ");
}
}
}