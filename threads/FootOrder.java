package com.basics.threads;

public class FootOrder extends Thread {
    String task;
    FootOrder(String task){
        this.task=task;
    }
    public void run(){
        System.out.println(task + " started.");
    }

    public static void main(String[] args) {
        //

        FootOrder cooking = new FootOrder("Cooking");
        FootOrder packing  = new FootOrder("Packing");
        FootOrder delivery = new FootOrder("Assigning delivery Agent");
        cooking.start();
        packing.start();
        delivery.start();

    }
}
/*
⭐ Extend Thread
⭐ Override run()
⭐Use start()
⭐ Less flexible due to inheritance mimitations

 */