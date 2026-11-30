package com.pluralsight;
import com.pluralsight.finance.Portfolio;
import com.pluralsight.finance.CreditCard;
import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;
import java.math.BigDecimal;

public class FinanceApplication {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(123, "Pam", new BigDecimal("12500"));
        Valuable account2 = new BankAccount(456, "Gary", new BigDecimal("1500"));

        account1.deposit(100);
        //account2.deposit(100);

        System.out.println(account1.getValue());
        System.out.println(account2.getValue());

        Portfolio portfolio = new Portfolio("My Portfolio", "Pam");

        CreditCard card = new CreditCard(789, "Pam", new BigDecimal("500"));

        portfolio.add(account1);
        portfolio.add(account2);
        portfolio.add(card);

        System.out.println("Total Value: " + portfolio.getValue());
        System.out.println("Most Valuable: " + portfolio.getMostValuable().getValue());
        System.out.println("Least Valuable: " + portfolio.getLeastValuable().getValue());
    }
}
