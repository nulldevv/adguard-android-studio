package e4;

import e4.a$b;
import kotlin.jvm.internal.h;

/** DecodedValue.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001:\u0003\u0006\b\tB\t\b\u0004\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\n\u000b\f\u00a8\u0006\r"},
    d2 = {"Le4/a;", "", "V", "R", "<init>", "()V", "a", "()Ljava/lang/Object;", "b", "c", "Le4/a$a;", "Le4/a$b;", "Le4/a$c;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class a {
    public a() {
    }

    public a(h value) {
        this();
    }

    public final Object a() {
        boolean flag = this instanceof a$b;
        Object value = null;
        a$b value2;
        if (flag) {
            value2 = (a$b)this;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            value = value2.b();
        }

        return value;
    }
}
