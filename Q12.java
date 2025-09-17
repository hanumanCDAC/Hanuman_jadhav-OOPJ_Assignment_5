import java.util.*;
class Q12{
public static void main(String args[]){
	HashMap<String ,Integer> Attendance=new HashMap<>();
	 Attendance.put("Priya",90);
	 Attendance.put("Rohan",78);
	 Attendance.put("Amit",85);
	 Map<String ,Integer>SortedByValue=new TreeMap<>(Attendance);
	 System.out.println(Attendance);
	 System.out.println(SortedByValue);
}
}
