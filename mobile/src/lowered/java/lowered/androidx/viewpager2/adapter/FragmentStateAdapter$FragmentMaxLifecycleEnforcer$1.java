package lowered.androidx.viewpager2.adapter;

/** androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1 */
public final class FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1 {
    /** Landroidx/viewpager2/adapter/FragmentStateAdapter$FragmentMaxLifecycleEnforcer; */
    public Object this$1;

    /** <init>(Landroidx/viewpager2/adapter/FragmentStateAdapter$FragmentMaxLifecycleEnforcer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1) self).this$1 = arg1;
        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) self).$init();
        return;
    }

    /** onPageScrollStateChanged(I)V */
    public static void onPageScrollStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1) self).this$1;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) oA1).updateFragmentMaxLifecycle(i0);
        return;
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1) self).this$1;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) oA1).updateFragmentMaxLifecycle(i0);
        return;
    }
}
