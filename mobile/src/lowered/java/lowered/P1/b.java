package lowered.P1;

/** R8$$SyntheticClass (P1.b) */
public final class b {
    /** Lcom/adguard/android/ui/fragment/ApplySettingsFragment; */
    public Object e;
    /** Lj/b; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lj/b;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P1.b) self).e = arg1;
        ((api.P1.b) self).i = arg2;
        ((api.P1.b) self).j = arg3;
        ((api.P1.b) self).k = arg4;
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.P1.b) self).e;
        o1 = ((api.P1.b) self).i;
        o2 = ((api.P1.b) self).j;
        o3 = ((api.P1.b) self).k;
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.x(o0, o1, o2, o3, arg1);
        return;
    }
}
