import java.util.*;
class Q3{
public static void main(String args[]){
Collection <String> tasks=new ArrayList<>();
tasks.add("Study java");
tasks.add("Complete Assigmnet");
tasks.add("Exercise");
String Completed="Exercise";
tasks.remove(Completed);
System.out.println("Remaining Tasks: "+tasks);
}
}
