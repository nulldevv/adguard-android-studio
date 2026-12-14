package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public final class ActivityResultContracts$RequestMultiplePermissions$Companion {
    private ActivityResultContracts$RequestMultiplePermissions$Companion() {}

    public ActivityResultContracts$RequestMultiplePermissions$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final android.content.Intent createIntent$activity_release(String[] input) {
        kotlin.jvm.internal.p.g((Object) input, "input");
        android.content.Intent intent = new android.content.Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS");
        android.content.Intent intent2 = intent.putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
        kotlin.jvm.internal.p.f((Object) intent2, "Intent(ACTION_REQUEST_PE\u2026EXTRA_PERMISSIONS, input)");
        return intent2;
    }
}
