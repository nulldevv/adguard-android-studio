package T2;

/** HttpResponse.kt */
public final class l {
    public static final T2.l$a f;
    public static final H6.h g;
    public final T2.f a;
    public final String b;
    public final int c;
    public final byte[] d;
    public final Exception e;

    static {
        T2.l$a item = new T2.l$a((kotlin.jvm.internal.h) null);
        f = item;
        H6.h item2 = new H6.h(200, 299);
        g = item2;
    }

    public l(T2.f request, String url, int value, byte[] array, Exception exception) {
        kotlin.jvm.internal.p.f((Object) request, "request");
        kotlin.jvm.internal.p.f((Object) url, "url");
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
        String text = V7.o.r(array);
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
        H6.h item = T2.l.g;
        int value = ((H6.f) item).b();
        int value2 = ((H6.f) item).c();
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
        kotlin.jvm.internal.p.f((Object) parse, "parse");
        String text = this.a();
        if (text != null) {
            return parse.invoke((Object) text);
        }
        return null;
    }
}
