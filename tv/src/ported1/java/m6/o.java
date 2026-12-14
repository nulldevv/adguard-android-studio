package m6;

/** Result.kt */
public final class o implements java.io.Serializable {
    public static final m6.o$a e;

    private o() {}

    static {
        m6.o$a item = new m6.o$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public static Object a(Object object) {
        return object;
    }

    public static final Throwable b(Object object) {
        boolean flag = object instanceof m6.o$b;
        if (!flag) {
            return null;
        }
        m6.o$b item = (m6.o$b) object;
        Throwable throwable = item.e;
        return throwable;
    }

    public static final boolean c(Object object) {
        return object instanceof m6.o$b;
    }

    public static final boolean d(Object object) {
        boolean flag = object instanceof m6.o$b;
        return (flag ^ true);
    }
}
