package h;

import h3.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;
import m6.E;

/** AppsProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$b extends n implements Function1 {
    public d$b(Object value) {
        super(1, value, d.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public Object invoke(Object value) {
        this.t((b)value);
        return E.a;
    }

    public final void t(b p0) {
        p.f(p0, "p0");
        d.i((d)super.receiver, p0);
    }
}
