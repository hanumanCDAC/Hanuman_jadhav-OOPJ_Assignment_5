import java.util.*;
class Q22{
public static void main(String args[]){
Queue <String> ticket=new LinkedList<>();
ticket.add("Amit");
ticket.add("Priya");
ticket.add("Rohan");
System.out.println(ticket);
String serve=ticket.poll();

System.out.println("Serving: "+serve);
System.out.println(ticket);

}
}
