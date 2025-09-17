import java.util.*;
class Q15{
public static void main(String args[]){
	HashMap<String ,Integer> Book=new HashMap<>();
	Book.put("Java",3);
	Book.put("Python",5);
	
	String borrowedBook="Java";
	if(Book.containsKey(borrowedBook)){
		int copies=Book.get(borrowedBook);
		if(copies>0){
			Book.put(borrowedBook,copies-1);
		}
	}
	
	System.out.println(Book);
	

}
}