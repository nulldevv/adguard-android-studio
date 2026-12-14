package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
public final class WorkConstraintsTrackerKt {
    private static final String TAG;

    private WorkConstraintsTrackerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("WorkConstraintsTracker");
        kotlin.jvm.internal.p.e((Object) text, "tagWithPrefix(\"WorkConstraintsTracker\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.constraints.WorkConstraintsTrackerKt.TAG;
    }

    public static final X7.n0 listen(androidx.work.impl.constraints.WorkConstraintsTracker workConstraintsTracker, androidx.work.impl.model.WorkSpec spec, X7.D dispatcher, androidx.work.impl.constraints.OnConstraintsStateChangedListener listener) {
        kotlin.jvm.internal.p.f((Object) workConstraintsTracker, "<this>");
        kotlin.jvm.internal.p.f((Object) spec, "spec");
        kotlin.jvm.internal.p.f((Object) dispatcher, "dispatcher");
        kotlin.jvm.internal.p.f((Object) listener, "listener");
        X7.u item = X7.r0.b((X7.n0) null, 1, (Object) null);
        r6.g item2 = ((r6.a) dispatcher).plus((r6.g) item);
        X7.G item3 = X7.H.a(item2);
        androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1 item4 = new androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1(workConstraintsTracker, spec, listener, (r6.d) null);
        X7.g.b(item3, (r6.g) null, (X7.I) null, (kotlin.jvm.functions.Function2) item4, 3, (Object) null);
        return item;
    }
}
