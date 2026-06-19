import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
     Scanner scanner = new Scanner(System.in);
     
     System.out.println("Enter your Monthly Income: ");
     double income = scanner.nextDouble();

     System.out.println("Enter your Rent Amount: ");
     double rent = scanner.nextDouble();

     System.out.println("Enter your Grocerires Expenses: ");
     double groceries = scanner.nextDouble();

     System.out.println("Enter your Internet Expenses: ");
     double internet = scanner.nextDouble();

     System.out.println("Enter your Entertainment Expenses: ");
     double entertainment = scanner.nextDouble();

     System.out.println("Enter your Transport Expenses: ");
     double transport = scanner.nextDouble();

     double totalExpenses = rent + groceries + internet + transport + entertainment;
     System.out.printf("Your Total Expenses is: $%.2f", totalExpenses);

     double remainingValue = income - totalExpenses;

     System.out.println("\n\n***************** TOTAL EXPENSES *****************\n");

     System.out.printf("\nYour Rent Amount is: $%.2f", rent);
     System.out.printf("\nYour Groceries Expenses: $%.2f", groceries);
     System.out.printf("\nYour Internet Expenses: $%.2f", internet);
     System.out.printf("\nYour Transport Expenses: $%.2f", transport);
     System.out.printf("\nYour Entertainment Expenses: $%.2f", entertainment);

     System.out.printf("\n\nYour Total income is: $%.2f", income);
     System.out.printf("\nYour Total Expenses is: $%.2f", totalExpenses);
     System.out.printf("\nYour Remaining Balance is: $%.2f", remainingValue);

     if (totalExpenses < income) {
        System.out.println("***Congratulations***\n");
        System.out.println("\n\nYou controled your expenses this month ");
     } else {
        System.out.println("***WARNING***\n");
        System.out.println("YOU SPENT TO MUCH THIS MONTH");
     }

     System.out.println("\n\n**************************************************\n");

     scanner.close();

    }
}
