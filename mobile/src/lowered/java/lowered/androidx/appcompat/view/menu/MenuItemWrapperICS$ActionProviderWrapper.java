package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper */
public final class MenuItemWrapperICS$ActionProviderWrapper {
    /** Landroid/view/ActionProvider; */
    public Object mInner;
    /** Landroidx/core/view/ActionProvider$VisibilityListener; */
    public Object mListener;
    /** Landroidx/appcompat/view/menu/MenuItemWrapperICS; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/menu/MenuItemWrapperICS;Landroid/content/Context;Landroid/view/ActionProvider;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).this$0 = arg1;
        ((api.androidx.core.view.ActionProvider) self).$init(arg2);
        ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner = arg3;
        return;
    }

    /** access$000(Landroidx/appcompat/view/menu/MenuItemWrapperICS$ActionProviderWrapper;)Landroid/view/ActionProvider; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) arg1).mInner;
        return arg1;
    }

    /** hasSubMenu()Z */
    public static int hasSubMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        i0 = ((api.android.view.ActionProvider) o0).hasSubMenu();
        return i0;
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        i0 = ((api.android.view.ActionProvider) o0).isVisible();
        return i0;
    }

    /** onActionProviderVisibilityChanged(Z)V */
    public static void onActionProviderVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ActionProvider$VisibilityListener) o0).onActionProviderVisibilityChanged(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onCreateActionView()Landroid/view/View; */
    public static Object onCreateActionView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        o0 = ((api.android.view.ActionProvider) o0).onCreateActionView();
        return o0;
    }

    /** onCreateActionView(Landroid/view/MenuItem;)Landroid/view/View; */
    public static Object onCreateActionView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        arg1 = ((api.android.view.ActionProvider) o0).onCreateActionView(arg1);
        return arg1;
    }

    /** onPerformDefaultAction()Z */
    public static int onPerformDefaultAction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        i0 = ((api.android.view.ActionProvider) o0).onPerformDefaultAction();
        return i0;
    }

    /** onPrepareSubMenu(Landroid/view/SubMenu;)V */
    public static void onPrepareSubMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        o1 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).this$0;
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) o1).getSubMenuWrapper(arg1);
        ((api.android.view.ActionProvider) o0).onPrepareSubMenu(arg1);
        return;
    }

    /** overridesItemVisibility()Z */
    public static int overridesItemVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        i0 = ((api.android.view.ActionProvider) o0).overridesItemVisibility();
        return i0;
    }

    /** refreshVisibility()V */
    public static void refreshVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
        ((api.android.view.ActionProvider) o0).refreshVisibility();
        return;
    }

    /** setVisibilityListener(Landroidx/core/view/ActionProvider$VisibilityListener;)V */
    public static void setVisibilityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mListener = arg1;
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) self).mInner;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.android.view.ActionProvider) o0).setVisibilityListener(arg1);
                    return;
            }
        }
    }
}
