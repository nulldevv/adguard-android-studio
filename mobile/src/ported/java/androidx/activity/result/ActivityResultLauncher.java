package androidx.activity.result;

/** ActivityResultLauncher.java */
public abstract class ActivityResultLauncher {
    public ActivityResultLauncher() {}

    public abstract androidx.activity.result.contract.ActivityResultContract getContract();

    public void launch(Object object) {
        this.launch(object, (androidx.core.app.ActivityOptionsCompat) null);
    }

    public abstract void launch(Object object, androidx.core.app.ActivityOptionsCompat activityOptionsCompat);

    public abstract void unregister();
}
