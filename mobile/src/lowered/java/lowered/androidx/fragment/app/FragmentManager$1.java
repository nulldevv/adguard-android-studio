package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentManager$1 */
public final class FragmentManager$1 {
    /** Landroidx/fragment/app/FragmentManager; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/FragmentManager;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager$1) self).this$0 = arg1;
        ((api.androidx.activity.OnBackPressedCallback) self).$init(arg2);
        return;
    }

    /** handleOnBackPressed()V */
    public static void handleOnBackPressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager$1) self).this$0;
        ((api.androidx.fragment.app.FragmentManager) o0).handleOnBackPressed();
        return;
    }
}
