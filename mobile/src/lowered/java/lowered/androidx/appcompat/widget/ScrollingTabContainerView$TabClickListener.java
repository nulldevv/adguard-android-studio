package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener */
public final class ScrollingTabContainerView$TabClickListener {
    /** Landroidx/appcompat/widget/ScrollingTabContainerView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ScrollingTabContainerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.class);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) o0).getTab();
                    ((api.androidx.appcompat.app.ActionBar$Tab) o0).select();
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener) self).this$0;
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).mTabLayout;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener) self).this$0;
                    o3 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) o3).mTabLayout;
                    o3 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    if (o3 != arg1) { block = 4; continue; }
                case 3:
                    i4 = 1;
                    block = 5; continue;
                case 4:
                    i4 = i1;
                case 5:
                    ((api.android.view.View) o3).setSelected(i4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}
