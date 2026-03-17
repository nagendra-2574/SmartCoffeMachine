package org.example;

/**
 * Hello world!
 *
 */
public class App 
{


    public static void main(String[] args) {
        // 1. DATA TYPES (The Variables)
        String coffeeType = "Caramel Macchiato";
        int stockQuantity = 1;
        double price = 4.99;
        double discount = 0.50;
        boolean isMachineReady = true;

        // 2. LOGIC (The If-Else Statement)

        System.out.println("--- Welcome to Java Cafe ---");
        if (stockQuantity < 2) {
            System.out.println("warning");
        }
        if(isMachineReady && stockQuantity > 0) {
            discount=stockQuantity*discount;
            double totalPrice=stockQuantity*price;
            double payableAmount=totalPrice-discount;
            System.out.println("Preparing your: " + coffeeType + "...");
            System.out.println("total cost for coffee:" +totalPrice);
            System.out.println("discount per all cups:"+discount);
            System.out.println("Total Cost: $" + payableAmount);
            //stockQuantity--; // Reduce stock by 1
        }
        else {
            System.out.println("Sorry, we are out of service.");
        }

       // System.out.println("Remaining Cups: " + stockQuantity);
    }


}
