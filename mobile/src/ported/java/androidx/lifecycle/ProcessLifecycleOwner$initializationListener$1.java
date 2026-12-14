package androidx.lifecycle;

/** ProcessLifecycleOwner.kt */
public final class ProcessLifecycleOwner$initializationListener$1 implements androidx.lifecycle.ReportFragment$ActivityInitializationListener {
    final androidx.lifecycle.ProcessLifecycleOwner this$0;

    public ProcessLifecycleOwner$initializationListener$1(androidx.lifecycle.ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    public void onCreate() {

    }

    public void onResume() {
        androidx.lifecycle.ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        processLifecycleOwner.activityResumed$lifecycle_process_release();
    }

    public void onStart() {
        androidx.lifecycle.ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        processLifecycleOwner.activityStarted$lifecycle_process_release();
    }
}
