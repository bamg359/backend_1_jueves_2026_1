package notes;

public class ReturnFunctionNotArg {

    public static void main(String[] args) {

        double [] prices = new double[3];

        prices[0] = calculatePrice();
        System.out.println("El precio del producto es: " + prices[0]);



    }

    public static double calculatePrice(){

        double cost = 1000;
        double revenue = 0.20;
        double price = cost/ (1-revenue);

        return price;


    }







}
