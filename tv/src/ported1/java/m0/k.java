package m0;

/** OutcomeRecordingMigrationManager.kt */
public final class k implements q3.h {
    public final q3.h a;
    public final m0.i b;
    public final java.util.concurrent.atomic.AtomicBoolean c;

    public k(q3.h delegate, m0.i pendingOutcome) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) pendingOutcome, "pendingOutcome");
        this.a = delegate;
        this.b = pendingOutcome;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.c = atomicBoolean;
    }

    public q3.k$a a() {
        q3.h item = this.a;
        q3.k item2 = item.b();
        boolean flag = item2 instanceof q3.k$c;
        q3.h item3 = this.a;
        q3.k$a item4 = item3.a();
        if (!flag) {
            return item4;
        }
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.c;
        boolean flag2 = atomicBoolean.compareAndSet(false, true);
        if (!flag2) {
            return item4;
        }
        this.c(item4);
        return item4;
    }

    public q3.k b() {
        q3.h item = this.a;
        return item.b();
    }

    public final void c(q3.k$a item) {
        boolean flag = item instanceof q3.k$a$c;
        if (!flag) {
            q3.k$a$a item2 = q3.k$a$a.b;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item2);
            if (!flag2) {
                q3.k$a$b item3 = q3.k$a$b.b;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
                if (!flag3) {
                    q3.k$a$e item4 = q3.k$a$e.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) item, (Object) item4);
                    if (!flag4) {
                        q3.k$a$d item5 = q3.k$a$d.b;
                        boolean flag5 = kotlin.jvm.internal.p.a((Object) item, (Object) item5);
                        if (!flag5) {
                            m6.l item6 = new m6.l();
                            throw item6;
                        }
                        return;
                    }
                    m0.i item7 = this.b;
                    item7.c(false);
                    return;
                }
                m0.i item8 = this.b;
                item8.c(false);
                return;
            }
            m0.i item9 = this.b;
            item9.c(false);
            return;
        }
        m0.i item10 = this.b;
        item10.c(true);
    }
}
