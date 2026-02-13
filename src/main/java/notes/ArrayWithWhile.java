package notes;

public class ArrayWithWhile {

    public static void main(String[] args) {

        double salaries[]= {2000000, 1200000, 2200000, 6000000};

        int i = 0;

        while(i < salaries.length){
            System.out.println("El salario" + (i+1) + " es: " + salaries[i]);
            i++;
        }



    }
}
