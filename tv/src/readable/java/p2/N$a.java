package p2;

import kotlin.jvm.internal.h;

/** ThrottleDebouncer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\u00a8\u0006\u0018"},
    d2 = {"Lp2/N$a;", "", "Lp2/G;", "cancelled", "Lp2/N$b;", "timer", "", "debounce", "Lp2/N$c;", "launch", "<init>", "(Lp2/G;Lp2/N$b;ZLp2/N$c;)V", "a", "Lp2/G;", "()Lp2/G;", "b", "Lp2/N$b;", "d", "()Lp2/N$b;", "c", "Z", "()Z", "Lp2/N$c;", "()Lp2/N$c;", "concurrency_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class N$a {
    public final G a;
    public final p2.N$b b;
    public final boolean c;
    public final N$c d;

    public N$a() {
        this(null, null, false, null, 15, null);
    }

    public N$a(G cancelled, p2.N$b timer, boolean debounce, N$c launch) {
        this.a = cancelled;
        this.b = timer;
        this.c = debounce;
        this.d = launch;
    }

    public N$a(G value, p2.N$b value2, boolean flag, N$c value3, int number, h value4) {
        this(((number & 1) != 0 ? null : value), ((number & 2) != 0 ? null : value2), ((number & 4) != 0 ? false : flag), ((number & 8) != 0 ? null : value3));
    }

    public final G a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final N$c c() {
        return this.d;
    }

    public final p2.N$b d() {
        return this.b;
    }
}
