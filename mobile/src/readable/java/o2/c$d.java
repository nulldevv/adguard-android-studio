package o2;

import kotlin.jvm.internal.r;
import o2.c;
import t7.a;

/** AdvancedSettingsCatalog.kt */
@kotlin.Metadata(
    d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$d extends r implements a {
    public final c e;

    public c$d(c c3) {
        super(0);
        this.e = c3;
    }

    public final Boolean invoke() {
        boolean bl = c.f(this.e).P2() && c.c(this.e).a();
        return bl;
    }

}
