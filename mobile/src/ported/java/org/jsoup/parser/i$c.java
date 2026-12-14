package org.jsoup.parser;

/** Token.java */
public class i$c extends org.jsoup.parser.i {
    public String b;

    public i$c() {
        super((org.jsoup.parser.i$a) null);
        org.jsoup.parser.i$j item = org.jsoup.parser.i$j.Character;
        this.a = item;
    }

    public org.jsoup.parser.i m() {
        this.b = null;
        return this;
    }

    public org.jsoup.parser.i$c p(String text) {
        this.b = text;
        return this;
    }

    public String q() {
        return this.b;
    }

    public String toString() {
        return this.q();
    }
}
