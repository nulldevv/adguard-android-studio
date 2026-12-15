package l5;

import e7.l;
import kotlin.jvm.internal.p;

/** SwitchState.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class f$a {
    private f$a() {}

    public static f a(f value) {
        if (p.b(value, f$f.a)) {
            value = f$d.a;
        } else if (p.b(value, f$e.a)) {
            value = f$b.a;
        } else {
            f$d value2 = f$d.a;
            if (p.b(value, value2)) {
                value = f$b.a;
            } else {
                if (!p.b(value, f$c.a) && !p.b(value, f$b.a)) {
                    throw new l();
                }

                value = value2;
            }
        }

        return value;
    }
}
