package androidx.core.app;

/** ActivityRecreator.java */
final class ActivityRecreator$LifecycleCheckCallbacks implements android.app.Application.ActivityLifecycleCallbacks {
    Object currentlyRecreatingToken;
    private android.app.Activity mActivity;
    private boolean mDestroyed;
    private final int mRecreatingHashCode;
    private boolean mStarted;
    private boolean mStopQueued;

    public ActivityRecreator$LifecycleCheckCallbacks(android.app.Activity activity) {
        this.mStarted = false;
        this.mDestroyed = false;
        this.mStopQueued = false;
        this.mActivity = activity;
        int value = activity.hashCode();
        this.mRecreatingHashCode = value;
    }

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityDestroyed(android.app.Activity activity) {
        android.app.Activity activity2 = this.mActivity;
        if (activity2 != activity) {
            return;
        }
        this.mActivity = null;
        this.mDestroyed = true;
    }

    public void onActivityPaused(android.app.Activity activity) {
        boolean flag = this.mDestroyed;
        if (!flag) {
            return;
        }
        boolean flag2 = this.mStopQueued;
        if (flag2) {
            return;
        }
        boolean flag3 = this.mStarted;
        if (flag3) {
            return;
        }
        Object object = this.currentlyRecreatingToken;
        int value = this.mRecreatingHashCode;
        boolean flag4 = androidx.core.app.ActivityRecreator.queueOnStopIfNecessary(object, value, activity);
        if (!flag4) {
            return;
        }
        this.mStopQueued = true;
        this.currentlyRecreatingToken = null;
    }

    public void onActivityResumed(android.app.Activity activity) {

    }

    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityStarted(android.app.Activity activity) {
        android.app.Activity activity2 = this.mActivity;
        if (activity2 != activity) {
            return;
        }
        this.mStarted = true;
    }

    public void onActivityStopped(android.app.Activity activity) {

    }
}
