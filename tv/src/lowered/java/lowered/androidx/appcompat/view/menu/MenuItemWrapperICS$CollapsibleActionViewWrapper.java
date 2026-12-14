package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper */
public final class MenuItemWrapperICS$CollapsibleActionViewWrapper {
    /** Landroid/view/CollapsibleActionView; */
    public Object mWrappedView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.FrameLayout) self).$init(o0);
        o0 = arg1;
        o0 = bridge.Runtime.cast(o0, api.android.view.CollapsibleActionView.class);
        ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) self).mWrappedView = o0;
        ((api.android.view.ViewGroup) self).addView(arg1);
        return;
    }

    /** getWrappedView()Landroid/view/View; */
    public static Object getWrappedView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) self).mWrappedView;
        o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
        return o0;
    }

    /** onActionViewCollapsed()V */
    public static void onActionViewCollapsed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) self).mWrappedView;
        ((api.android.view.CollapsibleActionView) o0).onActionViewCollapsed();
        return;
    }

    /** onActionViewExpanded()V */
    public static void onActionViewExpanded(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) self).mWrappedView;
        ((api.android.view.CollapsibleActionView) o0).onActionViewExpanded();
        return;
    }
}
