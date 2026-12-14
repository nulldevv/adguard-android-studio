package lowered.androidx.appcompat.view;

/** androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper */
public final class SupportActionModeWrapper$CallbackWrapper {
    /** Ljava/util/ArrayList; */
    public Object mActionModes;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mMenus;
    /** Landroid/view/ActionMode$Callback; */
    public Object mWrappedCallback;

    /** <init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mContext = arg1;
        ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mWrappedCallback = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mActionModes = arg1;
        arg1 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) arg1).$init();
        ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mMenus = arg1;
        return;
    }

    /** getMenuWrapper(Landroid/view/Menu;)Landroid/view/Menu; */
    public static Object getMenuWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mMenus;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.Menu.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.menu.MenuWrapperICS.$allocate();
                    o1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mContext;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.internal.view.SupportMenu.class);
                    ((api.androidx.appcompat.view.menu.MenuWrapperICS) o0).$init(o1, o2);
                    o1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mMenus;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getActionModeWrapper(Landroidx/appcompat/view/ActionMode;)Landroid/view/ActionMode; */
    public static Object getActionModeWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mActionModes;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mActionModes;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.SupportActionModeWrapper.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.appcompat.view.SupportActionModeWrapper) o2).mWrappedObject;
                    if (o3 != arg1) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    o0 = api.androidx.appcompat.view.SupportActionModeWrapper.$allocate();
                    o1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mContext;
                    ((api.androidx.appcompat.view.SupportActionModeWrapper) o0).$init(o1, arg1);
                    arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mActionModes;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    return o0;
            }
        }
    }

    /** onActionItemClicked(Landroidx/appcompat/view/ActionMode;Landroid/view/MenuItem;)Z */
    public static int onActionItemClicked(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mWrappedCallback;
        arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getActionModeWrapper(arg1);
        o1 = api.androidx.appcompat.view.menu.MenuItemWrapperICS.$allocate();
        o2 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mContext;
        arg2 = bridge.Runtime.cast(arg2, api.androidx.core.internal.view.SupportMenuItem.class);
        ((api.androidx.appcompat.view.menu.MenuItemWrapperICS) o1).$init(o2, arg2);
        iA1 = ((api.android.view.ActionMode$Callback) o0).onActionItemClicked(arg1, o1);
        return iA1;
    }

    /** onCreateActionMode(Landroidx/appcompat/view/ActionMode;Landroid/view/Menu;)Z */
    public static int onCreateActionMode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mWrappedCallback;
        arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getActionModeWrapper(arg1);
        arg2 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getMenuWrapper(arg2);
        iA1 = ((api.android.view.ActionMode$Callback) o0).onCreateActionMode(arg1, arg2);
        return iA1;
    }

    /** onDestroyActionMode(Landroidx/appcompat/view/ActionMode;)V */
    public static void onDestroyActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mWrappedCallback;
        arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getActionModeWrapper(arg1);
        ((api.android.view.ActionMode$Callback) o0).onDestroyActionMode(arg1);
        return;
    }

    /** onPrepareActionMode(Landroidx/appcompat/view/ActionMode;Landroid/view/Menu;)Z */
    public static int onPrepareActionMode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).mWrappedCallback;
        arg1 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getActionModeWrapper(arg1);
        arg2 = ((api.androidx.appcompat.view.SupportActionModeWrapper$CallbackWrapper) self).getMenuWrapper(arg2);
        iA1 = ((api.android.view.ActionMode$Callback) o0).onPrepareActionMode(arg1, arg2);
        return iA1;
    }
}
