package lowered.r4;

/** TvTabMenu.kt (r4.a) */
public final class TvTabMenu {
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/util/ArrayList; */
    public Object menuItems;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r4.TvTabMenu) self).context = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.r4.TvTabMenu) self).menuItems = context;
        return;
    }

    /** a()Ljava/util/ArrayList; */
    public static Object getMenuItems(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r4.TvTabMenu) self).menuItems;
        return o0;
    }

    /** add(I)Landroid/view/MenuItem; */
    public static Object add(Object self, int titleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.r4.TvTabMenuItem.$allocate();
        o1 = ((api.r4.TvTabMenu) self).context;
        i4 = 0;
        o4 = null;
        o5 = ((api.android.content.Context) o1).getString(titleRes);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.r4.TvTabMenuItem) o0).$init(o1, i2, i3, i4, o5);
        oA1 = ((api.r4.TvTabMenu) self).menuItems;
        ((api.java.util.ArrayList) oA1).add(o6);
        return o6;
    }

    /** add(IIII)Landroid/view/MenuItem; */
    public static Object add2(Object self, int groupId, int itemId, int order, int titleRes) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.r4.TvTabMenuItem.$allocate();
        o1 = ((api.r4.TvTabMenu) self).context;
        o5 = ((api.android.content.Context) o1).getString(titleRes);
        o0 = o6;
        i2 = itemId;
        i3 = groupId;
        i4 = order;
        ((api.r4.TvTabMenuItem) o0).$init(o1, i2, i3, i4, o5);
        oA1 = ((api.r4.TvTabMenu) self).menuItems;
        ((api.java.util.ArrayList) oA1).add(o6);
        return o6;
    }

    /** add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add3(Object self, int groupId, int itemId, int order, Object title) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.r4.TvTabMenuItem.$allocate();
        o1 = ((api.r4.TvTabMenu) self).context;
        o0 = o6;
        i2 = itemId;
        i3 = groupId;
        i4 = order;
        o5 = title;
        ((api.r4.TvTabMenuItem) o0).$init(o1, i2, i3, i4, o5);
        oA1 = ((api.r4.TvTabMenu) self).menuItems;
        ((api.java.util.ArrayList) oA1).add(o6);
        return o6;
    }

    /** add(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add4(Object self, Object title) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.r4.TvTabMenuItem.$allocate();
        o1 = ((api.r4.TvTabMenu) self).context;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i2 = 0;
        o2 = null;
        o0 = o6;
        o5 = title;
        ((api.r4.TvTabMenuItem) o0).$init(o1, i2, i3, i4, o5);
        title = ((api.r4.TvTabMenu) self).menuItems;
        ((api.java.util.ArrayList) title).add(o6);
        return o6;
    }

    /** addIntentOptions(IIILandroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I[Landroid/view/MenuItem;)I */
    public static int addIntentOptions(Object self, int groupId, int itemId, int order, Object caller, Object specifics, Object intent, int flags, Object outSpecificItems) throws Throwable {
        Object oA1 = null;
        groupId = 0;
        oA1 = null;
        return groupId;
    }

    /** addSubMenu(I)Landroid/view/SubMenu; */
    public static Object addSubMenu(Object self, int titleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.r4.TvTabSubMenu.$allocate();
        o7 = api.r4.TvTabMenuItem.$allocate();
        o2 = ((api.r4.TvTabMenu) self).context;
        i5 = 0;
        o5 = null;
        o6 = ((api.android.content.Context) o2).getString(titleRes);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o7;
        ((api.r4.TvTabMenuItem) o1).$init(o2, i3, i4, i5, o6);
        oA1 = ((api.r4.TvTabMenu) self).context;
        ((api.r4.TvTabSubMenu) o0).$init(o7, oA1);
        return o0;
    }

    /** addSubMenu(IIII)Landroid/view/SubMenu; */
    public static Object addSubMenu2(Object self, int groupId, int itemId, int order, int titleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.r4.TvTabSubMenu.$allocate();
        o7 = api.r4.TvTabMenuItem.$allocate();
        o2 = ((api.r4.TvTabMenu) self).context;
        o6 = ((api.android.content.Context) o2).getString(titleRes);
        o1 = o7;
        i3 = itemId;
        i4 = groupId;
        i5 = order;
        ((api.r4.TvTabMenuItem) o1).$init(o2, i3, i4, i5, o6);
        oA1 = ((api.r4.TvTabMenu) self).context;
        ((api.r4.TvTabSubMenu) o0).$init(o7, oA1);
        return o0;
    }

    /** addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu3(Object self, int groupId, int itemId, int order, Object title) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.r4.TvTabSubMenu.$allocate();
        o7 = api.r4.TvTabMenuItem.$allocate();
        o2 = ((api.r4.TvTabMenu) self).context;
        o1 = o7;
        i3 = itemId;
        i4 = groupId;
        i5 = order;
        o6 = title;
        ((api.r4.TvTabMenuItem) o1).$init(o2, i3, i4, i5, o6);
        oA1 = ((api.r4.TvTabMenu) self).context;
        ((api.r4.TvTabSubMenu) o0).$init(o7, oA1);
        return o0;
    }

    /** addSubMenu(Ljava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu4(Object self, Object title) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.r4.TvTabSubMenu.$allocate();
        o7 = api.r4.TvTabMenuItem.$allocate();
        o2 = ((api.r4.TvTabMenu) self).context;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = o7;
        o6 = title;
        ((api.r4.TvTabMenuItem) o1).$init(o2, i3, i4, i5, o6);
        title = ((api.r4.TvTabMenu) self).context;
        ((api.r4.TvTabSubMenu) o0).$init(o7, title);
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r4.TvTabMenu) self).menuItems;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** findItem(I)Landroid/view/MenuItem; */
    public static Object findItem(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r4.TvTabMenu) self).menuItems;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.r4.TvTabMenuItem.class);
                    i2 = ((api.r4.TvTabMenuItem) o2).getItemId();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.android.view.MenuItem.class);
                    return o1;
            }
        }
    }

    /** getItem(I)Landroid/view/MenuItem; */
    public static Object getItem(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.r4.TvTabMenu) self).menuItems;
        oA1 = api.n6.q.p0(o0, index);
        oA1 = bridge.Runtime.cast(oA1, api.android.view.MenuItem.class);
        return oA1;
    }

    /** hasVisibleItems()Z */
    public static int hasVisibleItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r4.TvTabMenu) self).menuItems;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r4.TvTabMenuItem.class);
                    i1 = ((api.r4.TvTabMenuItem) o1).isVisible();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** isShortcutKey(ILandroid/view/KeyEvent;)Z */
    public static int isShortcutKey(Object self, int keyCode, Object event) throws Throwable {
        Object oA1 = null;
        keyCode = 0;
        oA1 = null;
        return keyCode;
    }

    /** performIdentifierAction(II)Z */
    public static int performIdentifierAction(Object self, int id, int flags) throws Throwable {
        Object oA1 = null;
        id = 0;
        oA1 = null;
        return id;
    }

    /** performShortcut(ILandroid/view/KeyEvent;I)Z */
    public static int performShortcut(Object self, int keyCode, Object event, int flags) throws Throwable {
        Object oA1 = null;
        keyCode = 0;
        oA1 = null;
        return keyCode;
    }

    /** removeGroup(I)V */
    public static void removeGroup(Object self, int groupId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r4.TvTabMenu) self).menuItems;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.r4.TvTabMenuItem.class);
                    i3 = ((api.r4.TvTabMenuItem) o3).getGroupId();
                    if (i3 != groupId) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    oA1 = ((api.r4.TvTabMenu) self).menuItems;
                    ((api.java.util.ArrayList) oA1).removeAll(o1);
                    return;
            }
        }
    }

    /** removeItem(I)V */
    public static void removeItem(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r4.TvTabMenu) self).menuItems;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.r4.TvTabMenuItem.class);
                    i2 = ((api.r4.TvTabMenuItem) o2).getItemId();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.r4.TvTabMenuItem.class);
                    oA1 = ((api.r4.TvTabMenu) self).menuItems;
                    oA1 = api.kotlin.jvm.internal.TypeIntrinsics.a(oA1);
                    ((api.java.util.Collection) oA1).remove(o1);
                    return;
            }
        }
    }

    /** setGroupCheckable(IZZ)V */
    public static void setGroupCheckable(Object self, int group, int checkable, int exclusive) throws Throwable {
        return;
    }

    /** setGroupEnabled(IZ)V */
    public static void setGroupEnabled(Object self, int group, int enabled) throws Throwable {
        return;
    }

    /** setGroupVisible(IZ)V */
    public static void setGroupVisible(Object self, int group, int visible) throws Throwable {
        return;
    }

    /** setQwertyMode(Z)V */
    public static void setQwertyMode(Object self, int isQwerty) throws Throwable {
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.r4.TvTabMenu) self).menuItems;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }
}
