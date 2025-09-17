import java.util.*;
class registration implements Comparable<registration>{
int roll;
String name;
String department;
double cgpa;
registration(int roll,String name,String department,double cgpa){
this.roll=roll;
this.name=name;
this.department=department;
this.cgpa=cgpa;
}
@Override
public String toString(){
return name;
}
@Override
public int compareTo(registration other){
return Double.compare(other.cgpa,this.cgpa);
}
}
/*class sortingStudent implements Comparator<registration>{
	@Override
	public int compare(registration r1,registration r2){
		return r1.name().compareTo(r2.name());
	}
}*/
class Project{
public static void main(String args[]){
List<registration>Order=new ArrayList<>();
Order.add(new registration(101,"Amit","CS",8.6));
Order.add(new registration(104,"Priya","MAth",8.9));
Order.add(new registration(103,"Rohan","CS",7.2));
Order.add(new registration(105,"Sneha","Physics",4.5));

System.out.println("registration order:");
for(registration r: Order){
	System.out.println(r.name);
}

Collections.sort(Order,Collections.reverseOrder());
for(registration r: Order){
	
System.out.println(r.name +", "+r.cgpa);
}
Set <String> uniqname=new HashSet<>();

for(registration r:Order){
	uniqname.add(r.name);
	
}
System.out.println( uniqname+", "+uniqname.size());

Set<registration> rollNo=new TreeSet<>(Comparator.comparingInt(r->r.roll));
rollNo.addAll(Order);
for(registration r:rollNo){
	System.out.println(r.roll);
}
Iterator registration=Order.it
/*System.out.println("Regstration Order: "+Order);
System.out.println("_____________________________________________");
List<registration >merit=new ArrayList<>(Order);
Collections.sort(merit);
System.out.print("Merit list :");
for(registration r:Order){

System.out.print(r.name+" ("+r.cgpa+" ),");


}
System.out.println("_____________________________________________");
List<registration>alphabetical=new ArrayList<>(Order);
alphabetical.sort(Comparator.comparing(r->r.name));
System.out.print("Alphabetical: ");
for(registration r:alphabetical){
System.out.print(r.name+",");
}
System.out.println("_____________________________________________");
Map<String, List<registration>> departmentMap = new HashMap<>();
        for (registration r : Order) {
            departmentMap.putIfAbsent(r.department, new ArrayList<>());
            departmentMap.get(r.department).add(r);
        }

        System.out.println("Department Structure:");
        for (Map.Entry<String, List<registration>> entry : departmentMap.entrySet()) {
            System.out.print(entry.getKey() + ": ");
            for (registration r : entry.getValue()) {
                System.out.print(r.name + " ");
            }
            System.out.println();
}
System.out.println("_____________________________________________");
Set<String>uniqname=new HashSet<>();
for( registration r:Order){
uniqname.add(r.name);
}
System.out.println(uniqname);
System.out.println(uniqname.size());
System.out.println("_____________________________________________");

0-
Set<registration> rollNo=new TreeSet<>(Comparator.comparingInt(r->r.roll));
rollNo.addAll(Order);
for(registration r:rollNo){
System.out.println(r.roll+", "+r.name);

}
System.out.println("_____________________________________________");
Stack<registration> Recent=new Stack<>();
for(registration r:Order){
Recent.push(r);
}
System.out.println(Recent);
Recent.pop();
System.out.println(Recent);

System.out.println("_____________________________________________");

Queue <registration> Process=new LinkedList<>();
for(registration r:Order){
Process.add(r);
}
System.out.println(Process);
Process.poll();
System.out.println(Process);
*/

}
}