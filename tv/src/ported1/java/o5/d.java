package o5;

/** FormatException.java */
public final class d extends o5.f {
    public static final o5.d j;

    static {
        o5.d item = new o5.d();
        j = item;
        StackTraceElement[] array = o5.f.i;
        ((Throwable) item).setStackTrace(array);
    }

    public d() {
        super();
    }

    public static o5.d a() {
        boolean flag = o5.f.e;
        if (!flag) {
            return o5.d.j;
        }
        o5.d item = new o5.d();
        return item;
    }
}
