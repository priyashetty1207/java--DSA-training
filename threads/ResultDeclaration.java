package com.basics.threads;

public class ResultDeclaration {
    synchronized void declaredResult() throws Exception{
        System.out.println("Admin waiting for approval...");
        wait();
        System.out.println("Result Declared....!");

    }
    synchronized void approve(){
        notify();
    }

    public static void main(String[] args) throws Exception {
        ResultDeclaration rd = new ResultDeclaration();
        new Thread(()-> {
            try{
                rd.declaredResult();
            }catch (Exception e){}


        }).start();
        Thread.sleep(2000);
        new Thread(() -> rd.approve()).start();
    }
}