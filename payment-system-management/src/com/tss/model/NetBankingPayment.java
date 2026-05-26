package com.tss.model;

public class NetBankingPayment extends Payment
{

    private long accountNumber;

    public NetBankingPayment(double amount, long paymentID, long accountNumber) {
        super(amount, paymentID);
        this.accountNumber = accountNumber;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public String toString() {
        return "NetBankingPayment{" +
                super.toString() +
                "accountNumber=" + accountNumber +
                '}';
    }

    public void makePayment()
    {
        System.out.println(super.getAmount() + " rs. is successfully paid using Net Banking");

    }

}
