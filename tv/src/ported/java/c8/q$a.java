package c8;

/** LockFreeLinkedList.kt */
public abstract class q$a extends c8.b {
    public final c8.q b;
    public c8.q c;

    public q$a(c8.q item) {
        super();
        this.b = item;
    }

    public void b(Object object, Object object2) {
        c8.q item = (c8.q) object;
        this.e(item, object2);
    }

    public void e(c8.q item, Object object) {
        if (object != null) {
            if (0 == 0) {
                c8.q item2 = this.c;
                if (item2 == null) {
                    return;
                }
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c8.q.c();
                boolean flag = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) item, (Object) this, (Object) item2);
                if (!flag) {
                    return;
                }
                if (0 == 0) {
                    return;
                }
                c8.q item3 = this.b;
                c8.q item4 = this.c;
                kotlin.jvm.internal.p.c((Object) item4);
                c8.q.a(item3, item4);
                return;
            }
            c8.q item5 = this.b;
            if (item5 == null) {
                return;
            }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c8.q.c();
            boolean flag2 = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater2, (Object) item, (Object) this, (Object) item5);
            if (!flag2) {
                return;
            }
            if (0 == 0) {
                return;
            }
            c8.q item6 = this.b;
            c8.q item7 = this.c;
            kotlin.jvm.internal.p.c((Object) item7);
            c8.q.a(item6, item7);
            return;
        }
        if (1 == 0) {
            c8.q item8 = this.c;
            if (item8 == null) {
                return;
            }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = c8.q.c();
            boolean flag3 = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater3, (Object) item, (Object) this, (Object) item8);
            if (!flag3) {
                return;
            }
            if (1 == 0) {
                return;
            }
            c8.q item9 = this.b;
            c8.q item10 = this.c;
            kotlin.jvm.internal.p.c((Object) item10);
            c8.q.a(item9, item10);
            return;
        }
        c8.q item11 = this.b;
        if (item11 == null) {
            return;
        }
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = c8.q.c();
        boolean flag4 = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater4, (Object) item, (Object) this, (Object) item11);
        if (!flag4) {
            return;
        }
        if (1 == 0) {
            return;
        }
        c8.q item12 = this.b;
        c8.q item13 = this.c;
        kotlin.jvm.internal.p.c((Object) item13);
        c8.q.a(item12, item13);
    }
}
