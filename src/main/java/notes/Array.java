package notes;

import java.util.Scanner;

public class Array {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[]ages = new int[6];

        ages[0]= 23;
        ages[1]= 43;
        ages[2] = 34;
        ages[3]= 65;
        ages[4]= 10;
        ages[5]= 46;

        System.out.println(ages[5]);
        System.out.println(ages.length);

        for(int i =0; i < ages.length;i++){
            System.out.println(ages[i]);
        }


        float notes[] = new float[3];

        for(int i = 0; i < notes.length; i++){
            System.out.println("Ingrese la nota " + (i+1)+ ":");
            notes[i]= sc.nextFloat();
        }

        for(float note: notes){
            System.out.println("La nota es: " + note);
        }

    }
}
