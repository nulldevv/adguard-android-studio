package org.jsoup.parser;

import j9.d;
import l9.b;

/** Token.java */
public abstract class i$i extends i {
    public String b;
    public String c;
    public String d;
    public StringBuilder e = new StringBuilder();
    public String f;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public b j;

    public i$i() {
        super(null);
    }

    public final String A() {
        String text = this.b;
        boolean flag;
        if (text != null && text.length() != 0) {
            flag = false;
        } else {
            flag = true;
        }

        j9.d.b(flag);
        return this.b;
    }

    public final i$i B(String text) {
        this.b = text;
        this.c = k9.b.a(text);
        return this;
    }

    public final void C() {
        if (this.j == null) {
            this.j = new b();
        }

        String text = this.d;
        if (text != null) {
            text = text.trim();
            this.d = text;
            if (text.length() > 0) {
                if (this.h) {
                    if (this.e.length() > 0) {
                        text = this.e.toString();
                    } else {
                        text = this.f;
                    }
                } else if (this.g) {
                    text = "";
                } else {
                    text = null;
                }

                this.j.d(this.d, text);
            }
        }

        this.d = null;
        this.g = false;
        this.h = false;
        org.jsoup.parser.i.n(this.e);
        this.f = null;
    }

    public final String D() {
        return this.c;
    }

    public i$i E() {
        this.b = null;
        this.c = null;
        this.d = null;
        org.jsoup.parser.i.n(this.e);
        this.f = null;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = null;
        return this;
    }

    public final void F() {
        this.g = true;
    }

    public i m() {
        return this.E();
    }

    public final void p(char character) {
        this.q(String.valueOf(character));
    }

    public final void q(String text) {
        String text2 = this.d;
        if (text2 != null) {
            text = text2.concat(text);
        }

        this.d = text;
    }

    public final void r(char character) {
        this.w();
        this.e.append(character);
    }

    public final void s(String text) {
        this.w();
        if (this.e.length() == 0) {
            this.f = text;
        } else {
            this.e.append(text);
        }
    }

    public final void t(int[] indices) {
        this.w();

        for (int number : indices) {
            this.e.appendCodePoint(number);
        }
    }

    public final void u(char character) {
        this.v(String.valueOf(character));
    }

    public final void v(String text) {
        String text2 = this.b;
        if (text2 != null) {
            text = text2.concat(text);
        }

        this.b = text;
        this.c = k9.b.a(text);
    }

    public final void w() {
        this.h = true;
        String text = this.f;
        if (text != null) {
            this.e.append(text);
            this.f = null;
        }
    }

    public final void x() {
        if (this.d != null) {
            this.C();
        }
    }

    public final b y() {
        if (this.j == null) {
            this.j = new b();
        }

        return this.j;
    }

    public final boolean z() {
        return this.i;
    }
}
