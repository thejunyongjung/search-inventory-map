package com.pluralsight;
import java.util.HashMap;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Product> inventory = loadInventory();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.print("Enter product name: ");
            String name = input.nextLine().trim();

            Product p = inventory.get(name.toLowerCase());

            if (p == null) {
                System.out.println();
                System.out.println("Product " + name + " not found");
            } else {
                System.out.println();
                System.out.printf("We carry %s and the price is $%.2f%n", p.getName(), p.getPrice());
            }

            System.out.println();
            System.out.print("Do you want to search again? y/n: ");

            String answer = input.nextLine();
            switch (answer) {
                case "y":
                case "Y":
                    break;
                case "n":
                case "N":
                    System.out.println();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println();
                    System.out.println("invalid choice");
                    break;
            }
        }


    }
    public static HashMap<String, Product> loadInventory(){
        HashMap<String, Product> inventory = new HashMap<>();
        try (BufferedReader bufReader = new BufferedReader(new FileReader("inventory.csv"))) {
            String line;
            while((line = bufReader.readLine()) != null) {
                String[] tokens = line.split("\\|");
                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                float price = Float.parseFloat(tokens[2]);

                inventory.put(name.toLowerCase(), new Product(id, name, price));
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading inventory.csv");
            e.printStackTrace();
        }
        return inventory;
    }
}
