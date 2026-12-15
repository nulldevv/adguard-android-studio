package o2;

import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** LowLevelSettingActions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u00a8\u0006\u000e"},
    d2 = {"Lo2/O$e;", "", "", "resId", "", "args", "<init>", "(ILjava/util/List;)V", "a", "I", "b", "()I", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class O$e {
    public final int a;
    public final List b;

    public O$e(int resId, List args) {
        p.g(args, "args");
        this.a = resId;
        this.b = args;
    }

    public O$e(int number, List list, int number2, h value) {
        this(number, ((number2 & 2) != 0 ? q.m() : list));
    }

    public final List a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }
}
