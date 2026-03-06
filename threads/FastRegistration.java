package com.basics.threads;

public class FastRegistration {
    //Form Fill up
    static class FormFilling extends Thread{
        public void run(){
            System.out.println("Document Filling Started.");
        }

    }
    // Upload Documents
    static class UploadDocuments extends Thread{
        public void run() {
            System.out.println("Document Upload Started.");
        }

    }
    // Email Notification
    static class EmailNotification extends Thread {
        public void run() {
            System.out.println("Email Notification Sent.");
        }
    }


        public static void main(String[] args) {
            FormFilling t1 = new FormFilling();
            UploadDocuments t2 = new UploadDocuments();
            EmailNotification t3 = new EmailNotification();
            t1.run();
            t2.run();
            t3.run();
        }

    }
/*
ℹ️Points to remember:
⭐ Java Program starts with one main thread
⭐ Threads allow "parallel execution"-> Concurrency
⭐ Output order is never guaranteed
⭐ Threads share the same memory
⭐ Improves the performance & responsiveness
⭐ When start() is called, the JVM creates a new Thread
⭐ When run() is called directly, there is no concurrency
ℹ️ Process vs Thread
⭐ Process is a running program
⭐ Thread is a path of execution inside the program
⭐ A process has its own memory
⭐ Threads share the same memory
⭐ Creating a Thread is cheaper then creating a Process
🟢 Examples:
⭐ Process-> Google Chrome Browser; Thread -> New Tab of chrome
⭐ Closing a tab will not close Chrome or will not kill Chrome

 */


