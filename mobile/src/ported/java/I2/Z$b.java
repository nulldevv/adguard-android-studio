package I2;

/** TrackingProtectionClientHelloViewModel.kt */
public final class Z$b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy f;
    public final X4.a g;
    public final android.util.Range h;

    public Z$b(boolean flag, boolean flag2, boolean flag3, boolean flag4, int value, com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy, X4.a clientHelloSplitColorStrategy, android.util.Range range) {
        kotlin.jvm.internal.p.g((Object) clientHelloSplitStrategy, "clientHelloSplitStrategy");
        kotlin.jvm.internal.p.g((Object) clientHelloSplitColorStrategy, "clientHelloSplitColorStrategy");
        kotlin.jvm.internal.p.g((Object) range, "range");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = flag4;
        this.e = value;
        this.f = clientHelloSplitStrategy;
        this.g = clientHelloSplitColorStrategy;
        this.h = range;
    }

    public final X4.a a() {
        return this.g;
    }

    public final boolean b() {
        return this.d;
    }

    public final int c() {
        return this.e;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy d() {
        return this.f;
    }

    public final boolean e() {
        return this.a;
    }

    public final boolean f() {
        return this.c;
    }

    public final android.util.Range g() {
        return this.h;
    }

    public final boolean h() {
        return this.b;
    }
}
