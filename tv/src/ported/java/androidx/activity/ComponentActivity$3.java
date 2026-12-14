package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$3 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.activity.ComponentActivity this$0;

    public ComponentActivity$3(androidx.activity.ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        if (event != event2) {
            return;
        }
        androidx.activity.ComponentActivity componentActivity = this.this$0;
        androidx.activity.contextaware.ContextAwareHelper contextAwareHelper = componentActivity.mContextAwareHelper;
        contextAwareHelper.clearAvailableContext();
        androidx.activity.ComponentActivity componentActivity2 = this.this$0;
        boolean flag = ((android.app.Activity) componentActivity2).isChangingConfigurations();
        if (flag) {
            androidx.activity.ComponentActivity componentActivity3 = this.this$0;
            androidx.activity.ComponentActivity$ReportFullyDrawnExecutor reportFullyDrawnExecutor = componentActivity3.mReportFullyDrawnExecutor;
            reportFullyDrawnExecutor.activityDestroyed();
            return;
        }
        androidx.activity.ComponentActivity componentActivity4 = this.this$0;
        androidx.lifecycle.ViewModelStore viewModelStore = componentActivity4.getViewModelStore();
        viewModelStore.clear();
        androidx.activity.ComponentActivity componentActivity5 = this.this$0;
        androidx.activity.ComponentActivity$ReportFullyDrawnExecutor reportFullyDrawnExecutor2 = componentActivity5.mReportFullyDrawnExecutor;
        reportFullyDrawnExecutor2.activityDestroyed();
    }
}
