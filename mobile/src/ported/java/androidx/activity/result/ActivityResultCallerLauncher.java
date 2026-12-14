package androidx.activity.result;

/** ActivityResultCaller.kt */
public final class ActivityResultCallerLauncher extends androidx.activity.result.ActivityResultLauncher {
    private final androidx.activity.result.contract.ActivityResultContract callerContract;
    private final Object callerInput;
    private final androidx.activity.result.ActivityResultLauncher launcher;
    private final e7.g resultContract$delegate;

    public ActivityResultCallerLauncher(androidx.activity.result.ActivityResultLauncher activityResultLauncher, androidx.activity.result.contract.ActivityResultContract activityResultContract, Object object) {
        super();
        this.launcher = activityResultLauncher;
        this.callerContract = activityResultContract;
        this.callerInput = object;
        androidx.activity.result.ActivityResultCallerLauncher$resultContract$2 item = new androidx.activity.result.ActivityResultCallerLauncher$resultContract$2(this);
        e7.g item2 = e7.h.b((t7.a) item);
        this.resultContract$delegate = item2;
    }

    public final androidx.activity.result.contract.ActivityResultContract getCallerContract() {
        return this.callerContract;
    }

    public final Object getCallerInput() {
        return this.callerInput;
    }

    public androidx.activity.result.contract.ActivityResultContract getContract() {
        return this.getResultContract();
    }

    public final androidx.activity.result.ActivityResultLauncher getLauncher() {
        return this.launcher;
    }

    public final androidx.activity.result.contract.ActivityResultContract getResultContract() {
        e7.g item = this.resultContract$delegate;
        Object object = item.getValue();
        return (androidx.activity.result.contract.ActivityResultContract) object;
    }

    public void launch(e7.E item, androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        androidx.activity.result.ActivityResultLauncher activityResultLauncher = this.launcher;
        Object object = this.callerInput;
        activityResultLauncher.launch(object, activityOptionsCompat);
    }

    public void launch(Object object, androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        e7.E item = (e7.E) object;
        this.launch(item, activityOptionsCompat);
    }

    public void unregister() {
        androidx.activity.result.ActivityResultLauncher activityResultLauncher = this.launcher;
        activityResultLauncher.unregister();
    }
}
