package lowered.androidx.appcompat.app;

/** ToolbarActionBar.java (androidx.appcompat.app.ToolbarActionBar) */
public final class ToolbarActionBar {
    /** Landroidx/appcompat/widget/DecorToolbar; */
    public Object mDecorToolbar;
    public boolean mLastMenuVisibility;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$ActionBarMenuCallback; */
    public Object mMenuCallback;
    public boolean mMenuCallbackSet;
    /** Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener; */
    public Object mMenuClicker;
    /** Ljava/lang/Runnable; */
    public Object mMenuInvalidator;
    /** Ljava/util/ArrayList; */
    public Object mMenuVisibilityListeners;
    public boolean mToolbarMenuPrepared;
    /** Landroid/view/Window$Callback; */
    public Object mWindowCallback;

    /** <init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.androidx.appcompat.app.ActionBar) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuVisibilityListeners = o0;
        o0 = api.androidx.appcompat.app.ToolbarActionBar$1.$allocate();
        ((api.androidx.appcompat.app.ToolbarActionBar$1) o0).$init(self);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuInvalidator = o0;
        o0 = api.androidx.appcompat.app.ToolbarActionBar$2.$allocate();
        ((api.androidx.appcompat.app.ToolbarActionBar$2) o0).$init(self);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuClicker = o0;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o1 = api.androidx.appcompat.widget.ToolbarWidgetWrapper.$allocate();
        i2 = 0;
        o2 = null;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) o1).$init(arg1, i2);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar = o1;
        o2 = api.androidx.core.util.Preconditions.checkNotNull(arg3);
        o2 = bridge.Runtime.cast(o2, api.android.view.Window$Callback.class);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mWindowCallback = o2;
        ((api.androidx.appcompat.widget.DecorToolbar) o1).setWindowCallback(arg3);
        ((api.androidx.appcompat.widget.Toolbar) arg1).setOnMenuItemClickListener(o0);
        ((api.androidx.appcompat.widget.DecorToolbar) o1).setWindowTitle(arg2);
        arg1 = api.androidx.appcompat.app.ToolbarActionBar$ToolbarMenuCallback.$allocate();
        ((api.androidx.appcompat.app.ToolbarActionBar$ToolbarMenuCallback) arg1).$init(self);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuCallback = arg1;
        return;
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuCallbackSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    o1 = api.androidx.appcompat.app.ToolbarActionBar$ActionMenuPresenterCallback.$allocate();
                    ((api.androidx.appcompat.app.ToolbarActionBar$ActionMenuPresenterCallback) o1).$init(self);
                    o2 = api.androidx.appcompat.app.ToolbarActionBar$MenuBuilderCallback.$allocate();
                    ((api.androidx.appcompat.app.ToolbarActionBar$MenuBuilderCallback) o2).$init(self);
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setMenuCallbacks(o1, o2);
                    i0 = 1;
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuCallbackSet = i0;
                case 2:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getMenu();
                    return o0;
            }
        }
    }

    /** addOnMenuVisibilityListener(Landroidx/appcompat/app/ActionBar$OnMenuVisibilityListener;)V */
    public static void addOnMenuVisibilityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuVisibilityListeners;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void addTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;I)V */
    public static void addTab$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;IZ)V */
    public static void addTab$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;Z)V */
    public static void addTab$4(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** closeOptionsMenu()Z */
    public static int closeOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hideOverflowMenu();
        return i0;
    }

    /** collapseActionView()Z */
    public static int collapseActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasExpandedActionView();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).collapseActionView();
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** dispatchMenuVisibilityChanged(Z)V */
    public static void dispatchMenuVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mLastMenuVisibility;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).mLastMenuVisibility = arg1;
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuVisibilityListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuVisibilityListeners;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.app.ActionBar$OnMenuVisibilityListener.class);
                    ((api.androidx.appcompat.app.ActionBar$OnMenuVisibilityListener) o2).onMenuVisibilityChanged(arg1);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** getCustomView()Landroid/view/View; */
    public static Object getCustomView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getCustomView();
        return o0;
    }

    /** getDisplayOptions()I */
    public static int getDisplayOptions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDisplayOptions();
        return i0;
    }

    /** getElevation()F */
    public static float getElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
        i0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o0));
        return Float.intBitsToFloat(i0);
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getHeight();
        return i0;
    }

    /** getNavigationItemCount()I */
    public static int getNavigationItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getNavigationMode()I */
    public static int getNavigationMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getSelectedNavigationIndex()I */
    public static int getSelectedNavigationIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        return i0;
    }

    /** getSelectedTab()Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object getSelectedTab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getSubtitle();
        return o0;
    }

    /** getTabAt(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object getTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** getTabCount()I */
    public static int getTabCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getThemedContext()Landroid/content/Context; */
    public static Object getThemedContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getContext();
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getTitle();
        return o0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i1 = 8;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setVisibility(i1);
        return;
    }

    /** invalidateOptionsMenu()Z */
    public static int invalidateOptionsMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
        o1 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuInvalidator;
        ((api.android.view.View) o0).removeCallbacks(o1);
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
        o1 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuInvalidator;
        api.androidx.core.view.ViewCompat.postOnAnimation(o0, o1);
        i0 = 1;
        return i0;
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getVisibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isTitleTruncated()Z */
    public static int isTitleTruncated(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.ActionBar) self).$parent$isTitleTruncated();
        return i0;
    }

    /** newTab()Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object newTab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.ActionBar) self).$parent$onConfigurationChanged(arg1);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
        o1 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuInvalidator;
        ((api.android.view.View) o0).removeCallbacks(o1);
        return;
    }

    /** onKeyShortcut(ILandroid/view/KeyEvent;)Z */
    public static int onKeyShortcut(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).getMenu();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.view.KeyEvent) arg2).getDeviceId();
                    block = 4; continue;
                case 3:
                    i2 = -1;
                case 4:
                    o2 = api.android.view.KeyCharacterMap.load(i2);
                    i2 = ((api.android.view.KeyCharacterMap) o2).getKeyboardType();
                    i3 = 1;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i3 = i1;
                case 7:
                    ((api.android.view.Menu) o0).setQwertyMode(i3);
                    arg1 = ((api.android.view.Menu) o0).performShortcut(arg1, arg2, i1);
                    return arg1;
                case 8:
                    return i1;
            }
        }
    }

    /** onMenuKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int onMenuKeyEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.KeyEvent) arg1).getAction();
                    i0 = 1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).openOptionsMenu();
                case 2:
                    return i0;
            }
        }
    }

    /** openOptionsMenu()Z */
    public static int openOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).showOverflowMenu();
        return i0;
    }

    /** populateOptionsMenu()V */
    public static void populateOptionsMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).getMenu();
                    i1 = (o0 instanceof api.androidx.appcompat.view.menu.MenuBuilder ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).stopDispatchingItemsChanged();
                case 5:
                    try {
                        ((api.android.view.Menu) o0).clear();
                        o3 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mWindowCallback;
                        i4 = 0;
                        o4 = null;
                        i3 = ((api.android.view.Window$Callback) o3).onCreatePanelMenu(i4, o0);
                        if (i3 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mWindowCallback;
                        i2 = ((api.android.view.Window$Callback) o3).onPreparePanel(i4, o2, o0);
                        if (i2 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.android.view.Menu) o0).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).startDispatchingItemsChanged();
                case 12:
                    return;
                case 13:
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).startDispatchingItemsChanged();
                case 15:
                    throw (Throwable) o0;
            }
        }
    }

    /** removeAllTabs()V */
    public static void removeAllTabs(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** removeOnMenuVisibilityListener(Landroidx/appcompat/app/ActionBar$OnMenuVisibilityListener;)V */
    public static void removeOnMenuVisibilityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mMenuVisibilityListeners;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** removeTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void removeTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** removeTabAt(I)V */
    public static void removeTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** requestFocus()Z */
    public static int requestFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.ViewGroup) o0).hasFocus();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).requestFocus();
                    i0 = 1;
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** selectTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void selectTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Tabs are not supported in toolbar action bars";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setBackgroundDrawable(arg1);
        return;
    }

    /** setCustomView(I)V */
    public static void setCustomView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i2 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getContext();
        o0 = api.android.view.LayoutInflater.from(o0);
        o1 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o1 = ((api.androidx.appcompat.widget.DecorToolbar) o1).getViewGroup();
        i2 = 0;
        o2 = null;
        oA1 = ((api.android.view.LayoutInflater) o0).inflate(arg1, o1, i2);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).setCustomView(oA1);
        return;
    }

    /** setCustomView(Landroid/view/View;)V */
    public static void setCustomView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.app.ActionBar$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).$init(i1, i1);
        ((api.androidx.appcompat.app.ToolbarActionBar) self).setCustomView(arg1, o0);
        return;
    }

    /** setCustomView(Landroid/view/View;Landroidx/appcompat/app/ActionBar$LayoutParams;)V */
    public static void setCustomView$3(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).setLayoutParams(arg2);
                case 2:
                    arg2 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) arg2).setCustomView(arg1);
                    return;
            }
        }
    }

    /** setDefaultDisplayHomeAsUpEnabled(Z)V */
    public static void setDefaultDisplayHomeAsUpEnabled(Object self, int arg1) throws Throwable {
        return;
    }

    /** setDisplayHomeAsUpEnabled(Z)V */
    public static void setDisplayHomeAsUpEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayOptions(I)V */
    public static void setDisplayOptions(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
        return;
    }

    /** setDisplayOptions(II)V */
    public static void setDisplayOptions$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDisplayOptions();
        o1 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        arg1 = arg1 & arg2;
        arg2 = ~arg2;
        arg2 = arg2 & i0;
        arg1 = arg1 | arg2;
        ((api.androidx.appcompat.widget.DecorToolbar) o1).setDisplayOptions(arg1);
        return;
    }

    /** setDisplayShowCustomEnabled(Z)V */
    public static void setDisplayShowCustomEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayShowHomeEnabled(Z)V */
    public static void setDisplayShowHomeEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayShowTitleEnabled(Z)V */
    public static void setDisplayShowTitleEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayUseLogoEnabled(Z)V */
    public static void setDisplayUseLogoEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.app.ToolbarActionBar) self).setDisplayOptions(arg1, i0);
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
        api.androidx.core.view.ViewCompat.setElevation(o0, Float.intBitsToFloat(bits1));
        return;
    }

    /** setHomeActionContentDescription(I)V */
    public static void setHomeActionContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationContentDescription(arg1);
        return;
    }

    /** setHomeActionContentDescription(Ljava/lang/CharSequence;)V */
    public static void setHomeActionContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationContentDescription(arg1);
        return;
    }

    /** setHomeAsUpIndicator(I)V */
    public static void setHomeAsUpIndicator(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationIcon(arg1);
        return;
    }

    /** setHomeAsUpIndicator(Landroid/graphics/drawable/Drawable;)V */
    public static void setHomeAsUpIndicator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationIcon(arg1);
        return;
    }

    /** setHomeButtonEnabled(Z)V */
    public static void setHomeButtonEnabled(Object self, int arg1) throws Throwable {
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setListNavigationCallbacks(Landroid/widget/SpinnerAdapter;Landroidx/appcompat/app/ActionBar$OnNavigationListener;)V */
    public static void setListNavigationCallbacks(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        o1 = api.androidx.appcompat.app.NavItemSelectedListener.$allocate();
        ((api.androidx.appcompat.app.NavItemSelectedListener) o1).$init(arg2);
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setDropdownParams(arg1, o1);
        return;
    }

    /** setLogo(I)V */
    public static void setLogo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setLogo(arg1);
        return;
    }

    /** setLogo(Landroid/graphics/drawable/Drawable;)V */
    public static void setLogo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setLogo(arg1);
        return;
    }

    /** setNavigationMode(I)V */
    public static void setNavigationMode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationMode(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Tabs not supported in this configuration";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setSelectedNavigationItem(I)V */
    public static void setSelectedNavigationItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setDropdownSelectedPosition(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setSelectedNavigationIndex not valid for current navigation mode";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setShowHideAnimationEnabled(Z)V */
    public static void setShowHideAnimationEnabled(Object self, int arg1) throws Throwable {
        return;
    }

    /** setSplitBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setSplitBackgroundDrawable(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setStackedBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setStackedBackgroundDrawable(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSubtitle(I)V */
    public static void setSubtitle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setSubtitle(oA1);
                    return;
            }
        }
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setSubtitle(arg1);
        return;
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setTitle(oA1);
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setTitle(arg1);
        return;
    }

    /** setWindowTitle(Ljava/lang/CharSequence;)V */
    public static void setWindowTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setWindowTitle(arg1);
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.app.ToolbarActionBar) self).mDecorToolbar;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setVisibility(i1);
        return;
    }
}
