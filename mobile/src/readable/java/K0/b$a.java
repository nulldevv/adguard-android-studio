package K0;

import N0.k;
import N0.k$t;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** PlusManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u00a8\u0006\t"},
    d2 = {"LK0/b$a;", "", "LN0/k;", "defaultCachedPlusState", "<init>", "(LN0/k;)V", "a", "LN0/k;", "()LN0/k;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a {
    public final k a;

    public b$a() {
        this(null, 1, null);
    }

    public b$a(k defaultCachedPlusState) {
        p.g(defaultCachedPlusState, "defaultCachedPlusState");
        this.a = defaultCachedPlusState;
    }

    public b$a(k value, int number, h value2) {
        this((k)((number & 1) != 0 ? k$t.e : value));
    }

    public final k a() {
        return this.a;
    }
}
