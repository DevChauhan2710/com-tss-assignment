package com.tss.model;

public class CreditCardPayment extends Payment
{
    private long cardNumber;

    public CreditCardPayment(double amount, long paymentID, long cardNumber) {
        super(amount, paymentID);
        this.cardNumber = cardNumber;
    }

    public long getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(long cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public String toString() {
        return "CreditCardPayment{" +
                super.toString() +
                "cardNumber=" + cardNumber +
                '}';
    }

    public void makePayment()
    {
        System.out.println(super.getAmount() + " rs. is successfully paid using credit Card");
    }

}
