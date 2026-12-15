package h3;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;
import m6.E;

/** SystemCallConfiguration.kt */
@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0014"},
    d2 = {"Lh3/f;", "", "<init>", "()V", "Lkotlin/Function0;", "Lm6/E;", "listener", "a", "(LB6/a;)V", "Lp2/a;", "Lp2/a;", "b", "()Lp2/a;", "useSystemCalls", "", "Ljava/util/List;", "finishOperationListeners", "c", "Ljava/lang/Object;", "sync", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f {
    public final p2.a a = new p2.a(true);
    public final List b = new ArrayList();
    public final Object c = new Object();

    public final void a(B6.a listener) {
        p.f(listener, "listener");
        Object value = this.c;
        synchronized (value) {
            this.b.add(listener);
            E value2 = E.a;
        }
    }

    public final p2.a b() {
        return this.a;
    }
}
