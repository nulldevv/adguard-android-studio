package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public final class ActivityResultContracts$StartIntentSenderForResult extends androidx.activity.result.contract.ActivityResultContract {
    public static final String ACTION_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";
    public static final androidx.activity.result.contract.ActivityResultContracts$StartIntentSenderForResult$Companion Companion;
    public static final String EXTRA_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";
    public static final String EXTRA_SEND_INTENT_EXCEPTION = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION";

    static {
        androidx.activity.result.contract.ActivityResultContracts$StartIntentSenderForResult$Companion companion = new androidx.activity.result.contract.ActivityResultContracts$StartIntentSenderForResult$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public ActivityResultContracts$StartIntentSenderForResult() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, androidx.activity.result.IntentSenderRequest input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        android.content.Intent intent = new android.content.Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        android.content.Intent intent2 = intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (android.os.Parcelable) input);
        kotlin.jvm.internal.p.e((Object) intent2, "Intent(ACTION_INTENT_SEN\u2026NT_SENDER_REQUEST, input)");
        return intent2;
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        androidx.activity.result.IntentSenderRequest intentSenderRequest = (androidx.activity.result.IntentSenderRequest) object;
        return this.createIntent(context, intentSenderRequest);
    }

    public androidx.activity.result.ActivityResult parseResultTyped(int value, android.content.Intent intent) {
        return new androidx.activity.result.ActivityResult(value, intent);
    }

    public Object parseResult(int value, android.content.Intent intent) {
        androidx.activity.result.ActivityResult activityResult = this.parseResultTyped(value, intent);
        return activityResult;
    }
}
