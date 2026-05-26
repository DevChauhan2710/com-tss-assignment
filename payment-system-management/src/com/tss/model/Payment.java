package com.tss.model;

public class Payment
{
    private double amount;
    private long paymentID;
    private static int countInstance = 0;

    public Payment(double amount, long paymentID) {
        this.amount = amount;
        this.paymentID = paymentID;
        countInstance++;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public long getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(long paymentID) {
        this.paymentID = paymentID;
    }

    public static int getCountInstance() {
        return countInstance;
    }

    @Override
    public String toString() {
        return "amount=" + amount +
                ", paymentID=" + paymentID + ", ";
    }

    public void makePayment()
    {
        System.out.println("Payment Processing...");
    }

}
