package com.example.payments;


public class Main {
    public static void main(String[] args) {
        MyStringBuilder builder = new MyStringBuilder("Hello");

        builder.append(" World");
        System.out.println(builder);

        builder.append("!");
        System.out.println(builder);

        builder.undo();
        System.out.println(builder);

        builder.undo();
        System.out.println(builder);
    }
}