interface Landvehicle {
void driveOnLand();

}
interface Watervehicle{
void driveOnWater();
}
class AmphibiousVehicle implements Landvehicle ,Watervehicle{
String name;
AmphibiousVehicle(String name){
this.name=name;
}
@Override
public void driveOnLand(){
System.out.println(name+"--> "+"Driving on Land");
}
@Override
public void driveOnWater(){
System.out.println(name+"--> "+"Driving on Water");
}
}
class Sample{
public static void main(String args[]){
AmphibiousVehicle a1=new AmphibiousVehicle("Hydrocar");
a1.driveOnLand();
a1.driveOnWater();
}
}