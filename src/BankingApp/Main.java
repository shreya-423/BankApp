package BankingApp;

import BankingApp.DAO.AccountDAO;
import BankingApp.model.UserAccount;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        while (true) {
            System.out.println("\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Check Balance\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    dao.createAccount(new UserAccount(accNo, name, 0));
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    UserAccount acc = dao.getAccount(accNo);
                    if (acc != null) {
                        acc.deposit(amt);
                        dao.updateBalance(acc);
                        System.out.println("Deposit Successful");
                    }
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Amount: ");
                    amt = sc.nextDouble();

                    acc = dao.getAccount(accNo);
                    if (acc != null) {
                        acc.withdraw(amt);
                        dao.updateBalance(acc);
                        System.out.println("Withdrawal Successful");
                    }
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.nextInt();

                    acc = dao.getAccount(accNo);
                    if (acc != null) {
                        System.out.println("Current Balance: " + acc.getBalance());
                    }
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
