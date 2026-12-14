package lowered.androidx.fragment.app;

/** androidx.fragment.app.Fragment$9 */
public final class Fragment$9 {
    /** Landroidx/fragment/app/Fragment; */
    public Object this$0;
    /** Landroidx/activity/result/ActivityResultCallback; */
    public Object val$callback;
    /** Landroidx/activity/result/contract/ActivityResultContract; */
    public Object val$contract;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object val$ref;
    /** Landroidx/arch/core/util/Function; */
    public Object val$registryProvider;

    /** <init>(Landroidx/fragment/app/Fragment;Landroidx/arch/core/util/Function;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.fragment.app.Fragment$9) self).this$0 = arg1;
        ((api.androidx.fragment.app.Fragment$9) self).val$registryProvider = arg2;
        ((api.androidx.fragment.app.Fragment$9) self).val$ref = arg3;
        ((api.androidx.fragment.app.Fragment$9) self).val$contract = arg4;
        ((api.androidx.fragment.app.Fragment$9) self).val$callback = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.Fragment$OnPreAttachedListener) self).$init(arg1);
        return;
    }

    /** onPreAttached()V */
    public static void onPreAttached(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        o0 = ((api.androidx.fragment.app.Fragment$9) self).this$0;
        o0 = ((api.androidx.fragment.app.Fragment) o0).generateActivityResultKey();
        o1 = ((api.androidx.fragment.app.Fragment$9) self).val$registryProvider;
        i2 = 0;
        o2 = null;
        o1 = ((api.androidx.arch.core.util.Function) o1).apply(o2);
        o1 = bridge.Runtime.cast(o1, api.androidx.activity.result.ActivityResultRegistry.class);
        o2 = ((api.androidx.fragment.app.Fragment$9) self).val$ref;
        o3 = ((api.androidx.fragment.app.Fragment$9) self).this$0;
        o4 = ((api.androidx.fragment.app.Fragment$9) self).val$contract;
        o5 = ((api.androidx.fragment.app.Fragment$9) self).val$callback;
        o0 = ((api.androidx.activity.result.ActivityResultRegistry) o1).register(o0, o3, o4, o5);
        ((api.java.util.concurrent.atomic.AtomicReference) o2).set(o0);
        return;
    }
}
