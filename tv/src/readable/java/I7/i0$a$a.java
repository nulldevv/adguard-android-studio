package I7;

import java.util.Map;
import kotlin.jvm.internal.p;

/** TypeSubstitution.kt */
public final class i0$a$a extends i0 {
    public final Map d;
    public final boolean e;

    public i0$a$a(Map map, boolean flag) {
        this.d = map;
        this.e = flag;
    }

    public boolean a() {
        return this.e;
    }

    public boolean f() {
        return this.d.isEmpty();
    }

    public l0 k(h0 key) {
        p.f(key, "key");
        return (l0)this.d.get(key);
    }
}
