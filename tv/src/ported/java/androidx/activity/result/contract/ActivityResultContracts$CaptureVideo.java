package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public class ActivityResultContracts$CaptureVideo extends androidx.activity.result.contract.ActivityResultContract {
    public ActivityResultContracts$CaptureVideo() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, android.net.Uri input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        android.content.Intent intent = new android.content.Intent("android.media.action.VIDEO_CAPTURE");
        android.content.Intent intent2 = intent.putExtra("output", (android.os.Parcelable) input);
        kotlin.jvm.internal.p.e((Object) intent2, "Intent(MediaStore.ACTION\u2026tore.EXTRA_OUTPUT, input)");
        return intent2;
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        return this.createIntent(context, uri);
    }

    public final androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, android.net.Uri input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        return null;
    }

    public androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        return this.getSynchronousResult(context, uri);
    }

    public final Boolean parseResultTyped(int value, android.content.Intent intent) {
        if (value != -1) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object parseResult(int value, android.content.Intent intent) {
        Boolean item = this.parseResultTyped(value, intent);
        return item;
    }
}
