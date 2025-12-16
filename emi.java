package EMILoanPlanner;

import java.util.Scanner;

//---------------------- INTERFACE ----------------------
interface RatePolicy {
    double getMonthlyRate(double annualRate);
}

//---------------------- FIXED RATE ----------------------
class FixedRatePolicy implements RatePolicy {
    public double getMonthlyRate(double annualRate) {
        return annualRate / 12 / 100;
    }
}

//---------------------- FLOATING RATE ----------------------
class FloatingRatePolicy implements RatePolicy {
    public double getMonthlyRate(double annualRate) {
        return (annualRate + 0.5) / 12 / 100;
    }
}

//---------------------- ABSTRACTION ----------------------
abstract class Loan {
    protected double principal;
    protected double annualRate;
    protected int tenure;

    public Loan(double principal, double annualRate, int tenure) {
        this.principal = principal;
        this.annualRate = annualRate;
        this.tenure = tenure;
    }

    public abstract double calculateEMI();
}

//---------------------- INHERITANCE + POLYMORPHISM ----------------------
class EMIPlanner extends Loan {
    private RatePolicy ratePolicy;

    public EMIPlanner(double principal, double annualRate, int tenure, RatePolicy ratePolicy) {
        super(principal, annualRate, tenure);
        this.ratePolicy = ratePolicy;
    }

    @Override
    public double calculateEMI() {
        double r = ratePolicy.getMonthlyRate(annualRate);
        return (principal * r * Math.pow(1 + r, tenure)) /
               (Math.pow(1 + r, tenure) - 1);
    }
}

//---------------------- MAIN CLASS ----------------------
public class emi {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====== LOAN EMI PLANNER ======");

        System.out.print("Enter Loan Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Loan Tenure (months): ");
        int tenure = sc.nextInt();

        if (principal <= 0 || rate <= 0 || tenure <= 0) {
            System.out.println("Invalid input! Values must be greater than zero.");
            sc.close();
            return;
        }

        System.out.println("\nSelect Interest Type:");
        System.out.println("1. Fixed Interest Rate");
        System.out.println("2. Floating Interest Rate");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        RatePolicy policy;
        if (choice == 1) {
            policy = new FixedRatePolicy();
        } else if (choice == 2) {
            policy = new FloatingRatePolicy();
        } else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        Loan loan = new EMIPlanner(principal, rate, tenure, policy);

        double emi = loan.calculateEMI();
        double totalAmount = emi * tenure;
        double totalInterest = totalAmount - principal;

        System.out.println("\n======= EMI DETAILS =======");
        System.out.printf("Monthly EMI        : ₹%.2f%n", emi);
        System.out.printf("Total Interest     : ₹%.2f%n", totalInterest);
        System.out.printf("Total Amount Paid  : ₹%.2f%n", totalAmount);

        System.out.println("\nThank you for using Loan EMI Planner!");
        sc.close();
    }
}

