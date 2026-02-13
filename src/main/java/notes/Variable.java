package notes;

public class Variable {



    public static void main(String[] args) {
        byte points = 127;

        short shortPoints = points;

        shortPoints = 128;

        System.out.println(shortPoints);

        // Casting indirecto

        short bigNumber = 7300;

        byte byteNumber = (byte) bigNumber;

        byteNumber = 102;

        System.out.println(byteNumber);


        //Parsing


        String inputData = "19";
        int recivedData = Integer.parseInt(inputData);
        System.out.println(recivedData);

        float exitData= 4.6F;

        String showData = Float.toString(exitData);



    }


}
