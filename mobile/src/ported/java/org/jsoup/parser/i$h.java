package org.jsoup.parser;

/** Token.java */
public final class i$h extends org.jsoup.parser.i$i {
    public i$h() {
        super();
        org.jsoup.parser.i$j item = org.jsoup.parser.i$j.StartTag;
        this.a = item;
    }

    public org.jsoup.parser.i$i E() {
        super.E();
        this.j = null;
        return this;
    }

    public org.jsoup.parser.i$h G(String text, l9.b item) {
        this.b = text;
        this.j = item;
        String text2 = k9.b.a(text);
        this.c = text2;
        return this;
    }

    public org.jsoup.parser.i m() {
        org.jsoup.parser.i$i item = this.E();
        return item;
    }

    public String toString() {
        l9.b item = this.j;
        if (item == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<");
            String text = this.A();
            stringBuilder.append(text);
            stringBuilder.append(">");
            return stringBuilder.toString();
        }
        int value = item.size();
        if (value <= 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("<");
            String text2 = this.A();
            stringBuilder2.append(text2);
            stringBuilder2.append(">");
            return stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("<");
        String text3 = this.A();
        stringBuilder3.append(text3);
        stringBuilder3.append(" ");
        l9.b item2 = this.j;
        String text4 = item2.toString();
        stringBuilder3.append(text4);
        stringBuilder3.append(">");
        return stringBuilder3.toString();
    }
}
