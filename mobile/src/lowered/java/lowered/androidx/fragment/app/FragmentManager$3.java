package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentManager$3 */
public final class FragmentManager$3 {
    /** Landroidx/fragment/app/FragmentManager; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager$3) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentFactory) self).$init();
        return;
    }

    /** instantiate(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object instantiate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg1 = ((api.androidx.fragment.app.FragmentManager$3) self).this$0;
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).getHost();
        o0 = ((api.androidx.fragment.app.FragmentManager$3) self).this$0;
        o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
        o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.fragment.app.FragmentContainer) arg1).instantiate(o0, arg2, o1);
        return arg1;
    }
}
