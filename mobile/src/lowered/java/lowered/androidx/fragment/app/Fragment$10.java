package lowered.androidx.fragment.app;

/** androidx.fragment.app.Fragment$10 */
public final class Fragment$10 {
    /** Landroidx/fragment/app/Fragment; */
    public Object this$0;
    /** Landroidx/activity/result/contract/ActivityResultContract; */
    public Object val$contract;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object val$ref;

    /** <init>(Landroidx/fragment/app/Fragment;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/activity/result/contract/ActivityResultContract;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.fragment.app.Fragment$10) self).this$0 = arg1;
        ((api.androidx.fragment.app.Fragment$10) self).val$ref = arg2;
        ((api.androidx.fragment.app.Fragment$10) self).val$contract = arg3;
        ((api.androidx.activity.result.ActivityResultLauncher) self).$init();
        return;
    }

    /** getContract()Landroidx/activity/result/contract/ActivityResultContract; */
    public static Object getContract(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment$10) self).val$contract;
        return o0;
    }

    /** launch(Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V */
    public static void launch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment$10) self).val$ref;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResultLauncher.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.activity.result.ActivityResultLauncher) o0).launch(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Operation cannot be started before fragment is in created state";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregister()V */
    public static void unregister(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment$10) self).val$ref;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResultLauncher.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.activity.result.ActivityResultLauncher) o0).unregister();
                case 2:
                    return;
            }
        }
    }
}
