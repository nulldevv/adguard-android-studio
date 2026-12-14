package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter */
public final class ScrollingTabContainerView$TabAdapter {
    /** Landroidx/appcompat/widget/ScrollingTabContainerView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ScrollingTabContainerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).this$0 = arg1;
        ((api.android.widget.BaseAdapter) self).$init();
        return;
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).this$0;
        o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).mTabLayout;
        i0 = ((api.android.view.ViewGroup) o0).getChildCount();
        return i0;
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).this$0;
        o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).mTabLayout;
        oA1 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.class);
        oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) oA1).getTab();
        return oA1;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg1;
        return l0;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).this$0;
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).getItem(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.ActionBar$Tab.class);
                    iA3 = 1;
                    arg2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) arg2).createTabView(oA1, iA3);
                    block = 3; continue;
                case 2:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.class);
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) self).getItem(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.ActionBar$Tab.class);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) arg3).bindTab(oA1);
                case 3:
                    return arg2;
            }
        }
    }
}
