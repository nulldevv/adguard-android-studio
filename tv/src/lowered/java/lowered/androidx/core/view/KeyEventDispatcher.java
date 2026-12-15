package lowered.androidx.core.view;

/** KeyEventDispatcher.java (androidx.core.view.KeyEventDispatcher) */
public final class KeyEventDispatcher {
    public static boolean sActionBarFieldsFetched;
    /** Ljava/lang/reflect/Method; */
    public static Object sActionBarOnMenuKeyMethod;
    public static boolean sDialogFieldsFetched;
    /** Ljava/lang/reflect/Field; */
    public static Object sDialogKeyListenerField;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** actionBarOnMenuKeyEventPre28(Landroid/app/ActionBar;Landroid/view/KeyEvent;)Z */
    public static int actionBarOnMenuKeyEventPre28(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o1 = "onMenuKeyEvent";
                        o2 = api.android.view.KeyEvent.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        api.androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 1;
                    api.androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched = i0;
                case 3:
                    o0 = api.androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    try {
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        if (arg1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        return i1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return iA0;
                case 8:
                    return i1;
            }
        }
    }

    /** activitySuperDispatchKeyEventPre28(Landroid/app/Activity;Landroid/view/KeyEvent;)Z */
    public static int activitySuperDispatchKeyEventPre28(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) arg1).onUserInteraction();
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    i1 = 8;
                    i1 = ((api.android.view.Window) o0).hasFeature(i1);
                    i2 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.android.app.Activity) arg1).getActionBar();
                    i3 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    i4 = 82;
                    if (i3 != i4) { block = 5; continue; }
                case 2:
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i1 = api.androidx.core.view.KeyEventDispatcher.actionBarOnMenuKeyEventPre28(o1, arg2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i1 = ((api.android.view.Window) o0).superDispatchKeyEvent(arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    i1 = api.androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(o0, arg2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.android.view.View) o0).getKeyDispatcherState();
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    iA0 = ((api.android.view.KeyEvent) arg2).dispatch(arg1, o0, arg1);
                    return iA0;
            }
        }
    }

    /** dialogSuperDispatchKeyEventPre28(Landroid/app/Dialog;Landroid/view/KeyEvent;)Z */
    public static int dialogSuperDispatchKeyEventPre28(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.KeyEventDispatcher.getDialogKeyListenerPre28(arg1);
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    i0 = ((api.android.content.DialogInterface$OnKeyListener) o0).onKey(arg1, i2, arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = ((api.android.app.Dialog) arg1).getWindow();
                    i2 = ((api.android.view.Window) o0).superDispatchKeyEvent(arg2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    i2 = api.androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(o0, arg2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.android.view.View) o0).getKeyDispatcherState();
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    iA0 = ((api.android.view.KeyEvent) arg2).dispatch(arg1, o0, arg1);
                    return iA0;
            }
        }
    }

    /** dispatchBeforeHierarchy(Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int dispatchBeforeHierarchy(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(arg1, arg2);
        return iA0;
    }

    /** dispatchKeyEvent(Landroidx/core/view/KeyEventDispatcher$Component;Landroid/view/View;Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    iA0 = ((api.androidx.core.view.KeyEventDispatcher$Component) arg1).superDispatchKeyEvent(arg4);
                    return iA0;
            }
        }
    }

    /** getDialogKeyListenerPre28(Landroid/app/Dialog;)Landroid/content/DialogInterface$OnKeyListener; */
    public static Object getDialogKeyListenerPre28(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o1 = api.android.app.Dialog.class;
                        o2 = "mOnKeyListener";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        api.androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    api.androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched = i0;
                case 4:
                    o0 = api.androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.content.DialogInterface$OnKeyListener.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
