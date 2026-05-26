package com.tss.model;

public class UPIPayment extends Payment
{

    private long upiID;

    public UPIPayment(double amount, long paymentID, long upiID) {
        super(amount, paymentID);
        this.upiID = upiID;
    }

    public long getUpiID() {
        return upiID;
    }

    public void setUpiID(long upiID) {
        this.upiID = upiID;
    }

    @Override
    public String toString() {
        return "UPIPayment{" +
                super.toString() +
                "upiID= " + upiID +
                '}';
    }

    public void makePayment()
    {
        System.out.println(super.getAmount() + " rs. is successfully paid using UPI");

    }
}
