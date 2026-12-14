package org.jsoup.parser;

/** ParseError.java */
public class d {
    public int a;
    public String b;

    public d(int value, String text) {
        this.a = value;
        this.b = text;
    }

    public d(int value, String text, Object[] array) {
        String text2 = String.format(text, array);
        this.b = text2;
        this.a = value;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        int value = this.a;
        stringBuilder.append(value);
        stringBuilder.append(": ");
        String text = this.b;
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
