package W8;

import P8.D;
import U8.n;
import W8.f;
import W8.l;

/** Dispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"LW8/c;", "LW8/f;", "<init>", "()V", "", "parallelism", "LP8/D;", "limitedParallelism", "(I)LP8/D;", "Le7/E;", "close", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class c extends f {
    public static final c n = new c();

    public c() {
        super(W8.l.c, W8.l.d, W8.l.e, W8.l.a);
    }

    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public D limitedParallelism(int n2) {
        U8.n.a((int)n2);
        if (n2 >= W8.l.c) {
            return this;
        }
        return super.limitedParallelism(n2);
    }

    public String toString() {
        return "Dispatchers.Default";
    }
}
