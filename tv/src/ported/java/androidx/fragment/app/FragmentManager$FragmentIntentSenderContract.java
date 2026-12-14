package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$FragmentIntentSenderContract extends androidx.activity.result.contract.ActivityResultContract {
    public FragmentManager$FragmentIntentSenderContract() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, androidx.activity.result.IntentSenderRequest intentSenderRequest) {
        android.content.Intent intent = new android.content.Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        android.content.Intent intent2 = intentSenderRequest.getFillInIntent();
        if (intent2 == null) {
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (android.os.Parcelable) intentSenderRequest);
            boolean flag = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag) {
                return intent;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CreateIntent created the following intent: ");
            stringBuilder.append((Object) intent);
            String text = stringBuilder.toString();
            android.util.Log.v("FragmentManager", text);
            return intent;
        }
        android.os.Bundle bundle = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        if (bundle == null) {
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (android.os.Parcelable) intentSenderRequest);
            boolean flag2 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag2) {
                return intent;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreateIntent created the following intent: ");
            stringBuilder2.append((Object) intent);
            String text2 = stringBuilder2.toString();
            android.util.Log.v("FragmentManager", text2);
            return intent;
        }
        intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        boolean flag3 = intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false);
        if (!flag3) {
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (android.os.Parcelable) intentSenderRequest);
            boolean flag4 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
            if (!flag4) {
                return intent;
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("CreateIntent created the following intent: ");
            stringBuilder3.append((Object) intent);
            String text3 = stringBuilder3.toString();
            android.util.Log.v("FragmentManager", text3);
            return intent;
        }
        android.content.IntentSender intentSender = intentSenderRequest.getIntentSender();
        androidx.activity.result.IntentSenderRequest$Builder builder = new androidx.activity.result.IntentSenderRequest$Builder(intentSender);
        androidx.activity.result.IntentSenderRequest$Builder builder2 = builder.setFillInIntent((android.content.Intent) null);
        int value = intentSenderRequest.getFlagsValues();
        int value2 = intentSenderRequest.getFlagsMask();
        androidx.activity.result.IntentSenderRequest$Builder builder3 = builder2.setFlags(value, value2);
        androidx.activity.result.IntentSenderRequest intentSenderRequest2 = builder3.build();
        intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", (android.os.Parcelable) intentSenderRequest2);
        boolean flag5 = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
        if (!flag5) {
            return intent;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("CreateIntent created the following intent: ");
        stringBuilder4.append((Object) intent);
        String text4 = stringBuilder4.toString();
        android.util.Log.v("FragmentManager", text4);
        return intent;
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
