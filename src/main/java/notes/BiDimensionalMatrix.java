package notes;

public class BiDimensionalMatrix {


    public static void main(String[] args) {


        int [][] prices = {{3500, 2000, 5000},
                            {8900, 6000, 2000}};

        System.out.println( prices[1][0]);
        prices[1][2]= 2300;

        System.out.println(prices[1][2]);

        for(int i= 0; i < prices.length; i++){

            for(int j =0; j < prices[i].length; j++){
                System.out.println("El precio del producto " + (j+1) + " en la categoria " +
                        (i+1) + " es: " + prices[i][j]);
            }
        }





    }


}
