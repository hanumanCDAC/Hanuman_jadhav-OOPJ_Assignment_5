import java.util.*;
class Q19{
public static void main(String args[]){
Map<String,Integer>grades=new HashMap<>();
grades.put("Amit",98);
grades.put("Priya",89);
grades.put("Rahul",67);
Iterator<Map.Entry<String,Integer>>it=grades.entrySet().iterator();
System.out.println("grade report");
while(it.hasNext()){
Map.Entry<String,Integer>entry=it.next();
System.out.println(entry.getKey()+"->"+entry.getValue());
}
}
}