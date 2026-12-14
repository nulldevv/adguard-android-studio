package org.jsoup.parser;

/** Parser.java */
public class g {
    public org.jsoup.parser.m a;
    public org.jsoup.parser.e b;
    public org.jsoup.parser.f c;

    public g(org.jsoup.parser.m item) {
        this.a = item;
        org.jsoup.parser.f item2 = item.b();
        this.c = item2;
        org.jsoup.parser.e item3 = org.jsoup.parser.e.b();
        this.b = item3;
    }

    public static org.jsoup.parser.g b() {
        org.jsoup.parser.b item = new org.jsoup.parser.b();
        return new org.jsoup.parser.g((org.jsoup.parser.m) item);
    }

    public static org.jsoup.parser.g f() {
        org.jsoup.parser.n item = new org.jsoup.parser.n();
        return new org.jsoup.parser.g((org.jsoup.parser.m) item);
    }

    public org.jsoup.parser.e a() {
        return this.b;
    }

    public l9.f c(java.io.Reader reader, String text) {
        org.jsoup.parser.m item = this.a;
        return item.e(reader, text, this);
    }

    public l9.f d(String text, String text2) {
        org.jsoup.parser.m item = this.a;
        java.io.StringReader stringReader = new java.io.StringReader(text);
        return item.e((java.io.Reader) stringReader, text2, this);
    }

    public org.jsoup.parser.f e() {
        return this.c;
    }
}
