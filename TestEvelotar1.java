package mahmod;

import java.util.Scanner;

public class TestEvelotar1 {
    public static void main(String[] args) {
       
        Evelotar arr[]=new Evelotar[4];
        fillArray(arr);
        printArray(arr);
    }
    public static void fillArray(Evelotar arr[]){
        Scanner input=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i]=new Evelotar();
            System.out.println("Entar Speed [F,S] : ");
            arr[i].setSpeed(input.next().charAt(0));
            System.out.println("Entar Flooer : ");
            arr[i].setFlooer(input.nextInt());
        }
    }
    public static void printArray (Evelotar arr[]){
        for(int i=0;i<arr.length;i++){
        if(arr[i].getSpeed() == 'F'){
            System.out.println(arr[i]);
        }
    }
    
    
    
    
    
}
}