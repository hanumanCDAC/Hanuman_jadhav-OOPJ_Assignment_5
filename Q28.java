import java.util.*;
class Q28{
public static void main(String args[]){
Map <String ,List<String>>Department=new HashMap<>();
Department.put("HR",new ArrayList<>(Arrays.asList("Amit","Rohan")));
Department.put("IT",new ArrayList<>(Arrays.asList("Priya")));

System.out.print("Department Struructure:");
for(Map.Entry<String,List<String>> entry:Department.entrySet()){
System.out.println(entry.getKey()+":"+String.join(", ",entry.getValue()));
}
}
}

