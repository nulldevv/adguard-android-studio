package lowered.androidx.activity.result;

/** androidx.activity.result.ActivityResultRegistry$2 */
public final class ActivityResultRegistry$2 {
    /** Landroidx/activity/result/ActivityResultRegistry; */
    public Object this$0;
    /** Landroidx/activity/result/contract/ActivityResultContract; */
    public Object val$contract;
    public String val$key;

    /** <init>(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Landroidx/activity/result/contract/ActivityResultContract;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0 = arg1;
        ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$key = arg2;
        ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$contract = arg3;
        ((api.androidx.activity.result.ActivityResultLauncher) self).$init();
        return;
    }

    /** getContract()Landroidx/activity/result/contract/ActivityResultContract; */
    public static Object getContract(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$contract;
        return o0;
    }

    /** launch(Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V */
    public static void launch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0;
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) o0).mKeyToRc;
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$key;
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0;
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) o1).mLaunchedKeys;
                    o2 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$key;
                    ((api.java.util.ArrayList) o1).add(o2);
                case 2:
                    try {
                        o1 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0;
                        i0 = ((api.java.lang.Integer) o0).intValue();
                        o2 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$contract;
                        ((api.androidx.activity.result.ActivityResultRegistry) o1).onLaunch(i0, o2, arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0;
                    arg2 = ((api.androidx.activity.result.ActivityResultRegistry) arg2).mLaunchedKeys;
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$key;
                    ((api.java.util.ArrayList) arg2).remove(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Attempting to launch an unregistered ActivityResultLauncher with contract ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$contract;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " and input ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ". You must ensure the ActivityResultLauncher is registered before calling launch().";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** unregister()V */
    public static void unregister(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).this$0;
        o1 = ((api.androidx.activity.result.ActivityResultRegistry$2) self).val$key;
        ((api.androidx.activity.result.ActivityResultRegistry) o0).unregister(o1);
        return;
    }
}
