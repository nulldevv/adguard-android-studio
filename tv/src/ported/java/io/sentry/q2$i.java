package io.sentry;

/** SentryOptions.java */
public final class q2$i {
    public String a;
    public String b;
    public String c;
    public String d;
    public java.net.Proxy.Type e;

    public q2$i() {
        this((String) null, (String) null, (java.net.Proxy.Type) null, (String) null, (String) null);
    }

    public q2$i(String text, String text2, String text3, String text4) {
        this(text, text2, (java.net.Proxy.Type) null, text3, text4);
    }

    public q2$i(String text, String text2, java.net.Proxy.Type type, String text3, String text4) {
        this.a = text;
        this.b = text2;
        this.e = type;
        this.c = text3;
        this.d = text4;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public java.net.Proxy.Type d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }
}
