package org.jsoup.parser;

/** Token.java */
public final class i$e extends org.jsoup.parser.i {
    public final StringBuilder b;
    public String c;
    public final StringBuilder d;
    public final StringBuilder e;
    public boolean f;

    public i$e() {
        super((org.jsoup.parser.i$a) null);
        StringBuilder stringBuilder = new StringBuilder();
        this.b = stringBuilder;
        this.c = null;
        StringBuilder stringBuilder2 = new StringBuilder();
        this.d = stringBuilder2;
        StringBuilder stringBuilder3 = new StringBuilder();
        this.e = stringBuilder3;
        this.f = false;
        org.jsoup.parser.i$j item = org.jsoup.parser.i$j.Doctype;
        this.a = item;
    }

    public org.jsoup.parser.i m() {
        StringBuilder stringBuilder = this.b;
        org.jsoup.parser.i.n(stringBuilder);
        this.c = null;
        StringBuilder stringBuilder2 = this.d;
        org.jsoup.parser.i.n(stringBuilder2);
        StringBuilder stringBuilder3 = this.e;
        org.jsoup.parser.i.n(stringBuilder3);
        this.f = false;
        return this;
    }

    public String p() {
        StringBuilder stringBuilder = this.b;
        return stringBuilder.toString();
    }

    public String q() {
        return this.c;
    }

    public String r() {
        StringBuilder stringBuilder = this.d;
        return stringBuilder.toString();
    }

    public String s() {
        StringBuilder stringBuilder = this.e;
        return stringBuilder.toString();
    }

    public boolean t() {
        return this.f;
    }
}
