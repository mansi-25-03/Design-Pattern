package com.example.designpatterns.structural;

public class UppercaseDecorator extends TextDecorator {
    public UppercaseDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public String render() {
        return super.render().toUpperCase();
    }
}
