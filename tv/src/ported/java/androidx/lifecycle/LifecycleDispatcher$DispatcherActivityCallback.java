package androidx.lifecycle;

/** LifecycleDispatcher.kt */
public final class LifecycleDispatcher$DispatcherActivityCallback extends androidx.lifecycle.EmptyActivityLifecycleCallbacks {
    public LifecycleDispatcher$DispatcherActivityCallback() {
        super();
    }

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        androidx.lifecycle.ReportFragment$Companion companion = androidx.lifecycle.ReportFragment.Companion;
        companion.injectIfNeededIn(activity);
    }
}
