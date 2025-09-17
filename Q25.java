import java.util.*;
class Q25{
public static void main(String args[]){
List <String> command=new ArrayList<>();
command.add("ls");
command.add("pwd");
command.add("cd..");
command.add("mkdir");
int limit=3;
if(command.size()>3){
List<String>recent=command.subList(Math.max(command.size()-limit,0),command.size());


System.out.println("recent Commands :"+recent);
}
}
}


