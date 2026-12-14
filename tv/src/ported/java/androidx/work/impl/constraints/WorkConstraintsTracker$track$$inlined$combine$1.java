package androidx.work.impl.constraints;

/** SafeCollector.common.kt */
public final class WorkConstraintsTracker$track$$inlined$combine$1 implements a8.e {
    final a8.e[] $flowArray$inlined;

    public WorkConstraintsTracker$track$$inlined$combine$1(a8.e[] array) {
        this.$flowArray$inlined = array;
    }

    public Object collect(a8.f item, r6.d item2) {
        a8.e[] array = this.$flowArray$inlined;
        androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2 item3 = new androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2(array);
        androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3 item4 = new androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3((r6.d) null);
        Object object = b8.i.a(item, array, (B6.a) item3, (B6.o) item4, item2);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item5 = m6.E.a;
            return item5;
        }
        return object;
    }
}
