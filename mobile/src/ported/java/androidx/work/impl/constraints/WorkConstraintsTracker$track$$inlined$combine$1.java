package androidx.work.impl.constraints;

/** SafeCollector.common.kt */
public final class WorkConstraintsTracker$track$$inlined$combine$1 implements S8.e {
    final S8.e[] $flowArray$inlined;

    public WorkConstraintsTracker$track$$inlined$combine$1(S8.e[] array) {
        this.$flowArray$inlined = array;
    }

    public Object collect(S8.f item, j7.d item2) {
        S8.e[] array = this.$flowArray$inlined;
        androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2 item3 = new androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2(array);
        androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3 item4 = new androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3((j7.d) null);
        Object object = T8.i.a(item, array, (t7.a) item3, (t7.o) item4, item2);
        Object object2 = k7.b.d();
        if (object != object2) {
            e7.E item5 = e7.E.a;
            return item5;
        }
        return object;
    }
}
