import java.util.*;
class Q4{
public static void main(String args[]){
List <String> grocery=new ArrayList<>();
grocery.add("Milk");
grocery.add("Eggs");
grocery.add("Bread");

String purchased="Milk";
grocery.remove(purchased);
System.out.println("Items to buy :"+String.join(", ",grocery));
}
}