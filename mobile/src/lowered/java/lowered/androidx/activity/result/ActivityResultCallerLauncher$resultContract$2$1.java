package lowered.androidx.activity.result;

/** ActivityResultCaller.kt (androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) */
public final class ActivityResultCallerLauncher$resultContract$2$1 {
    /** Landroidx/activity/result/ActivityResultCallerLauncher; */
    public Object this$0;

    /** <init>(Landroidx/activity/result/ActivityResultCallerLauncher;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0 = arg1;
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** createIntent(Landroid/content/Context;Le7/E;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object context, Object input) throws Throwable {
        Object o0 = null;
        input = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        input = ((api.androidx.activity.result.ActivityResultCallerLauncher) input).getCallerContract();
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher) o0).getCallerInput();
        context = ((api.androidx.activity.result.contract.ActivityResultContract) input).createIntent(context, o0);
        return context;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.e7.Unit.class);
        arg1 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult(Object self, int resultCode, Object intent) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher) o0).getCallerContract();
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContract) o0).parseResult(resultCode, intent);
        return oA1;
    }
}
