package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.MenuWrapperICS */
public final class MenuWrapperICS {
    /** Landroidx/core/internal/view/SupportMenu; */
    public Object mWrappedObject;

    /** <init>(Landroid/content/Context;Landroidx/core/internal/view/SupportMenu;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).$init(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrapped Object can not be null.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** add(I)Landroid/view/MenuItem; */
    public static Object add(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).add(arg1);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(oA1);
        return oA1;
    }

    /** add(IIII)Landroid/view/MenuItem; */
    public static Object add$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).add(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(oA1);
        return oA1;
    }

    /** add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add$3(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).add(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(oA1);
        return oA1;
    }

    /** add(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        arg1 = ((api.android.view.Menu) o0).add(arg1);
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(arg1);
        return arg1;
    }

    /** addIntentOptions(IIILandroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I[Landroid/view/MenuItem;)I */
    public static int addIntentOptions(Object self, int arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg8;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o2 = new api.android.view.MenuItem[i2];
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o3 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) o0).mWrappedObject;
                    i4 = arg1;
                    i5 = arg2;
                    i6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    o9 = arg6;
                    i10 = arg7;
                    o11 = o2;
                    i3 = ((api.android.view.Menu) o3).addIntentOptions(i4, i5, i6, o7, o8, o9, i10, o11);
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    i4 = java.lang.reflect.Array.getLength(o2);
                    i5 = 0;
                    o5 = null;
                case 5:
                    if (i5 >= i4) { block = 7; continue; }
                case 6:
                    o6 = ((Object[]) o2)[i5];
                    o6 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(o6);
                    ((Object[]) o1)[i5] = o6;
                    i5 = i5 + 1;
                    block = 5; continue;
                case 7:
                    return i3;
            }
        }
    }

    /** addSubMenu(I)Landroid/view/SubMenu; */
    public static Object addSubMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).addSubMenu(arg1);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getSubMenuWrapper(oA1);
        return oA1;
    }

    /** addSubMenu(IIII)Landroid/view/SubMenu; */
    public static Object addSubMenu$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).addSubMenu(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getSubMenuWrapper(oA1);
        return oA1;
    }

    /** addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu$3(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).addSubMenu(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getSubMenuWrapper(oA1);
        return oA1;
    }

    /** addSubMenu(Ljava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        arg1 = ((api.android.view.Menu) o0).addSubMenu(arg1);
        arg1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getSubMenuWrapper(arg1);
        return arg1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).internalClear();
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).clear();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).close();
        return;
    }

    /** findItem(I)Landroid/view/MenuItem; */
    public static Object findItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).findItem(arg1);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(oA1);
        return oA1;
    }

    /** getItem(I)Landroid/view/MenuItem; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        oA1 = ((api.android.view.Menu) o0).getItem(arg1);
        oA1 = ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).getMenuItemWrapper(oA1);
        return oA1;
    }

    /** hasVisibleItems()Z */
    public static int hasVisibleItems(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.Menu) o0).hasVisibleItems();
        return i0;
    }

    /** isShortcutKey(ILandroid/view/KeyEvent;)Z */
    public static int isShortcutKey(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        arg1 = ((api.android.view.Menu) o0).isShortcutKey(arg1, arg2);
        return arg1;
    }

    /** performIdentifierAction(II)Z */
    public static int performIdentifierAction(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        arg1 = ((api.android.view.Menu) o0).performIdentifierAction(arg1, arg2);
        return arg1;
    }

    /** performShortcut(ILandroid/view/KeyEvent;I)Z */
    public static int performShortcut(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        arg1 = ((api.android.view.Menu) o0).performShortcut(arg1, arg2, arg3);
        return arg1;
    }

    /** removeGroup(I)V */
    public static void removeGroup(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).internalRemoveGroup(arg1);
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).removeGroup(arg1);
        return;
    }

    /** removeItem(I)V */
    public static void removeItem(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.BaseMenuWrapper) self).internalRemoveItem(arg1);
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).removeItem(arg1);
        return;
    }

    /** setGroupCheckable(IZZ)V */
    public static void setGroupCheckable(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).setGroupCheckable(arg1, arg2, arg3);
        return;
    }

    /** setGroupEnabled(IZ)V */
    public static void setGroupEnabled(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).setGroupEnabled(arg1, arg2);
        return;
    }

    /** setGroupVisible(IZ)V */
    public static void setGroupVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).setGroupVisible(arg1, arg2);
        return;
    }

    /** setQwertyMode(Z)V */
    public static void setQwertyMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        ((api.android.view.Menu) o0).setQwertyMode(arg1);
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuWrapperICS) self).mWrappedObject;
        i0 = ((api.android.view.Menu) o0).size();
        return i0;
    }
}
