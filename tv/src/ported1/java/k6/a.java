package k6;

/** Schedulers.java */
public final class a {
    public static final X5.g a;
    public static final X5.g b;
    public static final X5.g c;
    public static final X5.g d;
    public static final X5.g e;

    private a() {}

    static {
        k6.a$h item = new k6.a$h();
        X5.g item2 = j6.a.h((a6.g) item);
        a = item2;
        k6.a$b item3 = new k6.a$b();
        X5.g item4 = j6.a.e((a6.g) item3);
        b = item4;
        k6.a$c item5 = new k6.a$c();
        X5.g item6 = j6.a.f((a6.g) item5);
        c = item6;
        g6.m item7 = g6.m.e();
        d = item7;
        k6.a$f item8 = new k6.a$f();
        X5.g item9 = j6.a.g((a6.g) item8);
        e = item9;
    }

    public static X5.g a(java.util.concurrent.Executor executor) {
        return k6.a.b(executor, false, false);
    }

    public static X5.g b(java.util.concurrent.Executor executor, boolean flag, boolean flag2) {
        return j6.a.d(executor, flag, flag2);
    }

    public static X5.g c() {
        X5.g item = k6.a.a;
        return j6.a.m(item);
    }
}
