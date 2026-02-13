package notes;

public class ReturnFunctionWithArgs {

    public static void main(String[] args) {


        double [] costs = {1000, 2000, 3000};
        double [] revenues = {0.20, 0.30, 0.40};
        double [] prices = new double[3];

        double cost = costs[0];
        double revenue = revenues[0];

        prices[0] = calculatePrice(cost,revenue);

        System.out.println("El precio del producto es: " + prices[0]);



    }


    public static double calculatePrice(double cost, double revenue){

        double price = cost/(1- revenue);

        return price;

    }



}
