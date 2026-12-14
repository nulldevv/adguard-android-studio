package lowered.androidx.viewpager2.adapter;

/** androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2 */
public final class FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2 {
    /** Landroidx/viewpager2/adapter/FragmentStateAdapter$FragmentMaxLifecycleEnforcer; */
    public Object this$1;

    /** <init>(Landroidx/viewpager2/adapter/FragmentStateAdapter$FragmentMaxLifecycleEnforcer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2) self).this$1 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$DataSetChangeObserver) self).$init(arg1);
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2) self).this$1;
        i1 = 1;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) o0).updateFragmentMaxLifecycle(i1);
        return;
    }
}
