package androidx.activity.result.contract;

/** ActivityResultContract.kt */
public abstract class ActivityResultContract {
    public ActivityResultContract() {}

    public abstract android.content.Intent createIntent(android.content.Context context, Object object);

    public androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, Object object) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        return null;
    }

    public abstract Object parseResult(int value, android.content.Intent intent);
}
