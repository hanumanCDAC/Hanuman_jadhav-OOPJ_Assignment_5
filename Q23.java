import java.util.*;
class Q23{
public static void main(String args[]){
Stack <String> history=new Stack<>();
history.push("Google");
history.push("You Tube");
history.push("GFG");
String Action=history.pop();
System.out.println(history);
}
}