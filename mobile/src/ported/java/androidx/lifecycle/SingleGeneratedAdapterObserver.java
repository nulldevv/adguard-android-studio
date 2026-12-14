package androidx.lifecycle;

/** SingleGeneratedAdapterObserver.kt */
public final class SingleGeneratedAdapterObserver implements androidx.lifecycle.LifecycleEventObserver {
    private final androidx.lifecycle.GeneratedAdapter generatedAdapter;

    public SingleGeneratedAdapterObserver(androidx.lifecycle.GeneratedAdapter generatedAdapter) {
        kotlin.jvm.internal.p.g((Object) generatedAdapter, "generatedAdapter");
        this.generatedAdapter = generatedAdapter;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.GeneratedAdapter generatedAdapter2 = this.generatedAdapter;
        generatedAdapter2.callMethods(source, event, false, (androidx.lifecycle.MethodCallsLogger) null);
        androidx.lifecycle.GeneratedAdapter generatedAdapter3 = this.generatedAdapter;
        generatedAdapter3.callMethods(source, event, true, (androidx.lifecycle.MethodCallsLogger) null);
    }
}
