import java.util.*;

class Customer {
    int id;
    String name;
    int units;
    double bill;

    Customer(int id, String name, int units) {
        this.id = id;
        this.name = name;
        this.units = units;
        this.bill = calculateBill(units);
    }

    double calculateBill(int units) {
        double amount = 0;

        if (units <= 100) {
            amount = units * 1.5;
        } else if (units <= 300) {
            amount = (100 * 1.5) + (units - 100) * 2.5;
        } else {
            amount = (100 * 1.5) + (200 * 2.5) + (units - 300) * 4;
        }

        return amount;
    }

    void display() {
        System.out.println("\nCustomer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: ₹" + bill);
    }
}

public class ElectricityManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n1. Add Customer");
            System.out.println("2. Display All Bills");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Units Consumed: ");
                    int units = sc.nextInt();

                    customers.add(new Customer(id, name, units));
                    System.out.println("Customer added successfully!");
                    break;

                case 2:
                    if (customers.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (Customer c : customers) {
                            c.display();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}