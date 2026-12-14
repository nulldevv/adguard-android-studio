package lowered.androidx.activity.result;

/** androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1 */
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
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        arg2 = ((api.androidx.activity.result.ActivityResultCallerLauncher) arg2).getCallerContract();
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher) o0).getCallerInput();
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContract) arg2).createIntent(arg1, o0);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.e7.E.class);
        arg1 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1) self).this$0;
        o0 = ((api.androidx.activity.result.ActivityResultCallerLauncher) o0).getCallerContract();
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContract) o0).parseResult(arg1, arg2);
        return oA1;
    }
}
