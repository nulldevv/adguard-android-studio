package m3;

import kotlin.jvm.internal.h;
import t7.a;

/** ThrottleDebouncer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\b\u0010\tR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001a"},
    d2 = {"Lm3/O$c;", "", "Lkotlin/Function0;", "Le7/E;", "block", "Lm3/O$b;", "input", "window", "<init>", "(Lt7/a;Lm3/O$b;Lm3/O$b;)V", "a", "Lt7/a;", "()Lt7/a;", "e", "(Lt7/a;)V", "b", "Lm3/O$b;", "()Lm3/O$b;", "c", "d", "", "Z", "()Z", "f", "(Z)V", "started", "concurrency_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class O$c {
    public a a;
    public final m3.O$b b;
    public final m3.O$b c;
    public boolean d;

    public O$c() {
        this(null, null, null, 7, null);
    }

    public O$c(a block, m3.O$b input, m3.O$b window) {
        this.a = block;
        this.b = input;
        this.c = window;
    }

    public O$c(a value, m3.O$b value2, m3.O$b value3, int number, h value4) {
        this(((number & 1) != 0 ? null : value), ((number & 2) != 0 ? null : value2), ((number & 4) != 0 ? null : value3));
    }

    public final a a() {
        return this.a;
    }

    public final m3.O$b b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    public final m3.O$b d() {
        return this.c;
    }

    public final void e(a value) {
        this.a = value;
    }

    public final void f(boolean flag) {
        this.d = flag;
    }
}
