import java.util.*;
class Q5{
public static void main(String args[]){
Queue <String> history=new LinkedList<>();
int MAX_SIZE=5;
history.add("Java");
history.add("Python");
history.add("C++");
history.add("DSA");
history.add("OOP");
history.add("Spring");
while(history.size()>MAX_SIZE){
history.poll();
}

System.out.println("Reacnt Searches :"+history);
}
}