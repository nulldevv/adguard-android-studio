package lowered.androidx.viewpager2.adapter;

/** androidx.viewpager2.adapter.FragmentStateAdapter$3 */
public final class FragmentStateAdapter$3 {
    /** Landroidx/viewpager2/adapter/FragmentStateAdapter; */
    public Object this$0;
    /** Landroid/widget/FrameLayout; */
    public Object val$container;
    /** Landroidx/fragment/app/Fragment; */
    public Object val$fragment;

    /** <init>(Landroidx/viewpager2/adapter/FragmentStateAdapter;Landroidx/fragment/app/Fragment;Landroid/widget/FrameLayout;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).this$0 = arg1;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).val$fragment = arg2;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).val$container = arg3;
        ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) self).$init();
        return;
    }

    /** onFragmentViewCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onFragmentViewCreated(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).val$fragment;
                    if (arg2 != arg4) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.FragmentManager) arg1).unregisterFragmentLifecycleCallbacks(self);
                    arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).this$0;
                    arg2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) self).val$container;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) arg1).addViewToContainer(arg3, arg2);
                case 2:
                    return;
            }
        }
    }
}
