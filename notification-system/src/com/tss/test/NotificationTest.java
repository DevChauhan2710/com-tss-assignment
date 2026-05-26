package com.tss.test;

import com.tss.model.EmailNotification;
import com.tss.model.Notification;
import com.tss.model.PushNotification;
import com.tss.model.SMSNotification;

import java.util.Scanner;

public class NotificationTest
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many notification do you want ?? ");
        int numberOfNotification = scanner.nextInt();
        Notification[] notifications = new Notification[numberOfNotification];
        int index=0;
        Notification notification = null;
        for (int i = 0; i < notifications.length; i++)
        {
            System.out.println("chooes 1 if you want to send Email based notification");
            System.out.println("chooes 2 if you want to send SMS based notification");
            System.out.println("chooes 3 if you want to Push notification");
            System.out.println("chooes 4 if you want to exit..");
            System.out.println("Enter your choice");
            int choice = scanner.nextInt();
            switch (choice)
            {
                case 1 :
                    notification = new EmailNotification();
                    notifications[index] = notification;
                    index++;
                    break;

                case 2 :
                    notification = new SMSNotification();
                    notifications[index] = notification;
                    index++;
                    break;

                case 3 :
                    notification = new PushNotification();
                    notifications[index] = notification;
                    index++;
                    break;

                case 4 :
                    System.out.println("exit");
                    break;

                default:
                    return;
            }
        }
        for(Notification notification1 : notifications)
        {
            notification1.notificationType();
        }
        System.out.println(Notification.getCountInstance());
    }
}
