package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public class ActivityResultContracts$GetMultipleContents extends androidx.activity.result.contract.ActivityResultContract {
    public static final androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion Companion;

    static {
        androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion companion = new androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public ActivityResultContracts$GetMultipleContents() {
        super();
    }

    public android.content.Intent createIntent(android.content.Context context, Object object) {
        String text = (String) object;
        return this.createIntent(context, text);
    }

    public android.content.Intent createIntent(android.content.Context context, String input) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) input, "input");
        android.content.Intent intent = new android.content.Intent("android.intent.action.GET_CONTENT");
        android.content.Intent intent2 = intent.addCategory("android.intent.category.OPENABLE");
        android.content.Intent intent3 = intent2.setType(input);
        android.content.Intent intent4 = intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        kotlin.jvm.internal.p.e((Object) intent4, "Intent(Intent.ACTION_GET\u2026TRA_ALLOW_MULTIPLE, true)");
        return intent4;
    }

    public androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, Object object) {
        String text = (String) object;
        return this.getSynchronousResult(context, text);
    }

    public final androidx.activity.result.contract.ActivityResultContract$SynchronousResult getSynchronousResult(android.content.Context context, String input) {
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
