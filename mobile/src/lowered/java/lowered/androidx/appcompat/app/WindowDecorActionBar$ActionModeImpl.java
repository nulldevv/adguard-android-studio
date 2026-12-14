package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl */
public final class WindowDecorActionBar$ActionModeImpl {
    /** Landroid/content/Context; */
    public Object mActionModeContext;
    /** Landroidx/appcompat/view/ActionMode$Callback; */
    public Object mCallback;
    /** Ljava/lang/ref/WeakReference; */
    public Object mCustomView;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;
    /** Landroidx/appcompat/app/WindowDecorActionBar; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/WindowDecorActionBar;Landroid/content/Context;Landroidx/appcompat/view/ActionMode$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0 = arg1;
        ((api.androidx.appcompat.view.ActionMode) self).$init();
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mActionModeContext = arg2;
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback = arg3;
        arg1 = api.androidx.appcompat.view.menu.MenuBuilder.$allocate();
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).$init(arg2);
        iA2 = 1;
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).setDefaultShowAsAction(iA2);
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).setCallback(self);
        return;
    }

    /** dispatchOnCreate()Z */
    public static int dispatchOnCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).stopDispatchingItemsChanged();
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                        o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                        i0 = ((api.androidx.appcompat.view.ActionMode$Callback) o0).onCreateActionMode(self, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).startDispatchingItemsChanged();
                    return i0;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).startDispatchingItemsChanged();
                    throw (Throwable) o0;
            }
        }
    }

    /** finish()V */
    public static void finish(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mActionMode;
                    if (o1 == self) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mHiddenByApp;
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mHiddenBySystem;
                    i2 = 0;
                    o2 = null;
                    i0 = api.androidx.appcompat.app.WindowDecorActionBar.checkShowingFlags(i1, i0, i2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mDeferredDestroyActionMode = self;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mDeferredModeDestroyCallback = o1;
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                    ((api.androidx.appcompat.view.ActionMode$Callback) o0).onDestroyActionMode(self);
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback = o0;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o1).animateToMode(i2);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) o1).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) o1).closeMode();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) o1).mOverlayLayout;
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) o1).mHideOnContentScroll;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o2).setHideOnContentScrollEnabled(i1);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o1).mActionMode = o0;
                    return;
            }
        }
    }

    /** getCustomView()Landroid/view/View; */
    public static Object getCustomView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCustomView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
        return o0;
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.view.SupportMenuInflater.$allocate();
        o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mActionModeContext;
        ((api.androidx.appcompat.view.SupportMenuInflater) o0).$init(o1);
        return o0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        o0 = ((api.androidx.appcompat.widget.ActionBarContextView) o0).getSubtitle();
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        o0 = ((api.androidx.appcompat.widget.ActionBarContextView) o0).getTitle();
        return o0;
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mActionMode;
                    if (o0 == self) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).stopDispatchingItemsChanged();
                case 3:
                    try {
                        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                        o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                        ((api.androidx.appcompat.view.ActionMode$Callback) o0).onPrepareActionMode(self, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).startDispatchingItemsChanged();
                    return;
                case 5:
                    o0 = caughtError;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mMenu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).startDispatchingItemsChanged();
                    throw (Throwable) o0;
            }
        }
    }

    /** isTitleOptional()Z */
    public static int isTitleOptional(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        i0 = ((api.androidx.appcompat.widget.ActionBarContextView) o0).isTitleOptional();
        return i0;
    }

    /** onCloseMenu(Landroidx/appcompat/view/menu/MenuBuilder;Z)V */
    public static void onCloseMenu(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** onCloseSubMenu(Landroidx/appcompat/view/menu/SubMenuBuilder;)V */
    public static void onCloseSubMenu(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onMenuItemSelected(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.view.ActionMode$Callback) arg1).onActionItemClicked(self, arg2);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onMenuModeChange(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void onMenuModeChange(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).invalidate();
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).showOverflowMenu();
                    return;
            }
        }
    }

    /** onSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;)Z */
    public static int onSubMenuSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCallback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).hasVisibleItems();
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = api.androidx.appcompat.view.menu.MenuPopupHelper.$allocate();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) o2).getThemedContext();
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).$init(o2, arg1);
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).show();
                    return i1;
            }
        }
    }

    /** setCustomView(Landroid/view/View;)V */
    public static void setCustomView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        ((api.androidx.appcompat.widget.ActionBarContextView) o0).setCustomView(arg1);
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).mCustomView = o0;
        return;
    }

    /** setSubtitle(I)V */
    public static void setSubtitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).setSubtitle(oA1);
        return;
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        ((api.androidx.appcompat.widget.ActionBarContextView) o0).setSubtitle(arg1);
        return;
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContext;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).setTitle(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        ((api.androidx.appcompat.widget.ActionBarContextView) o0).setTitle(arg1);
        return;
    }

    /** setTitleOptionalHint(Z)V */
    public static void setTitleOptionalHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.ActionMode) self).$parent$setTitleOptionalHint(arg1);
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) self).this$0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) o0).mContextView;
        ((api.androidx.appcompat.widget.ActionBarContextView) o0).setTitleOptional(arg1);
        return;
    }
}
