package o2;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import o.a;
import o2.N0;
import o2.a0$D1$a;
import o2.c0;
import o2.z0;

/** LowLevelSettingsCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"},
    d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a0$D1 extends r implements Function2 {
    public final Q0.a e;
    public final a i;
    public final String j;
    public final Z0.a k;

    public a0$D1(Q0.a a4, a a5, String string2, Z0.a a6) {
        super(2);
        this.e = a4;
        this.i = a5;
        this.j = string2;
        this.k = a6;
    }

    public final N0 a(boolean bl, z0 z02) {
        p.g(z02, "<anonymous parameter 1>");
        return c0.d(new a0$D1$a(this.e, this.i, bl, this.j, this.k));
    }

    public Object invoke(Object object, Object object2) {
        return this.a((Boolean)object, (z0)object2);
    }
}
