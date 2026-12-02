package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args)throws InterruptedException {
        DaySales sales = new DaySales();

        String[] dineInItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };
        Counter[] counters = new Counter[2];

        counters[0] = new DineInCounter(dineInItems, sales);
        counters[1] = new OnlineCounter(onlineItems, sales);

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i],
                counters[i].getName()
            );

            threads[i].start();
        }
        for (int i = 0; i < threads.length; i++) {

            threads[i].join();
        }


        System.out.println("Day summary");

        for (int i = 0; i < counters.length; i++) {

            System.out.println(
                counters[i].getName()
                + ": "
                + counters[i].getBills()
                + " bill(s), "
                + counters[i].getRejected()
                + " rejected, Rs. "
                + counters[i].getAmount()
            );
        }

        System.out.println("Total bills: " + sales.getBillCount());

        int totalRejected =
            counters[0].getRejected()
            + counters[1].getRejected();

        System.out.println("Rejected: " + totalRejected);

        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}