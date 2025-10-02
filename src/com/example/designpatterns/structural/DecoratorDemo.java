package com.example.designpatterns.structural;

public class DecoratorDemo {
    public static void main(String[] args) {
        Text plain = new PlainText("hello world");
        Text upper = new UppercaseDecorator(plain);
        Text fancy = new SurroundDecorator(upper, "***");

        System.out.println("Plain: " + plain.render());
        System.out.println("Uppercase: " + upper.render());
        System.out.println("Fancy: " + fancy.render());
    }
}
