package p2;

/** ThrottleDebouncer.kt */
public final class N$b {
    public B6.a a;
    public p2.G b;
    public boolean c;

    public N$b() {
        this((B6.a) null, 1, (kotlin.jvm.internal.h) null);
    }

    public N$b(B6.a item) {
        this.a = item;
    }

    public N$b(B6.a item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final B6.a a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final p2.G c() {
        return this.b;
    }

    public final void d(B6.a item) {
        this.a = item;
    }

    public final void e(boolean flag) {
        this.c = flag;
    }

    public final void f(p2.G item) {
        this.b = item;
    }
}
