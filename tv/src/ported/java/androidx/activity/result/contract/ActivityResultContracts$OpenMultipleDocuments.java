package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public class ActivityResultContracts$OpenMultipleDocuments extends androidx.activity.result.contract.ActivityResultContract {
    public ActivityResultContracts$OpenMultipleDocuments() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        String[] array = (String[]) object;
        return this.createIntent(context, array);
    }

    public android.content.Intent createIntent(android.content.Context context, String[] input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        android.content.Intent intent = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        android.content.Intent intent2 = intent.putExtra("android.intent.extra.MIME_TYPES", input);
        android.content.Intent intent3 = intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        android.content.Intent intent4 = intent3.setType("*/*");
        kotlin.jvm.internal.p.e((Object) intent4, "Intent(Intent.ACTION_OPE\u2026          .setType(\"*/*\")");
        return intent4;
    }

    public androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, Object object) {
        String[] array = (String[]) object;
        return this.getSynchronousResult(context, array);
    }

    public final androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, String[] input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        return null;
    }

    public Object parseResult(int value, android.content.Intent intent) {
        java.util.List list = this.parseResultTyped(value, intent);
        return list;
    }

    public final java.util.List parseResultTyped(int value, android.content.Intent intent) {
        if (value != -1) {
            if (0 == 0) {
                return n6.q.m();
            }
            androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion companion = androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents.Companion;
            java.util.List list = companion.getClipDataUris$activity_release((android.content.Intent) null);
            if (list == null) {
                return n6.q.m();
            }
            return list;
        }
        if (intent == null) {
            return n6.q.m();
        }
        androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion companion2 = androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents.Companion;
        java.util.List list2 = companion2.getClipDataUris$activity_release(intent);
        if (list2 == null) {
            return n6.q.m();
        }
        return list2;
    }
}
