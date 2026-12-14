package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.NavigationSubMenu */
public final class NavigationSubMenu {

    /** <init>(Landroid/content/Context;Lcom/google/android/material/internal/NavigationMenu;Landroidx/appcompat/view/menu/MenuItemImpl;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.view.menu.SubMenuBuilder) self).$init(arg1, arg2, arg3);
        return;
    }

    /** onItemsChanged(Z)V */
    public static void onItemsChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).$parent$onItemsChanged(arg1);
        o0 = ((api.androidx.appcompat.view.menu.SubMenuBuilder) self).getParentMenu();
        o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuBuilder.class);
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).onItemsChanged(arg1);
        return;
    }
}
