package io.sentry;

/** TraceContext.java */
public final class V2$c {
    public String a;
    public String b;
    public java.util.Map c;

    public V2$c(String text, String text2) {
        this.a = text;
        this.b = text2;
    }

    public V2$c(String text, String text2, io.sentry.V2$a item) {
        this(text, text2);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public void c(java.util.Map map) {
        this.c = map;
    }
}
