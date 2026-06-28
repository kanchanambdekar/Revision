package revision;

import java.util.ArrayList;
import java.util.Scanner;

public class Product2{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n========== PRODUCT INVENTORY ==========");
            System.out.println("1. Add Product");
            System.out.println("2. Display Inventory");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Update Quantity");
            System.out.println("5. Find Most Expensive Product");
            System.out.println("6. Calculate Total Inventory Value");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price : ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity : ");
                    int qty = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Category : ");
                    String category = sc.nextLine();

                    Product p = new Product(id, name, price, qty, category);

                    list.add(p);

                    System.out.println("Product Added Successfully.");
                    break;

                case 2:

                    if (list.isEmpty()) {
                        System.out.println("Inventory is Empty.");
                    } else {

                        for (Product product : list) {
                            System.out.println(product);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Product ID : ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Product product : list) {

                        if (product.getId() == searchId) {

                            System.out.println(product);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID : ");
                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for (Product product : list) {

                        if (product.getId() == updateId) {

                            System.out.print("Enter New Quantity : ");
                            int newQty = sc.nextInt();

                            product.setQuantity(newQty);

                            System.out.println("Quantity Updated.");

                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Product Not Found.");
                    }

                    break;

                case 5:

                    if (list.isEmpty()) {

                        System.out.println("Inventory is Empty.");

                    } else {

                        Product max = list.get(0);

                        for (Product product : list) {

                            if (product.getPrice() > max.getPrice()) {
                                max = product;
                            }
                        }

                        System.out.println("Most Expensive Product");
                        System.out.println(max);
                    }

                    break;

                case 6:

                    double total = 0;

                    for (Product product : list) {

                        total = total + (product.getPrice() * product.getQuantity());

                    }

                    System.out.println("Total Inventory Value = " + total);

                    break;

                case 7:

                    System.out.println("Thank You...");
                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 7);

        sc.close();

    }

}