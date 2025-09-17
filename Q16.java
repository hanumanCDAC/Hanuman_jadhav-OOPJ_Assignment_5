import java.util.*;
class Q16{
public static void main(String args[]){
	HashMap<String ,Integer> Grade=new HashMap<>();
	Grade.put("Amit",86);
	Grade.put("Priya",54);
	Grade.put("Rohan",87);
	int threshold=60;
Grade.entrySet().removeIf(entry -> entry.getValue() < threshold);
	System.out.println(Grade);
	

}
}