package R0;

import R0.d;
import S0.b;
import kotlin.jvm.internal.r;
import t7.a;

/** PromotionManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"LS0/b;", "a", "()LS0/b;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class d$b extends r implements a {
    public final d e;

    public d$b(d d4) {
        super(0);
        this.e = d4;
    }

    public final b a() {
        b b3;
        try {
            b3 = d.f((d)this.e);
        }
        catch (Throwable throwable) {
            d.c().warn("The promotion campaign cannot be requested, let's show no campaign", throwable);
            b3 = null;
        }
        return b3;
    }

    public Object invoke() {
        return this.a();
    }
}
