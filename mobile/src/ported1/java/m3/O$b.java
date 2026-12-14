package m3;

/** ThrottleDebouncer.kt */
public final class O$b {
    public t7.a a;
    public m3.H b;
    public boolean c;

    public O$b() {
        this((t7.a) null, 1, (kotlin.jvm.internal.h) null);
    }

    public O$b(t7.a item) {
        this.a = item;
    }

    public O$b(t7.a item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final t7.a a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final m3.H c() {
        return this.b;
    }

    public final void d(t7.a item) {
        this.a = item;
    }

    public final void e(boolean flag) {
        this.c = flag;
    }

    public final void f(m3.H item) {
        this.b = item;
    }
}
