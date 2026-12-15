package lowered.com.google.android.material.internal;

/** NavigationMenuPresenter.java (com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) */
public final class NavigationMenuPresenter$NavigationMenuAdapter {
    public static final String STATE_ACTION_VIEWS = "android:menu:action_views";
    public static final String STATE_CHECKED_ITEM = "android:menu:checked";
    public static final int VIEW_TYPE_HEADER = 3;
    public static final int VIEW_TYPE_NORMAL = 0;
    public static final int VIEW_TYPE_SEPARATOR = 2;
    public static final int VIEW_TYPE_SUBHEADER = 1;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object checkedItem;
    /** Ljava/util/ArrayList; */
    public Object items;
    /** Lcom/google/android/material/internal/NavigationMenuPresenter; */
    public Object this$0;
    public boolean updateSuspended;

    /** <init>(Lcom/google/android/material/internal/NavigationMenuPresenter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$init();
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items = arg1;
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).prepareMenuItems();
        return;
    }

    /** access$100(Lcom/google/android/material/internal/NavigationMenuPresenter$NavigationMenuAdapter;I)I */
    public static int access$100(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) arg1).adjustItemPositionForA11yDelegate(arg2);
        return iA0;
    }

    /** adjustItemPositionForA11yDelegate(I)I */
    public static int adjustItemPositionForA11yDelegate(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = arg1;
                case 1:
                    if (i0 >= arg1) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o2).adapter;
                    i2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o2).getItemViewType(i0);
                    i3 = 2;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i1 = i1 + -1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    oA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    oA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) oA1).headerLayout;
                    arg1 = ((api.android.view.ViewGroup) oA1).getChildCount();
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    i1 = i1 + -1;
                case 7:
                    return i1;
            }
        }
    }

    /** appendTransparentIconIfMissing(II)V */
    public static void appendTransparentIconIfMissing(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o0 = ((api.java.util.ArrayList) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    i1 = 1;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o0).needsEmptyIcon = i1;
                    arg1 = arg1 + 1;
                    block = 0; continue;
                case 2:
                    return;
            }
        }
    }

    /** prepareMenuItems()V */
    public static void prepareMenuItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).updateSuspended;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 1;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).updateSuspended = i1;
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    ((api.java.util.ArrayList) o2).clear();
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    o3 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuHeaderItem.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuHeaderItem) o3).$init();
                    ((api.java.util.ArrayList) o2).add(o3);
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).this$0;
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o2).menu;
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) o2).getVisibleItems();
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    i5 = i3;
                    i6 = i5;
                    i7 = i6;
                case 3:
                    if (i5 >= i2) { block = 37; continue; }
                case 4:
                    o8 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).this$0;
                    o8 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o8).menu;
                    o8 = ((api.androidx.appcompat.view.menu.MenuBuilder) o8).getVisibleItems();
                    o8 = ((api.java.util.ArrayList) o8).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).isChecked();
                    if (i9 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).setCheckedItem(o8);
                case 6:
                    i9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).isCheckable();
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).setExclusiveCheckable(i3);
                case 8:
                    i9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).hasSubMenu();
                    if (i9 == 0) { block = 26; continue; }
                case 9:
                    o9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).getSubMenu();
                    i10 = ((api.android.view.Menu) o9).hasVisibleItems();
                    if (i10 == 0) { block = 36; continue; }
                case 10:
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o10 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    o11 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem.$allocate();
                    o12 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).this$0;
                    i12 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o12).paddingSeparator;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem) o11).$init(i12, i3);
                    ((api.java.util.ArrayList) o10).add(o11);
                case 12:
                    o10 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    o11 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o11).$init(o8);
                    ((api.java.util.ArrayList) o10).add(o11);
                    o10 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    i10 = ((api.java.util.ArrayList) o10).size();
                    i11 = ((api.android.view.Menu) o9).size();
                    i12 = i3;
                    i13 = i12;
                case 13:
                    if (i12 >= i11) { block = 24; continue; }
                case 14:
                    o14 = ((api.android.view.Menu) o9).getItem(i12);
                    o14 = bridge.Runtime.cast(o14, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).isVisible();
                    if (i15 == 0) { block = 23; continue; }
                case 15:
                    if (i13 != 0) { block = 18; continue; }
                case 16:
                    o15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).getIcon();
                    if (o15 == null) { block = 18; continue; }
                case 17:
                    i13 = i1;
                case 18:
                    i15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).isCheckable();
                    if (i15 == 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o14).setExclusiveCheckable(i3);
                case 20:
                    i15 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).isChecked();
                    if (i15 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).setCheckedItem(o8);
                case 22:
                    o15 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    o1 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o1).$init(o14);
                    ((api.java.util.ArrayList) o15).add(o1);
                case 23:
                    i12 = i12 + 1;
                    i1 = 1;
                    block = 13; continue;
                case 24:
                    if (i13 == 0) { block = 36; continue; }
                case 25:
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).appendTransparentIconIfMissing(i10, i1);
                    block = 36; continue;
                case 26:
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).getGroupId();
                    if (i1 == i4) { block = 32; continue; }
                case 27:
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    i7 = ((api.java.util.ArrayList) o4).size();
                    o4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).getIcon();
                    if (o4 == null) { block = 29; continue; }
                case 28:
                    i6 = 1;
                    block = 30; continue;
                case 29:
                    i6 = i3;
                case 30:
                    if (i5 == 0) { block = 35; continue; }
                case 31:
                    i7 = i7 + 1;
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    o9 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem.$allocate();
                    o10 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).this$0;
                    i10 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).paddingSeparator;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem) o9).$init(i10, i10);
                    ((api.java.util.ArrayList) o4).add(o9);
                    block = 35; continue;
                case 32:
                    if (i6 != 0) { block = 35; continue; }
                case 33:
                    o4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o8).getIcon();
                    if (o4 == null) { block = 35; continue; }
                case 34:
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).appendTransparentIconIfMissing(i7, i4);
                    i6 = 1;
                case 35:
                    o4 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o4).$init(o8);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o4).needsEmptyIcon = i6;
                    o8 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).items;
                    ((api.java.util.ArrayList) o8).add(o4);
                    i4 = i1;
                case 36:
                    i5 = i5 + 1;
                    i1 = 1;
                    block = 3; continue;
                case 37:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o0).updateSuspended = i3;
                    return;
            }
        }
    }

    /** setAccessibilityDelegate(Landroid/view/View;IZ)V */
    public static void setAccessibilityDelegate(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1.$allocate();
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter$1) o0).$init(self, arg2, arg3);
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
        return;
    }

    /** createInstanceState()Landroid/os/Bundle; */
    public static Object createInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).checkedItem;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "android:menu:checked";
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getItemId();
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 2:
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init();
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 11; continue; }
                case 4:
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuItem.class);
                    i5 = (o4 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o4).getMenuItem();
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getActionView();
                    block = 8; continue;
                case 7:
                    i5 = 0;
                    o5 = null;
                case 8:
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = api.com.google.android.material.internal.ParcelableSparseArray.$allocate();
                    ((api.com.google.android.material.internal.ParcelableSparseArray) o6).$init();
                    ((api.android.view.View) o5).saveHierarchyState(o6);
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getItemId();
                    ((api.android.util.SparseArray) o1).put(i4, o6);
                case 10:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 11:
                    o2 = "android:menu:action_views";
                    ((api.android.os.Bundle) o0).putSparseParcelableArray(o2, o1);
                    return o0;
            }
        }
    }

    /** getCheckedItem()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getCheckedItem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).checkedItem;
        return o0;
    }

    /** getItemCount()I */
    public static int getItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg1;
        return l0;
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuItem.class);
                    i0 = (oA1 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 2;
                    return arg1;
                case 2:
                    i0 = (oA1 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuHeaderItem ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 3;
                    return arg1;
                case 4:
                    i0 = (oA1 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    oA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) oA1).getMenuItem();
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).hasSubMenu();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = 1;
                    return arg1;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 8:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Unknown item type.";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** getRowCount()I */
    public static int getRowCount(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).headerLayout;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    o3 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o3 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o3).adapter;
                    i3 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o3).getItemCount();
                    if (i1 >= i3) { block = 8; continue; }
                case 4:
                    o3 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o3 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o3).adapter;
                    i3 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) o3).getItemViewType(i1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    if (i3 != i2) { block = 7; continue; }
                case 6:
                    i0 = i0 + 1;
                case 7:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.NavigationMenuPresenter$ViewHolder.class);
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onBindViewHolder(Lcom/google/android/material/internal/NavigationMenuPresenter$ViewHolder;I)V */
    public static void onBindViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).getItemViewType(arg2);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i2 = 3;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    block = 24; continue;
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).setAccessibilityDelegate(arg1, arg2, i1);
                    block = 24; continue;
                case 6:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    oA2 = ((api.java.util.ArrayList) o0).get(arg2);
                    oA2 = bridge.Runtime.cast(oA2, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem.class);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).dividerInsetStart;
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem) oA2).getPaddingTop();
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o2).dividerInsetEnd;
                    arg2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuSeparatorItem) oA2).getPaddingBottom();
                    ((api.android.view.View) arg1).setPadding(i0, i1, i2, arg2);
                    block = 24; continue;
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o0).getMenuItem();
                    o0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).getTitle();
                    ((api.android.widget.TextView) arg1).setText(o0);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).subheaderTextAppearance;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(arg1, i0);
                case 9:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).subheaderInsetStart;
                    i2 = ((api.android.view.View) arg1).getPaddingTop();
                    o3 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i3 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o3).subheaderInsetEnd;
                    i4 = ((api.android.view.View) arg1).getPaddingBottom();
                    ((api.android.widget.TextView) arg1).setPadding(i0, i2, i3, i4);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).subheaderColor;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.android.widget.TextView) arg1).setTextColor(o0);
                case 11:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).setAccessibilityDelegate(arg1, arg2, i1);
                    block = 24; continue;
                case 12:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.NavigationMenuItemView.class);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).iconTintList;
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setIconTintList(o0);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).textAppearance;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setTextAppearance(i0);
                case 14:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).textColor;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setTextColor(o0);
                case 16:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).itemBackground;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getConstantState();
                    o0 = ((api.android.graphics.drawable.Drawable$ConstantState) o0).newDrawable();
                    block = 19; continue;
                case 18:
                    i0 = 0;
                    o0 = null;
                case 19:
                    api.androidx.core.view.ViewCompat.setBackground(arg1, o0);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).itemForeground;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.android.graphics.drawable.RippleDrawable) o0).getConstantState();
                    o0 = ((api.android.graphics.drawable.Drawable$ConstantState) o0).newDrawable();
                    ((api.com.google.android.material.internal.ForegroundLinearLayout) arg1).setForeground(o0);
                case 21:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o0).needsEmptyIcon;
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setNeedsEmptyIcon(i1);
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o1).itemHorizontalPadding;
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o1).itemVerticalPadding;
                    ((api.android.view.View) arg1).setPadding(i2, i1, i2, i1);
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o1).itemIconPadding;
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setIconPadding(i1);
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o1).hasCustomItemIconSize;
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    i1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o1).itemIconSize;
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setIconSize(i1);
                case 23:
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    i1 = api.com.google.android.material.internal.NavigationMenuPresenter.access$000(o1);
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).setMaxLines(i1);
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o0).getMenuItem();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).initialize(o0, i1);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).setAccessibilityDelegate(arg1, arg2, i1);
                case 24:
                    return;
            }
        }
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).onCreateViewHolder(arg1, arg2);
        return arg1;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/google/android/material/internal/NavigationMenuPresenter$ViewHolder; */
    public static Object onCreateViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    if (arg2 == i0) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    if (arg2 == i0) { block = 6; continue; }
                case 3:
                    iA1 = 3;
                    if (arg2 == iA1) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    arg1 = api.com.google.android.material.internal.NavigationMenuPresenter$HeaderViewHolder.$allocate();
                    oA2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    oA2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) oA2).headerLayout;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$HeaderViewHolder) arg1).$init(oA2);
                    return arg1;
                case 6:
                    oA2 = api.com.google.android.material.internal.NavigationMenuPresenter$SeparatorViewHolder.$allocate();
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).layoutInflater;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$SeparatorViewHolder) oA2).$init(o0, arg1);
                    return oA2;
                case 7:
                    oA2 = api.com.google.android.material.internal.NavigationMenuPresenter$SubheaderViewHolder.$allocate();
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).layoutInflater;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$SubheaderViewHolder) oA2).$init(o0, arg1);
                    return oA2;
                case 8:
                    oA2 = api.com.google.android.material.internal.NavigationMenuPresenter$NormalViewHolder.$allocate();
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).this$0;
                    o1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).layoutInflater;
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).onClickListener;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NormalViewHolder) oA2).$init(o1, arg1, o0);
                    return oA2;
            }
        }
    }

    /** onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewRecycled(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.NavigationMenuPresenter$ViewHolder.class);
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).onViewRecycled(arg1);
        return;
    }

    /** onViewRecycled(Lcom/google/android/material/internal/NavigationMenuPresenter$ViewHolder;)V */
    public static void onViewRecycled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NormalViewHolder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.NavigationMenuItemView.class);
                    ((api.com.google.android.material.internal.NavigationMenuItemView) arg1).recycle();
                case 2:
                    return;
            }
        }
    }

    /** restoreInstanceState(Landroid/os/Bundle;)V */
    public static void restoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android:menu:checked";
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i2 = 1;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).updateSuspended = i2;
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = i1;
                case 2:
                    if (i3 >= i2) { block = 8; continue; }
                case 3:
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuItem.class);
                    i5 = (o4 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    o4 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o4).getMenuItem();
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getItemId();
                    if (i5 != i0) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).setCheckedItem(o4);
                    block = 8; continue;
                case 7:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 8:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).updateSuspended = i1;
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).prepareMenuItems();
                case 9:
                    o0 = "android:menu:action_views";
                    arg1 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o0);
                    if (arg1 == null) { block = 22; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 11:
                    if (i1 >= i0) { block = 22; continue; }
                case 12:
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).items;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuItem.class);
                    i3 = (o2 instanceof api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem ? 1 : 0);
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem.class);
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuTextItem) o2).getMenuItem();
                    if (o2 != null) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    o3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getActionView();
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getItemId();
                    o2 = ((api.android.util.SparseArray) arg1).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.internal.ParcelableSparseArray.class);
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    ((api.android.view.View) o3).restoreHierarchyState(o2);
                case 21:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 22:
                    return;
            }
        }
    }

    /** setCheckedItem(Landroidx/appcompat/view/menu/MenuItemImpl;)V */
    public static void setCheckedItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).checkedItem;
                    if (o0 == arg1) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isCheckable();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).checkedItem;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).setChecked(i1);
                case 5:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).checkedItem = arg1;
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).setChecked(i0);
                case 6:
                    return;
            }
        }
    }

    /** setUpdateSuspended(Z)V */
    public static void setUpdateSuspended(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).updateSuspended = arg1;
        return;
    }

    /** update()V */
    public static void update(Object self) throws Throwable {
        ((api.com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter) self).prepareMenuItems();
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).notifyDataSetChanged();
        return;
    }
}
