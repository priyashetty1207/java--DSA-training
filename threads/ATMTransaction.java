package com.basics.threads;

public class ATMTransaction extends Thread{
    public void run(){
        System.out.println("Processing ATM Transaction!");
    }

    public static void main(String[] args) {
        ATMTransaction tx= new ATMTransaction();
        System.out.println("Thread State before start(): " +
                tx.getState());//New -> Object Created
        tx.start();
        System.out.println("Thread State after start(): " +
                tx.getState());// Runnable
    }
}
/*
ℹ️Code explanation:
⭐ Initially the thread is in the NEW state.
⭐ After calling start(), it moves to RUNNABLE state and it executes the run() method.
⭐ The exact timing of the state change will depend on the JVM Schedular
ℹ️ Points to remember
⭐ Thread is created only once
⭐ start() changes the state
⭐ Thread cannot be restarted
⭐ Final state is DEAD or TERMINATED
🟢 Bullet points for interviews / placements
⭐ A thread can be created by extending the thread class and overidding the run() method.
⭐ run() contains the task()
⭐ start() creates a new thread
⭐ Calling run() directly ( ❌ No Multithreading)
 */
