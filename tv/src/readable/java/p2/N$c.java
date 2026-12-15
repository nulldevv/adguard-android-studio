package p2;

import B6.a;
import kotlin.jvm.internal.h;

/** ThrottleDebouncer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\b\u0010\tR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001a"},
    d2 = {"Lp2/N$c;", "", "Lkotlin/Function0;", "Lm6/E;", "block", "Lp2/N$b;", "input", "window", "<init>", "(LB6/a;Lp2/N$b;Lp2/N$b;)V", "a", "LB6/a;", "()LB6/a;", "e", "(LB6/a;)V", "b", "Lp2/N$b;", "()Lp2/N$b;", "c", "d", "", "Z", "()Z", "f", "(Z)V", "started", "concurrency_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class N$c {
    public a a;
    public final p2.N$b b;
    public final p2.N$b c;
    public boolean d;

    public N$c() {
        this(null, null, null, 7, null);
    }

    public N$c(a block, p2.N$b input, p2.N$b window) {
        this.a = block;
        this.b = input;
        this.c = window;
    }

    public N$c(a value, p2.N$b value2, p2.N$b value3, int number, h value4) {
        this(((number & 1) != 0 ? null : value), ((number & 2) != 0 ? null : value2), ((number & 4) != 0 ? null : value3));
    }

    public final a a() {
        return this.a;
    }

    public final p2.N$b b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    public final p2.N$b d() {
        return this.c;
    }

    public final void e(a value) {
        this.a = value;
    }

    public final void f(boolean flag) {
        this.d = flag;
    }
}
