package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$RequestPermission) */
public final class ActivityResultContracts$RequestPermission {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestPermission) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object createIntent2(Object self, Object context, Object input) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, context);
        context = api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions.Companion;
        input = new api.java.lang.String[] {(api.java.lang.String) input};
        context = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions$Companion) context).createIntent$activity_release(input);
        return context;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestPermission) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/String;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult2(Object self, Object context, Object input) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    iA1 = api.androidx.core.content.ContextCompat.checkSelfPermission(context, input);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    context = api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult.$allocate();
                    input = api.java.lang.Boolean.TRUE;
                    ((api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult) context).$init(input);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    return context;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Boolean; */
    public static Object parseResult(Object self, int resultCode, Object intent) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (intent == null) { block = 10; continue; }
                case 1:
                    i0 = -1;
                    if (resultCode == i0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    oA1 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";
                    oA1 = ((api.android.content.Intent) intent).getIntArrayExtra(oA1);
                    iA2 = 0;
                    intent = null;
                    if (oA1 == null) { block = 9; continue; }
                case 4:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    i1 = iA2;
                case 5:
                    if (i1 >= i0) { block = 9; continue; }
                case 6:
                    i2 = ((int[]) oA1)[i1];
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    iA2 = 1;
                    block = 9; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    oA1 = api.java.lang.Boolean.valueOf(iA2);
                    return oA1;
                case 10:
                    oA1 = api.java.lang.Boolean.FALSE;
                    return oA1;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestPermission) self).parseResult(arg1, arg2);
        return oA1;
    }
}
