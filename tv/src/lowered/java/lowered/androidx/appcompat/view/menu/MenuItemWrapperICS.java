package lowered.androidx.appcompat.view.menu;

/** MenuItemWrapperICS.java (androidx.appcompat.view.menu.MenuItemWrapperICS) */
public final class MenuItemWrapperICS {
    public static final String LOG_TAG = "MenuItemWrapper";
    /** Ljava/lang/reflect/Method; */
    public Object mSetExclusiveCheckableMethod;
    /** Landroidx/core/internal/view/SupportMenuItem; */
    public Object mWrappedObject;

    /** <init>(Landroid/content/Context;Landroidx/core/internal/view/SupportMenuItem;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).$init(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrapped Object can not be null.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** collapseActionView()Z */
    public static int collapseActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).collapseActionView();
        return i0;
    }

    /** expandActionView()Z */
    public static int expandActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).expandActionView();
        return i0;
    }

    /** getActionProvider()Landroid/view/ActionProvider; */
    public static Object getActionProvider(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getSupportActionProvider();
                    i1 = (o0 instanceof api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper.class);
                    o0 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper.access$000(o0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getActionView()Landroid/view/View; */
    public static Object getActionView(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getActionView();
                    i1 = (o0 instanceof api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.class);
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) o0).getWrappedView();
                case 2:
                    return o0;
            }
        }
    }

    /** getAlphabeticModifiers()I */
    public static int getAlphabeticModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getAlphabeticModifiers();
        return i0;
    }

    /** getAlphabeticShortcut()C */
    public static int getAlphabeticShortcut(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).getAlphabeticShortcut();
        return i0;
    }

    /** getContentDescription()Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getContentDescription();
        return o0;
    }

    /** getGroupId()I */
    public static int getGroupId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).getGroupId();
        return i0;
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getIcon();
        return o0;
    }

    /** getIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getIconTintList();
        return o0;
    }

    /** getIconTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getIconTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getIconTintMode();
        return o0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getIntent();
        return o0;
    }

    /** getItemId()I */
    public static int getItemId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).getItemId();
        return i0;
    }

    /** getMenuInfo()Landroid/view/ContextMenu$ContextMenuInfo; */
    public static Object getMenuInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getMenuInfo();
        return o0;
    }

    /** getNumericModifiers()I */
    public static int getNumericModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getNumericModifiers();
        return i0;
    }

    /** getNumericShortcut()C */
    public static int getNumericShortcut(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).getNumericShortcut();
        return i0;
    }

    /** getOrder()I */
    public static int getOrder(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).getOrder();
        return i0;
    }

    /** getSubMenu()Landroid/view/SubMenu; */
    public static Object getSubMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getSubMenu();
        o0 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getSubMenuWrapper(o0);
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getTitle();
        return o0;
    }

    /** getTitleCondensed()Ljava/lang/CharSequence; */
    public static Object getTitleCondensed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.android.view.MenuItem) o0).getTitleCondensed();
        return o0;
    }

    /** getTooltipText()Ljava/lang/CharSequence; */
    public static Object getTooltipText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        o0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).getTooltipText();
        return o0;
    }

    /** hasSubMenu()Z */
    public static int hasSubMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).hasSubMenu();
        return i0;
    }

    /** isActionViewExpanded()Z */
    public static int isActionViewExpanded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.androidx.core.internal.view.SupportMenuItem) o0).isActionViewExpanded();
        return i0;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).isCheckable();
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).isChecked();
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).isEnabled();
        return i0;
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.MenuItem) o0).isVisible();
        return i0;
    }

    /** setActionProvider(Landroid/view/ActionProvider;)Landroid/view/MenuItem; */
    public static Object setActionProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper.$allocate();
                    o1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).mContext;
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) o0).$init(self, o1, arg1);
                    o1 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.core.internal.view.SupportMenuItem) o1).setSupportActionProvider(o0);
                    return self;
            }
        }
    }

    /** setActionView(I)Landroid/view/MenuItem; */
    public static Object setActionView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    ((api.androidx.core.internal.view.SupportMenuItem) o0).setActionView(arg1);
                    oA1 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    oA1 = ((api.androidx.core.internal.view.SupportMenuItem) oA1).getActionView();
                    i0 = (oA1 instanceof api.android.view.CollapsibleActionView ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    o1 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) o1).$init(oA1);
                    ((api.androidx.core.internal.view.SupportMenuItem) o0).setActionView(o1);
                case 2:
                    return self;
            }
        }
    }

    /** setActionView(Landroid/view/View;)Landroid/view/MenuItem; */
    public static Object setActionView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.CollapsibleActionView ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) o0).$init(arg1);
                    arg1 = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    ((api.androidx.core.internal.view.SupportMenuItem) o0).setActionView(arg1);
                    return self;
            }
        }
    }

    /** setAlphabeticShortcut(C)Landroid/view/MenuItem; */
    public static Object setAlphabeticShortcut(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setAlphabeticShortcut(arg1);
        return self;
    }

    /** setAlphabeticShortcut(CI)Landroid/view/MenuItem; */
    public static Object setAlphabeticShortcut$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setAlphabeticShortcut(arg1, arg2);
        return self;
    }

    /** setCheckable(Z)Landroid/view/MenuItem; */
    public static Object setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setCheckable(arg1);
        return self;
    }

    /** setChecked(Z)Landroid/view/MenuItem; */
    public static Object setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setChecked(arg1);
        return self;
    }

    /** setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setContentDescription(arg1);
        return self;
    }

    /** setEnabled(Z)Landroid/view/MenuItem; */
    public static Object setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setEnabled(arg1);
        return self;
    }

    /** setExclusiveCheckable(Z)V */
    public static void setExclusiveCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mSetExclusiveCheckableMethod;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        o1 = "setExclusiveCheckable";
                        o2 = api.java.lang.Boolean.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mSetExclusiveCheckableMethod = o0;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mSetExclusiveCheckableMethod;
                        o1 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                        oA1 = api.java.lang.Boolean.valueOf(arg1);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, oA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = "MenuItemWrapper";
                    o1 = "Error while calling setExclusiveCheckable";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, oA1);
                case 6:
                    return;
            }
        }
    }

    /** setIcon(I)Landroid/view/MenuItem; */
    public static Object setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setIcon(arg1);
        return self;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem; */
    public static Object setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setIcon(arg1);
        return self;
    }

    /** setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem; */
    public static Object setIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setIconTintList(arg1);
        return self;
    }

    /** setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem; */
    public static Object setIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setIconTintMode(arg1);
        return self;
    }

    /** setIntent(Landroid/content/Intent;)Landroid/view/MenuItem; */
    public static Object setIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setIntent(arg1);
        return self;
    }

    /** setNumericShortcut(C)Landroid/view/MenuItem; */
    public static Object setNumericShortcut(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setNumericShortcut(arg1);
        return self;
    }

    /** setNumericShortcut(CI)Landroid/view/MenuItem; */
    public static Object setNumericShortcut$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setNumericShortcut(arg1, arg2);
        return self;
    }

    /** setOnActionExpandListener(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem; */
    public static Object setOnActionExpandListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$OnActionExpandListenerWrapper.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$OnActionExpandListenerWrapper) o1).$init(self, arg1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.android.view.MenuItem) o0).setOnActionExpandListener(o1);
                    return self;
            }
        }
    }

    /** setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem; */
    public static Object setOnMenuItemClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.appcompat.view.menu.MenuItemWrapperICS$OnMenuItemClickListenerWrapper.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuItemWrapperICS$OnMenuItemClickListenerWrapper) o1).$init(self, arg1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.android.view.MenuItem) o0).setOnMenuItemClickListener(o1);
                    return self;
            }
        }
    }

    /** setShortcut(CC)Landroid/view/MenuItem; */
    public static Object setShortcut(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setShortcut(arg1, arg2);
        return self;
    }

    /** setShortcut(CCII)Landroid/view/MenuItem; */
    public static Object setShortcut$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setShortcut(arg1, arg2, arg3, arg4);
        return self;
    }

    /** setShowAsAction(I)V */
    public static void setShowAsAction(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setShowAsAction(arg1);
        return;
    }

    /** setShowAsActionFlags(I)Landroid/view/MenuItem; */
    public static Object setShowAsActionFlags(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setShowAsActionFlags(arg1);
        return self;
    }

    /** setTitle(I)Landroid/view/MenuItem; */
    public static Object setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setTitle(arg1);
        return self;
    }

    /** setTitle(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setTitle(arg1);
        return self;
    }

    /** setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTitleCondensed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.android.view.MenuItem) o0).setTitleCondensed(arg1);
        return self;
    }

    /** setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object setTooltipText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        ((api.androidx.core.internal.view.SupportMenuItem) o0).setTooltipText(arg1);
        return self;
    }

    /** setVisible(Z)Landroid/view/MenuItem; */
    public static Object setVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.MenuItem) o0).setVisible(arg1);
        return oA1;
    }
}
