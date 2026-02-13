package notes;

public class VoidFunctionNoArg {


    public static void main(String[] args) {

        calculatePrice();


    }

    public static void  calculatePrice(){

        double cost = 1000;
        double revenue = 0.20;
        double price = cost/ (1-revenue);
        System.out.println("El precio del producto es: ");
    }




}
