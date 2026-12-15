package F;

import a3.a;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import o1.l;

/** CustomFirewallRuleBundle.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LF/u$a;", "La3/a;", "LF/u;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LF/u;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class u$a implements a {
    public u$a() {
    }

    public u$a(h value) {
        this();
    }

    public Object a(f3.a value) {
        return this.b(value);
    }

    public u b(f3.a view) {
        p.f(view, "view");
        l value = new l(null, null, null, null, null, null, 63, null).b(view);
        Integer integer = view.b("uid");
        int number;
        if (integer != null) {
            number = integer;
        } else {
            number = -1;
        }

        return new u(number, value.h(), value.c(), value.d(), value.e(), value.f(), value.g());
    }
}
