package f4;

import e7.E;
import kotlin.jvm.internal.p;
import n4.h;

/** StorageBootstrapperImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u000e"},
    d2 = {"Lf4/b;", "Lf4/a;", "Ln4/h;", "migrationManager", "<init>", "(Ln4/h;)V", "Le7/E;", "a", "()V", "Ln4/h;", "", "b", "Ljava/lang/Object;", "sync", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b implements a {
    public final h a;
    public final Object b;

    public b(h migrationManager) {
        p.g(migrationManager, "migrationManager");
        this.a = migrationManager;
        this.b = new Object();
    }

    public void a() {
        Object value = this.b;
        synchronized (value) {
            this.a.a();
            E value2 = E.a;
        }
    }
}
