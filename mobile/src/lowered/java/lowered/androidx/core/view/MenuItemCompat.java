package lowered.androidx.core.view;

/** MenuItemCompat.java (androidx.core.view.MenuItemCompat) */
public final class MenuItemCompat {
    public static final int SHOW_AS_ACTION_ALWAYS = 2;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW = 8;
    public static final int SHOW_AS_ACTION_IF_ROOM = 1;
    public static final int SHOW_AS_ACTION_NEVER = 0;
    public static final int SHOW_AS_ACTION_WITH_TEXT = 4;
    public static final String TAG = "MenuItemCompat";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** collapseActionView(Landroid/view/MenuItem;)Z */
    public static int collapseActionView(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.MenuItem) arg1).collapseActionView();
        return iA0;
    }

    /** expandActionView(Landroid/view/MenuItem;)Z */
    public static int expandActionView(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.MenuItem) arg1).expandActionView();
        return iA0;
    }

    /** getActionProvider(Landroid/view/MenuItem;)Landroidx/core/view/ActionProvider; */
    public static Object getActionProvider(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getSupportActionProvider();
                    return arg1;
                case 2:
                    arg1 = "MenuItemCompat";
                    o0 = "getActionProvider: item does not implement SupportMenuItem; returning null";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, o0);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getActionView(Landroid/view/MenuItem;)Landroid/view/View; */
    public static Object getActionView(Object arg1) throws Throwable {
        arg1 = ((api.android.view.MenuItem) arg1).getActionView();
        return arg1;
    }

    /** getAlphabeticModifiers(Landroid/view/MenuItem;)I */
    public static int getAlphabeticModifiers(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    iA0 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getAlphabeticModifiers();
                    return iA0;
                case 2:
                    iA0 = api.androidx.core.view.MenuItemCompat$Api26Impl.getAlphabeticModifiers(arg1);
                    return iA0;
            }
        }
    }

    /** getContentDescription(Landroid/view/MenuItem;)Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getContentDescription();
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.MenuItemCompat$Api26Impl.getContentDescription(arg1);
                    return arg1;
            }
        }
    }

    /** getIconTintList(Landroid/view/MenuItem;)Landroid/content/res/ColorStateList; */
    public static Object getIconTintList(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getIconTintList();
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.MenuItemCompat$Api26Impl.getIconTintList(arg1);
                    return arg1;
            }
        }
    }

    /** getIconTintMode(Landroid/view/MenuItem;)Landroid/graphics/PorterDuff$Mode; */
    public static Object getIconTintMode(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getIconTintMode();
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.MenuItemCompat$Api26Impl.getIconTintMode(arg1);
                    return arg1;
            }
        }
    }

    /** getNumericModifiers(Landroid/view/MenuItem;)I */
    public static int getNumericModifiers(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    iA0 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getNumericModifiers();
                    return iA0;
                case 2:
                    iA0 = api.androidx.core.view.MenuItemCompat$Api26Impl.getNumericModifiers(arg1);
                    return iA0;
            }
        }
    }

    /** getTooltipText(Landroid/view/MenuItem;)Ljava/lang/CharSequence; */
    public static Object getTooltipText(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).getTooltipText();
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.MenuItemCompat$Api26Impl.getTooltipText(arg1);
                    return arg1;
            }
        }
    }

    /** isActionViewExpanded(Landroid/view/MenuItem;)Z */
    public static int isActionViewExpanded(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.MenuItem) arg1).isActionViewExpanded();
        return iA0;
    }

    /** setActionProvider(Landroid/view/MenuItem;Landroidx/core/view/ActionProvider;)Landroid/view/MenuItem; */
    public static Object setActionProvider(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    arg1 = ((api.androidx.core.internal.view.SupportMenuItem) arg1).setSupportActionProvider(arg2);
                    return arg1;
                case 2:
                    arg2 = "MenuItemCompat";
                    o0 = "setActionProvider: item does not implement SupportMenuItem; ignoring";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, o0);
                    return arg1;
            }
        }
    }

    /** setActionView(Landroid/view/MenuItem;I)Landroid/view/MenuItem; */
    public static Object setActionView(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.android.view.MenuItem) arg1).setActionView(arg2);
        return arg1;
    }

    /** setActionView(Landroid/view/MenuItem;Landroid/view/View;)Landroid/view/MenuItem; */
    public static Object setActionView$2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.view.MenuItem) arg1).setActionView(arg2);
        return arg1;
    }

    /** setAlphabeticShortcut(Landroid/view/MenuItem;CI)V */
    public static void setAlphabeticShortcut(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setAlphabeticShortcut(arg2, arg3);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setAlphabeticShortcut(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** setContentDescription(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V */
    public static void setContentDescription(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setContentDescription(arg2);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setContentDescription(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setIconTintList(Landroid/view/MenuItem;Landroid/content/res/ColorStateList;)V */
    public static void setIconTintList(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setIconTintList(arg2);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setIconTintList(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setIconTintMode(Landroid/view/MenuItem;Landroid/graphics/PorterDuff$Mode;)V */
    public static void setIconTintMode(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setIconTintMode(arg2);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setIconTintMode(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setNumericShortcut(Landroid/view/MenuItem;CI)V */
    public static void setNumericShortcut(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setNumericShortcut(arg2, arg3);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setNumericShortcut(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** setOnActionExpandListener(Landroid/view/MenuItem;Landroidx/core/view/MenuItemCompat$OnActionExpandListener;)Landroid/view/MenuItem; */
    public static Object setOnActionExpandListener(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.MenuItemCompat$1.$allocate();
        ((api.androidx.core.view.MenuItemCompat$1) o0).$init(arg2);
        arg1 = ((api.android.view.MenuItem) arg1).setOnActionExpandListener(o0);
        return arg1;
    }

    /** setShortcut(Landroid/view/MenuItem;CCII)V */
    public static void setShortcut(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setShortcut(arg2, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setShortcut(arg1, arg2, arg3, arg4, arg5);
                case 3:
                    return;
            }
        }
    }

    /** setShowAsAction(Landroid/view/MenuItem;I)V */
    public static void setShowAsAction(Object arg1, int arg2) throws Throwable {
        ((api.android.view.MenuItem) arg1).setShowAsAction(arg2);
        return;
    }

    /** setTooltipText(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V */
    public static void setTooltipText(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.internal.view.SupportMenuItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.internal.view.SupportMenuItem.class);
                    ((api.androidx.core.internal.view.SupportMenuItem) arg1).setTooltipText(arg2);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.MenuItemCompat$Api26Impl.setTooltipText(arg1, arg2);
                case 3:
                    return;
            }
        }
    }
}
