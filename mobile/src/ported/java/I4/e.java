package I4;

/** DialogViewModel.kt */
public abstract class e {
    public static final I4.e$a d;
    public final long a;
    public A4.u b;
    public t7.a c;

    static {
        I4.e$a item = new I4.e$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public e(long value, A4.u item, t7.a item2) {
        this.a = value;
        this.b = item;
        this.c = item2;
    }

    public final long a() {
        return this.a;
    }

    public final A4.u b() {
        return this.b;
    }

    public final t7.a c() {
        return this.c;
    }

    public final void d(A4.u item) {
        this.b = item;
    }

    public final void e(t7.a item) {
        this.c = item;
    }
}
