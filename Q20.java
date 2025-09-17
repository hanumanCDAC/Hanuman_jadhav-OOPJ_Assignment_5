import java.util.*;
class Q20{
public static void main(String args[]){
List <Integer> roll =new ArrayList<>();
roll.add(101);
roll.add(102);
roll.add(103);
roll.add(104);
List<Integer> even=new ArrayList<>();
for(int num:roll){
if(num%2==0){
even.add(num);
}
}
System.out.println(even);
}
}