package e4;

import e7.E;
import f7.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;

/** SystemCallConfiguration.kt */
@kotlin.Metadata(
    d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t\u00a2\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u0014\u00a8\u0006\u0016"},
    d2 = {"Le4/f;", "", "<init>", "()V", "Lkotlin/Function0;", "Le7/E;", "listener", "a", "(Lt7/a;)V", "", "b", "()Ljava/util/List;", "Lm3/a;", "Lm3/a;", "c", "()Lm3/a;", "useSystemCalls", "", "Ljava/util/List;", "finishOperationListeners", "Ljava/lang/Object;", "sync", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f {
    public final m3.a a = new m3.a(true);
    public final List b = new ArrayList();
    public final Object c = new Object();

    public final void a(t7.a listener) {
        p.g(listener, "listener");
        Object value = this.c;
        synchronized (value) {
            this.b.add(listener);
            E value2 = E.a;
        }
    }

    public final List b() {
        Object value = this.c;
        List list;
        synchronized (value) {
            list = q.Z0(this.b);
        }

        return list;
    }

    public final m3.a c() {
        return this.a;
    }
}
