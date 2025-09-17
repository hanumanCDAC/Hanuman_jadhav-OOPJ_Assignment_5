import java.util.*;
class Q13{
public static void main(String args[]){
Map <String ,Integer> Student=new LinkedHashMap<>();
Student.put("Amit",101);
Student.put("Priya",103);
Student.put("Rohan",102);	
Map<String ,Integer> SortedByKey=new TreeMap<>(Student);
System.out.println(Student);
System.out.println(SortedByKey);
}
}