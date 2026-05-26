package com.tss.test;

import com.tss.model.CreditCardPayment;
import com.tss.model.NetBankingPayment;
import com.tss.model.Payment;
import com.tss.model.UPIPayment;

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class PaymentTest
{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number of Payments");
        int numberOfPayment = scanner.nextInt();
        Payment[] payments = new Payment[numberOfPayment];
        int index = 0;
        for (int i = 0; i<payments.length ; i++)
        {
            System.out.println("chooes 1 if you want to pay using Credit Card");
            System.out.println("chooes 2 if you want to pay using UPI ID");
            System.out.println("chooes 3 if you want to pay using NetBanking");
            System.out.println("chooes payment type");
            int choice = scanner.nextInt();
            System.out.println("Enter Amount");
            double amount = scanner.nextDouble();
            long paymentID = ThreadLocalRandom.current().nextLong(10000,1000000000);
            System.out.println("Enter your card/upi/netbanking number : ");
            long specialNumber = scanner.nextLong();
            Payment payment;

            switch(choice)
            {
                case 1 :
                    payment = new CreditCardPayment(amount,paymentID,specialNumber);
                    payments[index] = payment;
                    index++;
                    break;

                case 2 :
                    payment = new UPIPayment(amount,paymentID,specialNumber);
                    payments[index] = payment;
                    index++;
                    break;

                case 3 :
                    payment = new NetBankingPayment(amount,paymentID,specialNumber);
                    payments[index] = payment;
                    index++;
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }

        System.out.println();
        for (Payment payment : payments)
        {
            if(payment instanceof CreditCardPayment)
            {
                System.out.println("This is CreditCardPayment");
            }

            if(payment instanceof UPIPayment)
            {
                System.out.println("This is UPIPayment");
            }

            if(payment instanceof NetBankingPayment)
            {
                System.out.println("This is NetBankingPayment");
            }

            payment.makePayment();
        }

        System.out.println();
        System.out.println("total object is  : " + Payment.getCountInstance());
    }
}
