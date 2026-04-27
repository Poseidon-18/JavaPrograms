import java.util.Scanner;
public class shoppingcartyt {
    public static void  main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;
        
        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();  
        
        System.out.print("What is the price of the item?: ");
        price = scanner.nextDouble();
        
        System.out.print("How many " + item + "s would you like to buy?: ");  
        quantity = scanner.nextInt();
        
        total = price * quantity;
        System.out.println(total);  
        
        scanner.close();
    }
}