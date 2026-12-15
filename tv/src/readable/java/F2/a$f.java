package F2;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m6.E;

/** AsyncLoggerDecorator.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a$f extends r implements Function1 {
    public final a e;
    public final String i;

    public a$f(a value, String text) {
        super(1);
        this.e = value;
        this.i = text;
    }

    public final void a(String threadName) {
        p.f(threadName, "threadName");
        n value = a.q(this.e);
        boolean flag = value instanceof u;
        E value2 = null;
        u value3;
        if (flag) {
            value3 = (u)value;
        } else {
            value3 = null;
        }

        if (value3 != null) {
            value3.h(this.i, threadName);
            value2 = E.a;
        }

        if (value2 == null) {
            a.q(this.e).debug(this.i);
        }
    }

    public Object invoke(Object value) {
        this.a((String)value);
        return E.a;
    }
}
