package androidx.lifecycle;

/** EmptyActivityLifecycleCallbacks.kt */
public class EmptyActivityLifecycleCallbacks implements android.app.Application.ActivityLifecycleCallbacks {
    public EmptyActivityLifecycleCallbacks() {}

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void onActivityDestroyed(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void onActivityPaused(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void onActivityResumed(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle outState) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) outState, "outState");
    }

    public void onActivityStarted(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void onActivityStopped(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }
}
