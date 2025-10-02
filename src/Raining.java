import java.util.Scanner;

public class Raining {
    public static void main(String[] args) {
        String order;
        double order_price;
        double drink_price;
        double vat = 0.05;



        Scanner input = new Scanner(System.in);
        System.out.println("Hiii welcome to  kukies cuisine");
        System.out.println("What are you ordering today love");
        System.out.println("Type ok to display menu");
        order = input.nextLine();

        if (order.equalsIgnoreCase("ok")) {
            System.out.println("-----");
        } else {
            System.out.println("Wrong input");
            return;
        }


        System.out.println("Select from the menu today's option");
        System.out.println("1- Sandwich and soda \n 2- Gob3 \n 3- Banku and okro" +
                "\n 4-Fried yam and pork chops \n 5-Milo and bread");


        int menu = input.nextInt();

        switch (menu){
            case 1:
                order = "Sandwich and soda";
                break;

            case 2:
                order = "Gob3";
                break;

            case 3:
                order = "Banku and okro";
                break;

            case 4:
                order = "Fried yam and pork chops";
                break;

            case 5:
                order ="Milo and bread";
                break;


            default:
                order="Invalid input";
                break;

        }





    }
}
