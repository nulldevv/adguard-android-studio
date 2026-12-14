package c7;

/** Schedulers.java */
public final class a {
    public static final P6.g a;
    public static final P6.g b;
    public static final P6.g c;
    public static final P6.g d;
    public static final P6.g e;

    private a() {}

    static {
        c7.a$h item = new c7.a$h();
        P6.g item2 = b7.a.h((S6.g) item);
        a = item2;
        c7.a$b item3 = new c7.a$b();
        P6.g item4 = b7.a.e((S6.g) item3);
        b = item4;
        c7.a$c item5 = new c7.a$c();
        P6.g item6 = b7.a.f((S6.g) item5);
        c = item6;
        Y6.m item7 = Y6.m.e();
        d = item7;
        c7.a$f item8 = new c7.a$f();
        P6.g item9 = b7.a.g((S6.g) item8);
        e = item9;
    }

    public static P6.g a(java.util.concurrent.Executor executor) {
        return c7.a.b(executor, false, false);
    }

    public static P6.g b(java.util.concurrent.Executor executor, boolean flag, boolean flag2) {
        return b7.a.d(executor, flag, flag2);
    }

    public static P6.g c() {
        P6.g item = c7.a.a;
        return b7.a.m(item);
    }
}
