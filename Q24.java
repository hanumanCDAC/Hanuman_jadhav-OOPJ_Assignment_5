import java.util.*;
class Q24{
public static void main(String args[]){
Queue <String> job=new LinkedList<>();
job.add("Doc1");
job.add("Doc2");
job.add("Doc3");

String process=job.poll();
System.out.println("printing "+process+", Queue"+job);
}
}
