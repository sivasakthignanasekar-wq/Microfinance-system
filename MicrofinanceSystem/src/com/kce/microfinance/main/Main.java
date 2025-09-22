package com.kce.microfinance.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.kce.microfinance.customer.*;
import com.kce.microfinance.customer.Loan;
import com.kce.microfinance.customer.LoanProduct;
import com.kce.microfinance.repayment.*;

public class Main {
    public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	    List<Customer> customers = new ArrayList<>();
	    List<LoanProduct> products = new ArrayList<>();
	    List<Loan> loans = new ArrayList<>();

	    int choice = 0;
	    int loanCounter = 1;

	    do {
	        System.out.println(" Microfinance System ");
	        System.out.println("1. Add Customer");
	        System.out.println("2. Add Loan Product");
	        System.out.println("3. Approve Loan");
	        System.out.println("4. Disburse Loan");
	        System.out.println("5. Make Payments / Show Schedule");
	        System.out.println("6. Exit");
	        System.out.print("Enter choice: ");
	        choice = sc.nextInt();
	        sc.nextLine();

	        switch (choice) {
	            case 1:
	                System.out.print("Enter Customer ID: ");
	                String cid = sc.nextLine();
	                System.out.print("Enter Name: ");
	                String cname = sc.nextLine();
	                System.out.print("Enter Age: ");
	                int age = sc.nextInt(); sc.nextLine();
	                Customer c = new Customer(cid, cname, age);
	                if (c.isEligible()) {
	                    customers.add(c);
	                    System.out.println("Customer added!");
	                } else {
	                    System.out.println("Customer not eligible.");
	                }
	                break;

	            case 2:
	                System.out.print("Enter Product ID: ");
	                String pid = sc.nextLine();
	                System.out.print("Enter Product Name: ");
	                String pname = sc.nextLine();
	                System.out.print("Enter Interest Rate (%): ");
	                double rate = sc.nextDouble();
	                System.out.print("Enter Max Amount: ");
	                double max = sc.nextDouble();
	                System.out.print("Enter Tenure (months): ");
	                int tenure = sc.nextInt(); sc.nextLine();
	                products.add(new LoanProduct(pid, pname, rate, max, tenure));
	                System.out.println("Loan product added!");
	                break;

	            case 3:
	                if (customers.isEmpty() || products.isEmpty()) {
	                    System.out.println("Add customers and products first.");
	                    break;
	                }
	                System.out.println(" Customers ");
	                for (Customer cu : customers) System.out.println(cu);
	                System.out.print("Enter Customer ID: ");
	                String selCid = sc.nextLine();
	                Customer selCustomer = null;
	                for (Customer cu : customers) if (cu.getId().equals(selCid)) selCustomer = cu;
	                if (selCustomer == null) { System.out.println("Customer not found."); break; }

	                System.out.println(" Products ");
	                for (LoanProduct p : products) System.out.println(p);
	                System.out.print("Enter Product ID: ");
	                String selPid = sc.nextLine();
	                LoanProduct selProduct = null;
	                for (LoanProduct p : products) if (p.getId().equals(selPid)) selProduct = p;
	                if (selProduct == null) { System.out.println("Product not found."); break; }

	                System.out.print("Enter Loan Amount: ");
	                double loanAmt = sc.nextDouble(); sc.nextLine();
	                if (loanAmt > selProduct.getMaxAmount()) { System.out.println("Amount exceeds max."); break; }

	                Loan loan = new Loan(String.valueOf(loanCounter++), selCustomer, selProduct, loanAmt);
	                loans.add(loan);
	                System.out.println("Loan approved! (Loan ID: " + loan.getId() + ")");
	                break;

	            case 4:
	                if (loans.isEmpty()) { System.out.println("No loans to disburse."); break; }
	                System.out.println(" Loans ");
	                for (Loan l : loans) System.out.println(l.getId() + "  " + l.getCustomer().getName() + " | Status: " + l.getStatus());
	                System.out.print("Enter Loan ID to disburse: ");
	                String lId = sc.nextLine();
	                Loan loanDisburse = null;
	                for (Loan l : loans) if (l.getId().equals(lId)) loanDisburse = l;
	                if (loanDisburse == null) { System.out.println("Loan not found."); break; }
	                loanDisburse.disburseLoan();
	                break;

	            case 5:
	                if (loans.isEmpty()) {
	                    System.out.println("No loans available.");
	                    break;
	                }

	                System.out.println(" Loans ");
	                for (Loan l : loans)
	                    System.out.println(l.getId() + "  " + l.getCustomer().getName() + " | Status: " + l.getStatus());

	                System.out.print("Enter Loan ID to make payments/show schedule: ");
	                String payLoanId = sc.nextLine();

	                Loan payLoan = null;
	                for (Loan l : loans)
	                    if (l.getId().equals(payLoanId))
	                        payLoan = l;

	                if (payLoan == null) {
	                    System.out.println("Loan not found.");
	                    break;
	                }

	                RepaymentSchedule schedule = payLoan.getSchedule();
	                if (schedule == null) {
	                    System.out.println("Loan not disbursed yet.");
	                    break;
	                }

	                int installmentNumber = 1;
	                double principal = payLoan.getPrincipal();
	                int totalInstallments = payLoan.getProduct().getTenureMonths();
	                double emiPrincipal = principal / totalInstallments;
	                double emiInterest = principal * payLoan.getProduct().getInterestRate() / 100 / totalInstallments;

	                while (schedule.getOutstandingBalance() > 0 && installmentNumber <= totalInstallments) {
	                    System.out.println("\n Payment for Installment " + installmentNumber);
	                    System.out.print("Is payment late? (yes/no or type exit to return to main menu): ");
	                    String late = sc.nextLine();

	                    if (late.equalsIgnoreCase("exit")) break;

	                    double penalty = 0;
	                    if (late.equalsIgnoreCase("yes")) {
	                        System.out.print("Enter penalty amount: ");
	                        penalty = sc.nextDouble();
	                        sc.nextLine();
	                    }

	                    schedule.makePayment(emiPrincipal + emiInterest, emiPrincipal, emiInterest, penalty);
	                    installmentNumber++;
	                }

	                System.out.println(" Loan Status ");
	                System.out.println("Loan ID: " + payLoan.getId());
	                System.out.println("Customer: " + payLoan.getCustomer().getName());
	                System.out.println("Status: " + payLoan.getStatus());
	                System.out.printf("Outstanding Balance: %.2f%n", schedule.getOutstandingBalance());
	                System.out.printf("Next EMI Due: %s%n", schedule.getNextEMIDate());
	                System.out.printf("Total Penalties: %.2f%n", schedule.getTotalPenalties());
	                break;


	            case 6:
	                System.out.println("Exiting");
	                break;
	            default:
	                System.out.println("Invalid choice.");
	        }

	    } while (choice != 6);

	    sc.close();
	}
}
