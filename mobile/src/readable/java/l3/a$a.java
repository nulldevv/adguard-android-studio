package l3;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import t7.a;

/** KitDIRuntime.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"", "lock", "Lkotlin/Function0;", "block", "a", "(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a$a extends r implements Function2 {
    public static final a$a e = new a$a();

    public a$a() {
        super(2);
    }

    public final Object a(Object lock, a block) {
        p.g(lock, "lock");
        p.g(block, "block");
        Object value;
        synchronized (lock) {
            value = block.invoke();
        }

        return value;
    }

    public Object invoke(Object value, Object value2) {
        return this.a(value, (a)value2);
    }
}
