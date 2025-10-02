package com.example.designpatterns.structural;

public class SurroundDecorator extends TextDecorator {
    private final String wrapper;

    public SurroundDecorator(Text decoratedText, String wrapper) {
        super(decoratedText);
        this.wrapper = wrapper;
    }

    @Override
    public String render() {
        return wrapper + super.render() + wrapper;
    }
}
