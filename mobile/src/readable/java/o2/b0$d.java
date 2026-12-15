package o2;

import X4.a;
import X4.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;

/** NetworkSettingsCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class b0$d extends r implements Function1 {
    public final b0 e;

    public b0$d(b0 value) {
        super(1);
        this.e = value;
    }

    public final a a(boolean flag) {
        flag = flag && !b0.d(this.e).A8();

        return b.j(flag);
    }

    public Object invoke(Object value) {
        return this.a((Boolean)value);
    }
}
