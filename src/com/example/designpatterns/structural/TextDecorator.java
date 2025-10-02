package com.example.designpatterns.structural;

public abstract class TextDecorator implements Text {
    protected final Text decoratedText;

    public TextDecorator(Text decoratedText) {
        this.decoratedText = decoratedText;
    }

    @Override
    public String render() {
        return decoratedText.render();
    }
}
