package lowered.androidx.activity.result.contract;

/** androidx.activity.result.contract.ActivityResultContracts$CreateDocument */
public final class ActivityResultContracts$CreateDocument {
    public String mimeType;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "*/*";
        ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "mimeType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).mimeType = arg1;
        return;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "input";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.android.content.Intent.$allocate();
        o0 = "android.intent.action.CREATE_DOCUMENT";
        ((api.android.content.Intent) arg1).$init(o0);
        o0 = ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).mimeType;
        arg1 = ((api.android.content.Intent) arg1).setType(o0);
        o0 = "android.intent.extra.TITLE";
        arg1 = ((api.android.content.Intent) arg1).putExtra$2(o0, arg2);
        arg2 = "Intent(Intent.ACTION_CRE\u2026ntent.EXTRA_TITLE, input)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/String;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "input";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Landroid/net/Uri; */
    public static Object parseResult(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = o1;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.content.Intent) arg2).getData();
                case 5:
                    return o1;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) self).parseResult(arg1, arg2);
        return oA1;
    }
}
