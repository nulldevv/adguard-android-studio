package io.sentry;

/** Attachment.java */
public final class b {
    public byte[] a;
    public final io.sentry.r0 b;
    public String c;
    public final String d;
    public final String e;
    public final boolean f;
    public String g;

    public b(io.sentry.r0 item, String text, String text2, String text3, boolean flag) {
        this.a = null;
        this.b = item;
        this.d = text;
        this.e = text2;
        this.g = text3;
        this.f = flag;
    }

    public b(byte[] array, String text, String text2, String text3, boolean flag) {
        this.a = array;
        this.b = null;
        this.d = text;
        this.e = text2;
        this.g = text3;
        this.f = flag;
    }

    public b(byte[] array, String text, String text2, boolean flag) {
        this(array, text, text2, "event.attachment", flag);
    }

    public static io.sentry.b a(byte[] array) {
        return new io.sentry.b(array, "screenshot.png", "image/png", false);
    }

    public static io.sentry.b b(byte[] array) {
        return new io.sentry.b(array, "thread-dump.txt", "text/plain", false);
    }

    public static io.sentry.b c(io.sentry.protocol.C item) {
        io.sentry.b item2 = new io.sentry.b((io.sentry.r0) item, "view-hierarchy.json", "application/json", "event.view_hierarchy", false);
        return item2;
    }

    public String d() {
        return this.g;
    }

    public byte[] e() {
        return this.a;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.c;
    }

    public io.sentry.r0 i() {
        return this.b;
    }

    public boolean j() {
        return this.f;
    }
}
