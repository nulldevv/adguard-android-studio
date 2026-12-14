package org.jsoup.parser;

/** Token.java */
public abstract class i {
    public org.jsoup.parser.i$j a;

    public i() {}

    public i(org.jsoup.parser.i$a item) {
        this();
    }

    public static void n(StringBuilder stringBuilder) {
        if (stringBuilder == null) {
            return;
        }
        int value = stringBuilder.length();
        stringBuilder.delete(0, value);
    }

    public final org.jsoup.parser.i$c a() {
        return (org.jsoup.parser.i$c) this;
    }

    public final org.jsoup.parser.i$d b() {
        return (org.jsoup.parser.i$d) this;
    }

    public final org.jsoup.parser.i$e c() {
        return (org.jsoup.parser.i$e) this;
    }

    public final org.jsoup.parser.i$g d() {
        return (org.jsoup.parser.i$g) this;
    }

    public final org.jsoup.parser.i$h e() {
        return (org.jsoup.parser.i$h) this;
    }

    public final boolean f() {
        return this instanceof org.jsoup.parser.i$b;
    }

    public final boolean g() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.Character;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.Comment;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.Doctype;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.EOF;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.EndTag;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        org.jsoup.parser.i$j item = this.a;
        org.jsoup.parser.i$j item2 = org.jsoup.parser.i$j.StartTag;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public abstract org.jsoup.parser.i m();

    public String o() {
        Class type = this.getClass();
        return type.getSimpleName();
    }
}
