import java.util.Scanner;
/**
 * This project will compute total cost of shares, commission cost and total
 * cost of all using data provided by the user.  
 * @author Monica Rubio
 * @version v1.1
 * @since September 13, 2025
 */

public class ProgChall15
{
    public static void main (String []args)
    {
        //Request user input of shares
        System.out.println ("Enter number of shares purchased:");
        
        double shares;
        double price; 
        double cost;
        double commission;
        double total;
        
        //Create scanner object to allow user input
        Scanner keyboard = new Scanner (System.in);            
        
        shares = keyboard.nextDouble();             

        System.out.println("Enter price per share:");
        price = keyboard.nextDouble(); 
        
        cost = shares * price;
        commission= cost * .02;
        total= cost + commission;
        
        System.out.println("Total cost of shares are: $" + cost);
        System.out.println("Commission cost is: $" + commission);
        System.out.println("Total cost is: $" + total);
        
    
    
    }
}