package r0;

/** OutcomeRecordingMigrationManager.kt */
public final class l implements n4.h {
    public final n4.h a;
    public final r0.i b;
    public final java.util.concurrent.atomic.AtomicBoolean c;

    public l(n4.h delegate, r0.i pendingOutcome) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) pendingOutcome, "pendingOutcome");
        this.a = delegate;
        this.b = pendingOutcome;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.c = atomicBoolean;
    }

    public n4.k$a a() {
        n4.h item = this.a;
        n4.k item2 = item.b();
        boolean flag = item2 instanceof n4.k$c;
        n4.h item3 = this.a;
        n4.k$a item4 = item3.a();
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

    public n4.k b() {
        n4.h item = this.a;
        return item.b();
    }

    public final void c(n4.k$a item) {
        boolean flag = item instanceof n4.k$a$c;
        if (!flag) {
            n4.k$a$a item2 = n4.k$a$a.b;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
            if (!flag2) {
                n4.k$a$b item3 = n4.k$a$b.b;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
                if (!flag3) {
                    n4.k$a$e item4 = n4.k$a$e.b;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) item, (Object) item4);
                    if (!flag4) {
                        n4.k$a$d item5 = n4.k$a$d.b;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) item, (Object) item5);
                        if (!flag5) {
                            e7.l item6 = new e7.l();
                            throw item6;
                        }
                        return;
                    }
                    r0.i item7 = this.b;
                    item7.c(false);
                    return;
                }
                r0.i item8 = this.b;
                item8.c(false);
                return;
            }
            r0.i item9 = this.b;
            item9.c(false);
            return;
        }
        r0.i item10 = this.b;
        item10.c(true);
    }
}
