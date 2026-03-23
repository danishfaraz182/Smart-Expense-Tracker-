import java.util.Scanner;

public class SmartExpenseTracker {

    static void AddExpense(Scanner sc, String object[], double amount[]) {
        for (int i = 0; i < object.length; i++) {
            System.out.println("Enter expense name:");
            object[i] = sc.nextLine();

            System.out.println("Enter amount:");
            amount[i] = sc.nextDouble();
            sc.nextLine();
        }
    }

    static double calculate(double amount[]) {
        double sum = 0;
        for (double a : amount) {
            sum += a;
        }
        return sum;
    }

    static void displayTotalCost(double totalexpense) {
        System.out.println("Total expense is: " + totalexpense);
    }

    static void view_expenses(String object[], double amount[]) {
        System.out.println("Expenses:");
        for (int i = 0; i < object.length; i++) {
            System.out.println(object[i] + " : " + amount[i]);
        }
    }

    static void highest_expense(String object[], double amount[]) {
        double max = amount[0];
        String maxObject = object[0];

        for (int i = 1; i < amount.length; i++) {
            if (amount[i] > max) {
                max = amount[i];
                maxObject = object[i];
            }
        }

        System.out.println("Highest expense: " + maxObject + " = " + max);
    }

    static void searchExpense(Scanner sc, String obj[], double amount[]) {
        sc.nextLine();
        System.out.println("Enter expense to search:");
        String searchobj = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < obj.length; i++) {
            if (obj[i].equalsIgnoreCase(searchobj)) {
                System.out.println(obj[i] + " : " + amount[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No such expense exists");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String expenseobject[] = null;
        double expenseamount[] = null;

        int choice;

        do {
            System.out.println("\n---- Smart Expense Tracker ----");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Highest Expense");
            System.out.println("5. Search Expense");
            System.out.println("6. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter number of expenses:");
                    int n = sc.nextInt();
                    sc.nextLine();

                    expenseobject = new String[n];
                    expenseamount = new double[n];

                    AddExpense(sc, expenseobject, expenseamount);
                    break;

                case 2:
                    if (expenseobject != null)
                        view_expenses(expenseobject, expenseamount);
                    else
                        System.out.println("No data available!");
                    break;

                case 3:
                    if (expenseamount != null)
                        displayTotalCost(calculate(expenseamount));
                    else
                        System.out.println("No data available!");
                    break;

                case 4:
                    if (expenseamount != null)
                        highest_expense(expenseobject, expenseamount);
                    else
                        System.out.println("No data available!");
                    break;

                case 5:
                    if (expenseobject != null)
                        searchExpense(sc, expenseobject, expenseamount);
                    else
                        System.out.println("No data available!");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
