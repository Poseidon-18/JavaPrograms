import java.util.Scanner;
public class compoundint {
    public static void main(String[]args){
        Scanner scanner= new Scanner(System.in);
        double principle;
        double rate;
        int years;
        int timescompounded;
        double amount;
        System.out.print("Enter the principal amount: ");
        principle=scanner.nextDouble();
        System.out.print("Enter the rate of interest: ");
        rate=scanner.nextDouble();
        System.out.print("Enter the number of years: ");
        years=scanner.nextInt();
        System.out.print("Enter the number of times the interest is compounded per year: ");
        timescompounded=scanner.nextInt();
        amount= principle * Math.pow((1 + (rate / 100) / timescompounded), timescompounded * years);
        System.out.printf("The amount after %d years is: %.2f", years,
    amount);
        scanner.close();
        

    }
    
}
