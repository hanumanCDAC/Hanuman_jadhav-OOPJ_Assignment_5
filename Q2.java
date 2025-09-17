import java.util.*;
class Q2{
public  static void main(String args[]){
Queue <String> lab=new LinkedList<>();
lab.add("Amit");
lab.add("Priya");
lab.add("Rohan");
String processed=lab.poll();

System.out.println("Queue:"+lab);

}
}