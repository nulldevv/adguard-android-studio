package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
public final class WorkConstraintsTrackerKt {
    private static final String TAG;

    private WorkConstraintsTrackerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("WorkConstraintsTracker");
        kotlin.jvm.internal.p.f((Object) text, "tagWithPrefix(\"WorkConstraintsTracker\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.constraints.WorkConstraintsTrackerKt.TAG;
    }

    public static final P8.n0 listen(androidx.work.impl.constraints.WorkConstraintsTracker workConstraintsTracker, androidx.work.impl.model.WorkSpec spec, P8.D dispatcher, androidx.work.impl.constraints.OnConstraintsStateChangedListener listener) {
        kotlin.jvm.internal.p.g((Object) workConstraintsTracker, "<this>");
        kotlin.jvm.internal.p.g((Object) spec, "spec");
        kotlin.jvm.internal.p.g((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        P8.u item = P8.r0.b((P8.n0) null, 1, (Object) null);
        j7.g item2 = ((j7.a) dispatcher).plus((j7.g) item);
        P8.G item3 = P8.H.a(item2);
        androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1 item4 = new androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1(workConstraintsTracker, spec, listener, (j7.d) null);
        P8.g.b(item3, (j7.g) null, (P8.I) null, (kotlin.jvm.functions.Function2) item4, 3, (Object) null);
        return item;
    }
}
