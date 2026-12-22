package com.example;

public class Main {
    public static void main(String[] args) {
        MyStringBuilder sb = new MyStringBuilder("Hello");
        sb.append(" ").append("World");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.delete(5, 11);
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);
    }
}