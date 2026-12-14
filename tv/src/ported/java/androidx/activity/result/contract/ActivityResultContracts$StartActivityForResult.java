package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public final class ActivityResultContracts$StartActivityForResult extends androidx.activity.result.contract.ActivityResultContract {
    public static final androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult$Companion Companion;
    public static final String EXTRA_ACTIVITY_OPTIONS_BUNDLE = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";

    static {
        androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult$Companion companion = new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public ActivityResultContracts$StartActivityForResult() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, android.content.Intent input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        return input;
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        android.content.Intent intent = (android.content.Intent) object;
        return this.createIntent(context, intent);
    }

    public androidx.activity.result.ActivityResult parseResultTyped(int value, android.content.Intent intent) {
        return new androidx.activity.result.ActivityResult(value, intent);
    }

    public Object parseResult(int value, android.content.Intent intent) {
        androidx.activity.result.ActivityResult activityResult = this.parseResultTyped(value, intent);
        return activityResult;
    }
}
