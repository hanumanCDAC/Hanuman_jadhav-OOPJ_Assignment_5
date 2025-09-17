import java.util.*;
class Q21{
public static void main(String args[]){
Stack <String> text=new Stack<>();
text.push("Type A");
text.push("Type B");
text.push("Delete");
System.out.println(text);
text.pop();
System.out.println(text);
}
}