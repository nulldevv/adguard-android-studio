package lowered.androidx.fragment.app;

/** androidx.fragment.app.Fragment$2 */
public final class Fragment$2 {
    /** Landroidx/fragment/app/Fragment; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.fragment.app.Fragment$2) self).this$0 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.Fragment$OnPreAttachedListener) self).$init(arg1);
        return;
    }

    /** onPreAttached()V */
    public static void onPreAttached(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment$2) self).this$0;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performAttach();
                    o0 = ((api.androidx.fragment.app.Fragment$2) self).this$0;
                    api.androidx.lifecycle.SavedStateHandleSupport.enableSavedStateHandles(o0);
                    o0 = ((api.androidx.fragment.app.Fragment$2) self).this$0;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "registryState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment$2) self).this$0;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mSavedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o1).performRestore(o0);
                    return;
            }
        }
    }
}
