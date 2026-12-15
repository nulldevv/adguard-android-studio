package L0;

import B6.a;
import L0.c;
import M0.b;
import kotlin.jvm.internal.r;

/** PromotionManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"LM0/b;", "a", "()LM0/b;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class c$b extends r implements a {
    public final c e;

    public c$b(c c3) {
        super(0);
        this.e = c3;
    }

    public final b a() {
        b b3;
        try {
            b3 = c.e((c)this.e);
        }
        catch (Throwable throwable) {
            c.b().warn("The promotion campaign cannot be requested, let's show no campaign", throwable);
            b3 = null;
        }
        return b3;
    }

    public Object invoke() {
        return this.a();
    }
}
