import java.util.*;
class Q18{
public static void main(String args[]){
List <String> Morning=new ArrayList<>();
Morning.add("Amit");
Morning.add("Priya");

List<String> Evening=new ArrayList<>();
Evening.add("Rohan");
Evening.add("Priya");
Set<String>combined=new  LinkedHashSet<>();
combined.addAll(Morning);
combined.addAll(Evening);
System.out.println(combined);

}
}