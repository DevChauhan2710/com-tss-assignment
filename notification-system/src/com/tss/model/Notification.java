package com.tss.model;

abstract public class Notification
{
    private static int countInstance = 0;

    public Notification()
    {
        countInstance++;
    }

    public static int getCountInstance() {
        return countInstance;
    }

    abstract public void notificationType();
}
