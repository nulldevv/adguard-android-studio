package org.jsoup.parser;

/** Token.java */
public final class i$d extends org.jsoup.parser.i {
    public final StringBuilder b;
    public String c;
    public boolean d;

    public i$d() {
        super((org.jsoup.parser.i$a) null);
        StringBuilder stringBuilder = new StringBuilder();
        this.b = stringBuilder;
        this.d = false;
        org.jsoup.parser.i$j item = org.jsoup.parser.i$j.Comment;
        this.a = item;
    }

    public org.jsoup.parser.i m() {
        StringBuilder stringBuilder = this.b;
        org.jsoup.parser.i.n(stringBuilder);
        this.c = null;
        this.d = false;
        return this;
    }

    public final org.jsoup.parser.i$d p(char value) {
        this.r();
        StringBuilder stringBuilder = this.b;
        stringBuilder.append(value);
        return this;
    }

    public final org.jsoup.parser.i$d q(String text) {
        this.r();
        StringBuilder stringBuilder = this.b;
        int value = stringBuilder.length();
        if (value != 0) {
            StringBuilder stringBuilder2 = this.b;
            stringBuilder2.append(text);
            return this;
        }
        this.c = text;
        return this;
    }

    public final void r() {
        String text = this.c;
        if (text == null) {
            return;
        }
        StringBuilder stringBuilder = this.b;
        stringBuilder.append(text);
        this.c = null;
    }

    public String s() {
        String text = this.c;
        if (text == null) {
            StringBuilder stringBuilder = this.b;
            return stringBuilder.toString();
        }
        return text;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<!--");
        String text = this.s();
        stringBuilder.append(text);
        stringBuilder.append("-->");
        return stringBuilder.toString();
    }
}
