package com.basics.oops.thisKeyWordExample;

public class Demo {
    //Instance Variable
    int i;
    void change(int i){
        this.i=i;
    }
    void display(){
        System.out.println("The value of i is:" + i);
    }

    public static void main(String[] args) {
        Demo obj=new Demo();
        obj.change(10);
        obj.display();
    }
}
