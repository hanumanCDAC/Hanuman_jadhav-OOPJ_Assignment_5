import java.util.*;
class Q9{
	public static void main(String args[]){
		Set <String> Event=new HashSet<>();
		Event.add("Amit");
		Event.add("Rohan");
		Event.add("Amit");
		Event.add("Priya");
		System.out.println("Total unique Attendees: "+Event.size());
	}
}