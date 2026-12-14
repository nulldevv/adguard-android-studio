package androidx.core.app;

/** JobIntentService.java */
final class JobIntentService$CompatWorkItem implements androidx.core.app.JobIntentService$GenericWorkItem {
    final android.content.Intent mIntent;
    final int mStartId;
    final androidx.core.app.JobIntentService this$0;

    public JobIntentService$CompatWorkItem(androidx.core.app.JobIntentService jobIntentService, android.content.Intent intent, int value) {
        this.this$0 = jobIntentService;
        this.mIntent = intent;
        this.mStartId = value;
    }

    public void complete() {
        androidx.core.app.JobIntentService jobIntentService = this.this$0;
        int value = this.mStartId;
        ((android.app.Service) jobIntentService).stopSelf(value);
    }

    public android.content.Intent getIntent() {
        return this.mIntent;
    }
}
