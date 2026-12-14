package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback */
public final class AppCompatDelegateImpl$AppCompatWindowCallback {
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$ActionBarMenuCallback; */
    public Object mActionBarCallback;
    public boolean mDispatchKeyEventBypassEnabled;
    public boolean mOnContentChangedBypassEnabled;
    public boolean mOnPanelClosedBypassEnabled;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/AppCompatDelegateImpl;Landroid/view/Window$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0 = arg1;
        ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$init(arg2);
        return;
    }

    /** bypassDispatchKeyEvent(Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z */
    public static int bypassDispatchKeyEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mDispatchKeyEventBypassEnabled = i0;
                        iA1 = ((api.android.view.Window$Callback) arg1).dispatchKeyEvent(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mDispatchKeyEventBypassEnabled = i1;
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mDispatchKeyEventBypassEnabled = i1;
                    throw (Throwable) arg1;
            }
        }
    }

    /** bypassOnContentChanged(Landroid/view/Window$Callback;)V */
    public static void bypassOnContentChanged(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnContentChangedBypassEnabled = i0;
                        ((api.android.view.Window$Callback) arg1).onContentChanged();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnContentChangedBypassEnabled = i1;
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnContentChangedBypassEnabled = i1;
                    throw (Throwable) arg1;
            }
        }
    }

    /** bypassOnPanelClosed(Landroid/view/Window$Callback;ILandroid/view/Menu;)V */
    public static void bypassOnPanelClosed(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnPanelClosedBypassEnabled = i0;
                        ((api.android.view.Window$Callback) arg1).onPanelClosed(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnPanelClosedBypassEnabled = i1;
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnPanelClosedBypassEnabled = i1;
                    throw (Throwable) arg1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mDispatchKeyEventBypassEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).getWrapped();
                    iA1 = ((api.android.view.Window$Callback) o0).dispatchKeyEvent(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).dispatchKeyEvent(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$dispatchKeyEvent(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyShortcutEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$dispatchKeyShortcutEvent(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    i1 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).onKeyShortcut(i1, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** onContentChanged()V */
    public static void onContentChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnContentChangedBypassEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).getWrapped();
                    ((api.android.view.Window$Callback) o0).onContentChanged();
                case 2:
                    return;
            }
        }
    }

    /** onCreatePanelMenu(ILandroid/view/Menu;)Z */
    public static int onCreatePanelMenu(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof api.androidx.appcompat.view.menu.MenuBuilder ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onCreatePanelMenu(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onCreatePanelView(I)Landroid/view/View; */
    public static Object onCreatePanelView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mActionBarCallback;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionBarMenuCallback) o0).onCreatePanelView(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    oA1 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onCreatePanelView(arg1);
                    return oA1;
            }
        }
    }

    /** onMenuOpened(ILandroid/view/Menu;)Z */
    public static int onMenuOpened(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onMenuOpened(arg1, arg2);
        arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg2).onMenuOpened(arg1);
        arg1 = 1;
        return arg1;
    }

    /** onPanelClosed(ILandroid/view/Menu;)V */
    public static void onPanelClosed(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mOnPanelClosedBypassEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).getWrapped();
                    ((api.android.view.Window$Callback) o0).onPanelClosed(arg1, arg2);
                    return;
                case 2:
                    ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onPanelClosed(arg1, arg2);
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg2).onPanelClosed(arg1);
                    return;
            }
        }
    }

    /** onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z */
    public static int onPreparePanel(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.androidx.appcompat.view.menu.MenuBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = 1;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setOverrideVisibleItems(i2);
                case 8:
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mActionBarCallback;
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionBarMenuCallback) o3).onPreparePanel(arg1);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    i2 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onPreparePanel(arg1, arg2, arg3);
                case 14:
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setOverrideVisibleItems(i1);
                case 16:
                    return i2;
            }
        }
    }

    /** onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V */
    public static void onProvideKeyboardShortcuts(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).getPanelState(i1, i2);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).menu;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onProvideKeyboardShortcuts(arg1, o0, arg3);
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onProvideKeyboardShortcuts(arg1, arg2, arg3);
                case 4:
                    return;
            }
        }
    }

    /** onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode; */
    public static Object onWindowStartingActionMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode; */
    public static Object onWindowStartingActionMode$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).isHandleNativeActionModesEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).startAsSupportActionMode(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.androidx.appcompat.view.WindowCallbackWrapper) self).$parent$onWindowStartingActionMode(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** setActionBarCallback(Landroidx/appcompat/app/AppCompatDelegateImpl$ActionBarMenuCallback;)V */
    public static void setActionBarCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).mActionBarCallback = arg1;
        return;
    }

    /** startAsSupportActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode; */
    public static Object startAsSupportActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).mContext;
                    ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) o0).$init(o1, arg1);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) arg1).startSupportActionMode(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) o0).getActionModeWrapper(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
