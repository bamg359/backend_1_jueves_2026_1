package notes;

public class VoidFunctionWithArgs {


    public static void main(String[] args) {

        double [] costs = {1000, 2000, 3000};
        double [] revenues = {0.20, 0.30, 0.40};

        double cost = costs[1];
        double revenue = revenues[1];

        calculatePrice(cost, revenue);
    }


    public static void calculatePrice(double cost, double revenue){

        double price = cost/ (1-revenue);

        double roundPrice = Math.round(price);

        System.out.println("El precio del producto es: " + roundPrice);

    }


}
