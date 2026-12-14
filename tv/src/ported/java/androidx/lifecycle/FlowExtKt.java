package androidx.lifecycle;

/** FlowExt.kt */
public final class FlowExtKt {
    private FlowExtKt() {}

    public static final a8.e flowWithLifecycle(a8.e item, androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.Lifecycle$State minActiveState) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) minActiveState, "minActiveState");
        androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 item2 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1(lifecycle, minActiveState, item, (r6.d) null);
        return a8.g.c((kotlin.jvm.functions.Function2) item2);
    }

    public static a8.e flowWithLifecycle$default(a8.e item, androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.Lifecycle$State state, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return androidx.lifecycle.FlowExtKt.flowWithLifecycle(item, lifecycle, state);
        }
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.STARTED;
        return androidx.lifecycle.FlowExtKt.flowWithLifecycle(item, lifecycle, state2);
    }
}
