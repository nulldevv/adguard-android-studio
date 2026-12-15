package o2;

import X4.a;
import X4.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import o2.a0;

/** LowLevelSettingsCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a0$k extends r implements Function1 {
    public final a0 e;

    public a0$k(a0 a02) {
        super(1);
        this.e = a02;
    }

    public final a a(boolean bl) {
        bl = a0.i(this.e).d2() && a0.n(this.e).s0();
        return b.j(bl);
    }

    public Object invoke(Object object) {
        return this.a((Boolean)object);
    }
}
