package lowered.androidx.core.widget;

/** TextViewCompat.java (androidx.core.widget.TextViewCompat$OreoCallback) */
public final class TextViewCompat$OreoCallback {
    public static final int MENU_ITEM_ORDER_PROCESS_TEXT_INTENT_ACTIONS_START = 100;
    /** Landroid/view/ActionMode$Callback; */
    public Object mCallback;
    public boolean mCanUseMenuBuilderReferences;
    public boolean mInitializedMenuBuilderReferences;
    /** Ljava/lang/Class; */
    public Object mMenuBuilderClass;
    /** Ljava/lang/reflect/Method; */
    public Object mMenuBuilderRemoveItemAtMethod;
    /** Landroid/widget/TextView; */
    public Object mTextView;

    /** <init>(Landroid/view/ActionMode$Callback;Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback = arg1;
        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mTextView = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mInitializedMenuBuilderReferences = iA1;
        return;
    }

    /** createProcessTextIntent()Landroid/content/Intent; */
    public static Object createProcessTextIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) o0).$init();
        o1 = "android.intent.action.PROCESS_TEXT";
        o0 = ((api.android.content.Intent) o0).setAction(o1);
        o1 = "text/plain";
        o0 = ((api.android.content.Intent) o0).setType(o1);
        return o0;
    }

    /** createProcessTextIntentForResolveInfo(Landroid/content/pm/ResolveInfo;Landroid/widget/TextView;)Landroid/content/Intent; */
    public static Object createProcessTextIntentForResolveInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).createProcessTextIntent();
        iA2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).isEditable(arg2);
        iA2 = iA2 ^ 1;
        o1 = "android.intent.extra.PROCESS_TEXT_READONLY";
        arg2 = ((api.android.content.Intent) o0).putExtra$2(o1, iA2);
        arg1 = ((api.android.content.pm.ResolveInfo) arg1).activityInfo;
        o0 = ((api.android.content.pm.ActivityInfo) arg1).packageName;
        arg1 = ((api.android.content.pm.ActivityInfo) arg1).name;
        arg1 = ((api.android.content.Intent) arg2).setClassName(o0, arg1);
        return arg1;
    }

    /** getSupportedActivities(Landroid/content/Context;Landroid/content/pm/PackageManager;)Ljava/util/List; */
    public static Object getSupportedActivities(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).createProcessTextIntent();
                    i2 = 0;
                    o2 = null;
                    arg2 = ((api.android.content.pm.PackageManager) arg2).queryIntentActivities(o1, i2);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.pm.ResolveInfo.class);
                    i2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).isSupportedActivity(o1, arg1);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** isEditable(Landroid/widget/TextView;)Z */
    public static int isEditable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.text.Editable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) arg1).onCheckIsTextEditor();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).isEnabled();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** isSupportedActivity(Landroid/content/pm/ResolveInfo;Landroid/content/Context;)Z */
    public static int isSupportedActivity(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg2).getPackageName();
                    o1 = ((api.android.content.pm.ResolveInfo) arg1).activityInfo;
                    o1 = ((api.android.content.pm.ActivityInfo) o1).packageName;
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.android.content.pm.ResolveInfo) arg1).activityInfo;
                    i0 = ((api.android.content.pm.ActivityInfo) arg1).exported;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = ((api.android.content.pm.ActivityInfo) arg1).permission;
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    iA1 = ((api.android.content.Context) arg2).checkSelfPermission(arg1);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
            }
        }
    }

    /** recomputeProcessTextMenuItems(Landroid/view/Menu;)V */
    public static void recomputeProcessTextMenuItems(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mTextView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = ((api.android.content.Context) o0).getPackageManager();
                    i2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mInitializedMenuBuilderReferences;
                    o3 = "removeItemAt";
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 != 0) { block = 5; continue; }
                case 1:
                    ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mInitializedMenuBuilderReferences = i5;
                case 2:
                    try {
                        o2 = "com.android.internal.view.menu.MenuBuilder";
                        o2 = api.java.lang.Class.forName(o2);
                        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderClass = o2;
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o2 = ((api.java.lang.Class) o2).getDeclaredMethod(o3, o6);
                        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderRemoveItemAtMethod = o2;
                        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCanUseMenuBuilderReferences = i5;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderClass = o2;
                    ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderRemoveItemAtMethod = o2;
                    ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCanUseMenuBuilderReferences = i4;
                case 5:
                    try {
                        i2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCanUseMenuBuilderReferences;
                        if (i2 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderClass;
                        i2 = ((api.java.lang.Class) o2).isInstance(arg1);
                        if (i2 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mMenuBuilderRemoveItemAtMethod;
                        block = 9; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.lang.Object) arg1).$getClass();
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o2 = ((api.java.lang.Class) o2).getDeclaredMethod(o3, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 9:
                    try {
                        i3 = ((api.android.view.Menu) arg1).size();
                        i3 = i3 - i5;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 10:
                    try {
                        if (i3 < 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.android.view.Menu) arg1).getItem(i3);
                        o7 = ((api.android.view.MenuItem) o6).getIntent();
                        if (o7 == null) { block = 14; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 12:
                    try {
                        o7 = "android.intent.action.PROCESS_TEXT";
                        o6 = ((api.android.view.MenuItem) o6).getIntent();
                        o6 = ((api.android.content.Intent) o6).getAction();
                        i6 = ((api.java.lang.String) o7).$equals(o6);
                        if (i6 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 13:
                    try {
                        o6 = api.java.lang.Integer.valueOf(i3);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o2).invoke(arg1, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 14:
                    i3 = i3 + -1;
                    block = 10; continue;
                case 15:
                    o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).getSupportedActivities(o0, o1);
                    i2 = i4;
                case 16:
                    i3 = ((api.java.util.List) o0).size();
                    if (i2 >= i3) { block = 18; continue; }
                case 17:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ResolveInfo.class);
                    i6 = i2 + 100;
                    o7 = ((api.android.content.pm.ResolveInfo) o3).loadLabel(o1);
                    o6 = ((api.android.view.Menu) arg1).add(i4, i4, i6, o7);
                    o7 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mTextView;
                    o3 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).createProcessTextIntentForResolveInfo(o3, o7);
                    o3 = ((api.android.view.MenuItem) o6).setIntent(o3);
                    ((api.android.view.MenuItem) o3).setShowAsAction(i5);
                    i2 = i2 + i5;
                    block = 16; continue;
                case 18:
                    return;
            }
        }
    }

    /** getWrappedCallback()Landroid/view/ActionMode$Callback; */
    public static Object getWrappedCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback;
        return o0;
    }

    /** onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z */
    public static int onActionItemClicked(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback;
        iA1 = ((api.android.view.ActionMode$Callback) o0).onActionItemClicked(arg1, arg2);
        return iA1;
    }

    /** onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z */
    public static int onCreateActionMode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback;
        iA1 = ((api.android.view.ActionMode$Callback) o0).onCreateActionMode(arg1, arg2);
        return iA1;
    }

    /** onDestroyActionMode(Landroid/view/ActionMode;)V */
    public static void onDestroyActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback;
        ((api.android.view.ActionMode$Callback) o0).onDestroyActionMode(arg1);
        return;
    }

    /** onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z */
    public static int onPrepareActionMode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).recomputeProcessTextMenuItems(arg2);
        o0 = ((api.androidx.core.widget.TextViewCompat$OreoCallback) self).mCallback;
        iA1 = ((api.android.view.ActionMode$Callback) o0).onPrepareActionMode(arg1, arg2);
        return iA1;
    }
}
