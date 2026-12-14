package e7;

/** Result.kt */
public final class o implements java.io.Serializable {
    public static final e7.o$a e;

    private o() {}

    static {
        e7.o$a item = new e7.o$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public static Object a(Object object) {
        return object;
    }

    public static final Throwable b(Object object) {
        boolean flag = object instanceof e7.o$b;
        if (!flag) {
            return null;
        }
        e7.o$b item = (e7.o$b) object;
        Throwable throwable = item.e;
        return throwable;
    }

    public static final boolean c(Object object) {
        return object instanceof e7.o$b;
    }

    public static final boolean d(Object object) {
        boolean flag = object instanceof e7.o$b;
        return (flag ^ true);
    }
}
