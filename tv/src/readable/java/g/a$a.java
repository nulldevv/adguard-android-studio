package g;

import h.d$d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** AppExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Lh/d$d;", "app", "", "a", "(Lh/d$d;)Ljava/lang/CharSequence;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a$a extends r implements Function1 {
    public static final a$a e = new a$a();

    public a$a() {
        super(1);
    }

    public final CharSequence a(d$d app) {
        p.f(app, "app");
        return app.a();
    }

    public Object invoke(Object value) {
        return this.a((d$d)value);
    }
}
