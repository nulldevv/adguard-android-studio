package Q3;

/** HttpResponse.kt */
public final class l {
    public static final Q3.l$a f;
    public static final z7.h g;
    public final Q3.f a;
    public final String b;
    public final int c;
    public final byte[] d;
    public final Exception e;

    static {
        Q3.l$a item = new Q3.l$a((kotlin.jvm.internal.h) null);
        f = item;
        z7.h item2 = new z7.h(200, 299);
        g = item2;
    }

    public l(Q3.f request, String url, int value, byte[] array, Exception exception) {
        kotlin.jvm.internal.p.g((Object) request, "request");
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = request;
        this.b = url;
        this.c = value;
        this.d = array;
        this.e = exception;
    }

    public final String a() {
        byte[] array = this.d;
        if (array == null) {
            return null;
        }
        String text = N8.o.r(array);
        return text;
    }

    public final Exception b() {
        return this.e;
    }

    public final int c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final boolean e() {
        z7.h item = Q3.l.g;
        int value = ((z7.f) item).b();
        int value2 = ((z7.f) item).c();
        int value3 = this.c;
        if (value > value3) {
            return false;
        }
        if (value3 > value2) {
            return false;
        }
        Exception exception = this.e;
        if (exception != null) {
            return false;
        }
        return true;
    }

    public final Object f(kotlin.jvm.functions.Function1 parse) {
        kotlin.jvm.internal.p.g((Object) parse, "parse");
        String text = this.a();
        if (text != null) {
            return parse.invoke((Object) text);
        }
        return null;
    }
}
