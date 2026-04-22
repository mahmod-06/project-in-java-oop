package mahmod;
public class Evelotar {
private int Flooer;
private char Speed;

    public Evelotar() {
    }

    public Evelotar(int Flooer, char speed) {
        this.Flooer = Flooer;
        this.Speed = speed;
    }

    public int getFlooer() {
        return Flooer;
    }

    public char getSpeed() {
        
        return Speed;
    }

    public void setFlooer(int Flooer) {
        if(Flooer >=1 && Flooer <= 20){
        
        this.Flooer = Flooer;
    }
        else{
            System.out.println("invaled value");
        }
    }
    public void setSpeed(char speed) {
     if(speed == 'F' || speed == 'S'){
        this.Speed = speed;
    }
     else{
         System.out.println("invaled value");
     }
    }
    @Override
    public String toString() {
        return "Evelotar{" + "Flooer=" + Flooer + ", speed=" + Speed + '}';
    }
    public double getSpeedcost(){
        if(this.Speed == 'F'){
    return 3000.0;}
        else{
            return 1500.0;
        }        
    }
    public double getFlooercost(){
        if(Flooer >=1 || Flooer<=20){
    return 3000.0;}
        else{
            return 1500.0;}
        
        }
    public double gettotalcost(){
     return getSpeedcost()+getFlooercost();
    
            }   
}

