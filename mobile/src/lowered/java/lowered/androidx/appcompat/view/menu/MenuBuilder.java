package lowered.androidx.appcompat.view.menu;

/** MenuBuilder.java (androidx.appcompat.view.menu.MenuBuilder) */
public final class MenuBuilder {
    public static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    public static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    public static final String PRESENTER_KEY = "android:menu:presenters";
    public static final String TAG = "MenuBuilder";
    /** [I */
    public static int[] sCategoryToOrder;
    /** Ljava/util/ArrayList; */
    public Object mActionItems;
    /** Landroidx/appcompat/view/menu/MenuBuilder$Callback; */
    public Object mCallback;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/view/ContextMenu$ContextMenuInfo; */
    public Object mCurrentMenuInfo;
    public int mDefaultShowAsAction;
    /** Landroidx/appcompat/view/menu/MenuItemImpl; */
    public Object mExpandedItem;
    public boolean mGroupDividerEnabled;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mHeaderIcon;
    /** Ljava/lang/CharSequence; */
    public Object mHeaderTitle;
    /** Landroid/view/View; */
    public Object mHeaderView;
    public boolean mIsActionItemsStale;
    public boolean mIsClosing;
    public boolean mIsVisibleItemsStale;
    /** Ljava/util/ArrayList; */
    public Object mItems;
    public boolean mItemsChangedWhileDispatchPrevented;
    /** Ljava/util/ArrayList; */
    public Object mNonActionItems;
    public boolean mOptionalIconsVisible;
    public boolean mOverrideVisibleItems;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mPresenters;
    public boolean mPreventDispatchingItemsChanged;
    public boolean mQwertyMode;
    /** Landroid/content/res/Resources; */
    public Object mResources;
    public boolean mShortcutsVisible;
    public boolean mStructureChangedWhileDispatchPrevented;
    /** Ljava/util/ArrayList; */
    public Object mTempShortcutItemList;
    /** Ljava/util/ArrayList; */
    public Object mVisibleItems;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 6;
        o0 = new int[i0];
        ((int[]) o0)[0] = 1;
        ((int[]) o0)[1] = 4;
        ((int[]) o0)[2] = 5;
        ((int[]) o0)[3] = 3;
        ((int[]) o0)[4] = 2;
        ((int[]) o0)[5] = 0;
        api.androidx.appcompat.view.menu.MenuBuilder.sCategoryToOrder = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mDefaultShowAsAction = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mStructureChangedWhileDispatchPrevented = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mOptionalIconsVisible = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsClosing = i0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mTempShortcutItemList = o1;
        o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters = o1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mGroupDividerEnabled = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext = arg1;
        arg1 = ((api.android.content.Context) arg1).getResources();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mVisibleItems = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsVisibleItemsStale = iA1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mActionItems = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems = o0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = iA1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).setShortcutsVisibleInner(iA1);
        return;
    }

    /** createNewMenuItem(IIIILjava/lang/CharSequence;I)Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object createNewMenuItem(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        o8 = api.androidx.appcompat.view.menu.MenuItemImpl.$allocate();
        o0 = o8;
        o1 = self;
        i2 = arg1;
        i3 = arg2;
        i4 = arg3;
        i5 = arg4;
        o6 = arg5;
        i7 = arg6;
        ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).$init(o1, i2, i3, i4, i5, o6, i7);
        return o8;
    }

    /** dispatchPresenterUpdate(Z)V */
    public static void dispatchPresenterUpdate(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).stopDispatchingItemsChanged();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).remove(o1);
                    block = 3; continue;
                case 6:
                    ((api.androidx.appcompat.view.menu.MenuPresenter) o2).updateMenuView(arg1);
                    block = 3; continue;
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).startDispatchingItemsChanged();
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android:menu:presenters";
                    arg1 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o0);
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).remove(o1);
                    block = 4; continue;
                case 7:
                    i1 = ((api.androidx.appcompat.view.menu.MenuPresenter) o2).getId();
                    if (i1 <= 0) { block = 4; continue; }
                case 8:
                    o1 = ((api.android.util.SparseArray) arg1).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.os.Parcelable.class);
                    if (o1 == null) { block = 4; continue; }
                case 9:
                    ((api.androidx.appcompat.view.menu.MenuPresenter) o2).onRestoreInstanceState(o1);
                    block = 4; continue;
                case 10:
                    return;
            }
        }
    }

    /** dispatchSaveInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                    o3 = ((api.java.lang.ref.Reference) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o3).remove(o2);
                    block = 3; continue;
                case 6:
                    i2 = ((api.androidx.appcompat.view.menu.MenuPresenter) o3).getId();
                    if (i2 <= 0) { block = 3; continue; }
                case 7:
                    o3 = ((api.androidx.appcompat.view.menu.MenuPresenter) o3).onSaveInstanceState();
                    if (o3 == null) { block = 3; continue; }
                case 8:
                    ((api.android.util.SparseArray) o0).put(i2, o3);
                    block = 3; continue;
                case 9:
                    o1 = "android:menu:presenters";
                    ((api.android.os.Bundle) arg1).putSparseParcelableArray(o1, o0);
                    return;
            }
        }
    }

    /** dispatchSubMenuSelected(Landroidx/appcompat/view/menu/SubMenuBuilder;Landroidx/appcompat/view/menu/MenuPresenter;)Z */
    public static int dispatchSubMenuSelected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.view.menu.MenuPresenter) arg2).onSubMenuSelected(arg1);
                case 4:
                    arg2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    arg2 = ((api.java.util.concurrent.CopyOnWriteArrayList) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o0).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).remove(o0);
                    block = 5; continue;
                case 8:
                    if (i1 != 0) { block = 5; continue; }
                case 9:
                    i0 = ((api.androidx.appcompat.view.menu.MenuPresenter) o2).onSubMenuSelected(arg1);
                    i1 = i0;
                    block = 5; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** findInsertIndex(Ljava/util/ArrayList;I)I */
    public static int findInsertIndex(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getOrdering();
                    if (i1 > arg2) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** getOrdering(I)I */
    public static int getOrdering(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -65536;
                    i0 = i0 & arg1;
                    i0 = i0 >> 16;
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o1 = api.androidx.appcompat.view.menu.MenuBuilder.sCategoryToOrder;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    i0 = ((int[]) o1)[i0];
                    i0 = i0 << 16;
                    i1 = 65535;
                    arg1 = arg1 & i1;
                    arg1 = arg1 | i0;
                    return arg1;
                case 3:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "order does not contain a valid category.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** removeItemAtInt(IZ)V */
    public static void removeItemAtInt(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setHeaderInternal(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V */
    public static void setHeaderInternal(Object self, int arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getResources();
                    i1 = 0;
                    o1 = null;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderView = arg5;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderTitle = o1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderIcon = o1;
                    block = 11; continue;
                case 2:
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderTitle = oA1;
                    block = 6; continue;
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderTitle = arg2;
                case 6:
                    if (arg3 <= 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getContext();
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(oA1, arg3);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderIcon = oA1;
                    block = 10; continue;
                case 8:
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderIcon = arg4;
                case 10:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderView = o1;
                case 11:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg1);
                    return;
            }
        }
    }

    /** setShortcutsVisibleInner(Z)V */
    public static void setShortcutsVisibleInner(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
                    oA1 = ((api.android.content.res.Resources) oA1).getConfiguration();
                    arg1 = ((api.android.content.res.Configuration) oA1).keyboard;
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 2:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
                    oA1 = api.android.view.ViewConfiguration.get(oA1);
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
                    arg1 = api.androidx.core.view.ViewConfigurationCompat.shouldShowMenuShortcutsWhenKeyboardPresent(oA1, o1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mShortcutsVisible = i0;
                    return;
            }
        }
    }

    /** add(I)Landroid/view/MenuItem; */
    public static Object add(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addInternal(i0, i0, i0, oA1);
        return oA1;
    }

    /** add(IIII)Landroid/view/MenuItem; */
    public static Object add$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA4 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
        oA4 = ((api.android.content.res.Resources) o0).getString(arg4);
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addInternal(arg1, arg2, arg3, oA4);
        return oA1;
    }

    /** add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add$3(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addInternal(arg1, arg2, arg3, arg4);
        return oA1;
    }

    /** add(Ljava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object add$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addInternal(i0, i0, i0, arg1);
        return arg1;
    }

    /** addIntentOptions(IIILandroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I[Landroid/view/MenuItem;)I */
    public static int addIntentOptions(Object self, int arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA7 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    i1 = 0;
                    o1 = null;
                    arg4 = ((api.android.content.pm.PackageManager) o0).queryIntentActivityOptions(arg4, arg5, arg6, i1);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.util.List) arg4).size();
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    arg7 = arg7 & 1;
                    if (arg7 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).removeGroup(arg1);
                case 5:
                    if (i1 >= i2) { block = 13; continue; }
                case 6:
                    oA7 = ((api.java.util.List) arg4).get(i1);
                    oA7 = bridge.Runtime.cast(oA7, api.android.content.pm.ResolveInfo.class);
                    o3 = api.android.content.Intent.$allocate();
                    i4 = ((api.android.content.pm.ResolveInfo) oA7).specificIndex;
                    if (i4 >= 0) { block = 8; continue; }
                case 7:
                    o4 = arg6;
                    block = 9; continue;
                case 8:
                    o4 = ((Object[]) arg5)[i4];
                case 9:
                    ((api.android.content.Intent) o3).$init$2(o4);
                    o4 = api.android.content.ComponentName.$allocate();
                    o5 = ((api.android.content.pm.ResolveInfo) oA7).activityInfo;
                    o6 = ((api.android.content.pm.ActivityInfo) o5).applicationInfo;
                    o6 = ((api.android.content.pm.ApplicationInfo) o6).packageName;
                    o5 = ((api.android.content.pm.ActivityInfo) o5).name;
                    ((api.android.content.ComponentName) o4).$init$3(o6, o5);
                    ((api.android.content.Intent) o3).setComponent(o4);
                    o4 = ((api.android.content.pm.ResolveInfo) oA7).loadLabel(o0);
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).add(arg1, arg2, arg3, o4);
                    o5 = ((api.android.content.pm.ResolveInfo) oA7).loadIcon(o0);
                    o4 = ((api.android.view.MenuItem) o4).setIcon(o5);
                    o3 = ((api.android.view.MenuItem) o4).setIntent(o3);
                    if (arg8 == null) { block = 12; continue; }
                case 10:
                    arg7 = ((api.android.content.pm.ResolveInfo) oA7).specificIndex;
                    if (arg7 < 0) { block = 12; continue; }
                case 11:
                    ((Object[]) arg8)[arg7] = o3;
                case 12:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 13:
                    return i2;
            }
        }
    }

    /** addInternal(IIILjava/lang/CharSequence;)Landroid/view/MenuItem; */
    public static Object addInternal(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = api.androidx.appcompat.view.menu.MenuBuilder.getOrdering(arg3);
                    i6 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mDefaultShowAsAction;
                    o0 = self;
                    i1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = i7;
                    o5 = arg4;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).createNewMenuItem(i1, i2, i3, i4, o5, i6);
                    oA2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mCurrentMenuInfo;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).setMenuInfo(oA2);
                case 2:
                    oA2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    arg3 = api.androidx.appcompat.view.menu.MenuBuilder.findInsertIndex(oA2, i7);
                    ((api.java.util.ArrayList) oA2).add(arg3, oA1);
                    arg2 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg2);
                    return oA1;
            }
        }
    }

    /** addMenuPresenter(Landroidx/appcompat/view/menu/MenuPresenter;)V */
    public static void addMenuPresenter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).addMenuPresenter(arg1, o0);
        return;
    }

    /** addMenuPresenter(Landroidx/appcompat/view/menu/MenuPresenter;Landroid/content/Context;)V */
    public static void addMenuPresenter$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
        o1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o1).$init(arg1);
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(o1);
        ((api.androidx.appcompat.view.menu.MenuPresenter) arg1).initForMenu(arg2, self);
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = iA1;
        return;
    }

    /** addSubMenu(I)Landroid/view/SubMenu; */
    public static Object addSubMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addSubMenu(i0, i0, i0, oA1);
        return oA1;
    }

    /** addSubMenu(IIII)Landroid/view/SubMenu; */
    public static Object addSubMenu$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA4 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
        oA4 = ((api.android.content.res.Resources) o0).getString(arg4);
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addSubMenu(arg1, arg2, arg3, oA4);
        return oA1;
    }

    /** addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu$3(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addInternal(arg1, arg2, arg3, arg4);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
        oA2 = api.androidx.appcompat.view.menu.SubMenuBuilder.$allocate();
        oA3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
        ((api.androidx.appcompat.view.menu.SubMenuBuilder) oA2).$init(oA3, self, oA1);
        ((api.androidx.appcompat.view.menu.MenuItemImpl) oA1).setSubMenu(oA2);
        return oA2;
    }

    /** addSubMenu(Ljava/lang/CharSequence;)Landroid/view/SubMenu; */
    public static Object addSubMenu$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).addSubMenu(i0, i0, i0, arg1);
        return arg1;
    }

    /** changeMenuMode()V */
    public static void changeMenuMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuBuilder$Callback) o0).onMenuModeChange(self);
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mExpandedItem;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).collapseItemActionView(o0);
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(i0);
                    return;
            }
        }
    }

    /** clearAll()V */
    public static void clearAll(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged = i0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).clear();
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).clearHeader();
        o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o1).clear();
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged = i1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented = i1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mStructureChangedWhileDispatchPrevented = i1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(i0);
        return;
    }

    /** clearHeader()V */
    public static void clearHeader(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderIcon = o0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderTitle = o0;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderView = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(i0);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(i0);
        return;
    }

    /** close(Z)V */
    public static void close$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsClosing;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsClosing = i0;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).remove(o1);
                    block = 3; continue;
                case 6:
                    ((api.androidx.appcompat.view.menu.MenuPresenter) o2).onCloseMenu(self, arg1);
                    block = 3; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsClosing = arg1;
                    return;
            }
        }
    }

    /** collapseItemActionView(Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int collapseItemActionView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mExpandedItem;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).stopDispatchingItemsChanged();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                    o3 = ((api.java.lang.ref.Reference) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o3).remove(o2);
                    block = 4; continue;
                case 7:
                    i1 = ((api.androidx.appcompat.view.menu.MenuPresenter) o3).collapseItemActionView(self, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 8:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).startDispatchingItemsChanged();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mExpandedItem = arg1;
                case 10:
                    return i1;
            }
        }
    }

    /** dispatchMenuItemSelected(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)Z */
    public static int dispatchMenuItemSelected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mCallback;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuBuilder$Callback) o0).onMenuItemSelected(arg1, arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** expandItemActionView(Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int expandItemActionView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).stopDispatchingItemsChanged();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                    o3 = ((api.java.lang.ref.Reference) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o3).remove(o2);
                    block = 3; continue;
                case 6:
                    i1 = ((api.androidx.appcompat.view.menu.MenuPresenter) o3).expandItemActionView(self, arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).startDispatchingItemsChanged();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mExpandedItem = arg1;
                case 9:
                    return i1;
            }
        }
    }

    /** findGroupIndex(I)I */
    public static int findGroupIndex(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findGroupIndex(arg1, i0);
        return arg1;
    }

    /** findGroupIndex(II)I */
    public static int findGroupIndex$2(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                case 2:
                    if (arg2 >= i0) { block = 6; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getGroupId();
                    if (i1 != arg1) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg2 = arg2 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** findItem(I)Landroid/view/MenuItem; */
    public static Object findItem(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getItemId();
                    if (i3 != arg1) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).hasSubMenu();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getSubMenu();
                    o2 = ((api.android.view.Menu) o2).findItem(arg1);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findItemIndex(I)I */
    public static int findItemIndex(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getItemId();
                    if (i2 != arg1) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** findItemWithShortcutForKey(ILandroid/view/KeyEvent;)Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object findItemWithShortcutForKey(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o7 = null, o9 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mTempShortcutItemList;
                    ((api.java.util.ArrayList) o0).clear();
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItemsWithShortcutForKey(o0, arg1, arg2);
                    i1 = ((api.java.util.ArrayList) o0).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    i1 = ((api.android.view.KeyEvent) arg2).getMetaState();
                    o3 = api.android.view.KeyCharacterMap$KeyData.$allocate();
                    ((api.android.view.KeyCharacterMap$KeyData) o3).$init();
                    ((api.android.view.KeyEvent) arg2).getKeyData(o3);
                    iA2 = ((api.java.util.ArrayList) o0).size();
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (iA2 != i4) { block = 4; continue; }
                case 3:
                    oA1 = ((api.java.util.ArrayList) o0).get(i5);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    return oA1;
                case 4:
                    i4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).isQwertyMode();
                    i6 = i5;
                case 5:
                    if (i6 >= iA2) { block = 18; continue; }
                case 6:
                    o7 = ((api.java.util.ArrayList) o0).get(i6);
                    o7 = bridge.Runtime.cast(o7, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getAlphabeticShortcut();
                    block = 9; continue;
                case 8:
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getNumericShortcut();
                case 9:
                    o9 = ((api.android.view.KeyCharacterMap$KeyData) o3).meta;
                    i10 = ((char[]) o9)[i5];
                    if (i8 != i10) { block = 11; continue; }
                case 10:
                    i10 = i1 & 2;
                    if (i10 == 0) { block = 16; continue; }
                case 11:
                    i10 = 2;
                    i9 = ((char[]) o9)[i10];
                    if (i8 != i9) { block = 13; continue; }
                case 12:
                    i9 = i1 & 2;
                    if (i9 != 0) { block = 16; continue; }
                case 13:
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    i9 = 8;
                    if (i8 != i9) { block = 17; continue; }
                case 15:
                    i8 = 67;
                    if (arg1 != i8) { block = 17; continue; }
                case 16:
                    return o7;
                case 17:
                    i6 = i6 + 1;
                    block = 5; continue;
                case 18:
                    return o2;
            }
        }
    }

    /** findItemsWithShortcutForKey(Ljava/util/List;ILandroid/view/KeyEvent;)V */
    public static void findItemsWithShortcutForKey(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).isQwertyMode();
                    i1 = ((api.android.view.KeyEvent) arg3).getModifiers();
                    o2 = api.android.view.KeyCharacterMap$KeyData.$allocate();
                    ((api.android.view.KeyCharacterMap$KeyData) o2).$init();
                    i3 = ((api.android.view.KeyEvent) arg3).getKeyData(o2);
                    i4 = 67;
                    if (i3 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 == i4) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 4:
                    if (i6 >= i3) { block = 23; continue; }
                case 5:
                    o7 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o7 = ((api.java.util.ArrayList) o7).get(i6);
                    o7 = bridge.Runtime.cast(o7, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).hasSubMenu();
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    o8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getSubMenu();
                    o8 = bridge.Runtime.cast(o8, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o8).findItemsWithShortcutForKey(arg1, arg2, arg3);
                case 7:
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getAlphabeticShortcut();
                    block = 10; continue;
                case 9:
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getNumericShortcut();
                case 10:
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getAlphabeticModifiers();
                    block = 13; continue;
                case 12:
                    i9 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).getNumericModifiers();
                case 13:
                    i10 = 0x1100f;
                    i11 = i1 & i10;
                    i9 = i9 & i10;
                    if (i11 != i9) { block = 22; continue; }
                case 14:
                    if (i8 == 0) { block = 22; continue; }
                case 15:
                    o9 = ((api.android.view.KeyCharacterMap$KeyData) o2).meta;
                    i10 = ((char[]) o9)[i5];
                    if (i8 == i10) { block = 20; continue; }
                case 16:
                    i10 = 2;
                    i9 = ((char[]) o9)[i10];
                    if (i8 == i9) { block = 20; continue; }
                case 17:
                    if (i0 == 0) { block = 22; continue; }
                case 18:
                    i9 = 8;
                    if (i8 != i9) { block = 22; continue; }
                case 19:
                    if (arg2 != i4) { block = 22; continue; }
                case 20:
                    i8 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o7).isEnabled();
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    ((api.java.util.List) arg1).add(o7);
                case 22:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 23:
                    return;
            }
        }
    }

    /** flagActionItems()V */
    public static void flagActionItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getVisibleItems();
                    i1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.ref.WeakReference.class);
                    o5 = ((api.java.lang.ref.Reference) o4).get();
                    o5 = bridge.Runtime.cast(o5, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o5).remove(o4);
                    block = 3; continue;
                case 6:
                    i4 = ((api.androidx.appcompat.view.menu.MenuPresenter) o5).flagActionItems();
                    i3 = i3 | i4;
                    block = 3; continue;
                case 7:
                    if (i3 == 0) { block = 14; continue; }
                case 8:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mActionItems;
                    ((api.java.util.ArrayList) o1).clear();
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems;
                    ((api.java.util.ArrayList) o1).clear();
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i3 = i2;
                case 9:
                    if (i3 >= i1) { block = 15; continue; }
                case 10:
                    o4 = ((api.java.util.ArrayList) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).isActionButton();
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o5 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mActionItems;
                    ((api.java.util.ArrayList) o5).add(o4);
                    block = 13; continue;
                case 12:
                    o5 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems;
                    ((api.java.util.ArrayList) o5).add(o4);
                case 13:
                    i3 = i3 + 1;
                    block = 9; continue;
                case 14:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mActionItems;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems;
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getVisibleItems();
                    ((api.java.util.ArrayList) o0).addAll(o1);
                case 15:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = i2;
                    return;
            }
        }
    }

    /** getActionItems()Ljava/util/ArrayList; */
    public static Object getActionItems(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).flagActionItems();
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mActionItems;
        return o0;
    }

    /** getActionViewStatesKey()Ljava/lang/String; */
    public static Object getActionViewStatesKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = "android:menu:actionviewstates";
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mContext;
        return o0;
    }

    /** getExpandedItem()Landroidx/appcompat/view/menu/MenuItemImpl; */
    public static Object getExpandedItem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mExpandedItem;
        return o0;
    }

    /** getHeaderIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getHeaderIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderIcon;
        return o0;
    }

    /** getHeaderTitle()Ljava/lang/CharSequence; */
    public static Object getHeaderTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderTitle;
        return o0;
    }

    /** getHeaderView()Landroid/view/View; */
    public static Object getHeaderView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mHeaderView;
        return o0;
    }

    /** getItem(I)Landroid/view/MenuItem; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.android.view.MenuItem.class);
        return oA1;
    }

    /** getNonActionItems()Ljava/util/ArrayList; */
    public static Object getNonActionItems(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).flagActionItems();
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mNonActionItems;
        return o0;
    }

    /** getOptionalIconsVisible()Z */
    public static int getOptionalIconsVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mOptionalIconsVisible;
        return i0;
    }

    /** getResources()Landroid/content/res/Resources; */
    public static Object getResources(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mResources;
        return o0;
    }

    /** getRootMenu()Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object getRootMenu(Object self) throws Throwable {
        return self;
    }

    /** getVisibleItems()Ljava/util/ArrayList; */
    public static Object getVisibleItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsVisibleItemsStale;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mVisibleItems;
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mVisibleItems;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o3).isVisible();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mVisibleItems;
                    ((api.java.util.ArrayList) o4).add(o3);
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsVisibleItemsStale = i1;
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = i0;
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mVisibleItems;
                    return o0;
            }
        }
    }

    /** hasVisibleItems()Z */
    public static int hasVisibleItems(Object self) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mOverrideVisibleItems;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 7; continue; }
                case 4:
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).isVisible();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return i2;
            }
        }
    }

    /** isDispatchingItemsChanged()Z */
    public static int isDispatchingItemsChanged(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged;
        i0 = i0 ^ 1;
        return i0;
    }

    /** isGroupDividerEnabled()Z */
    public static int isGroupDividerEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mGroupDividerEnabled;
        return i0;
    }

    /** isQwertyMode()Z */
    public static int isQwertyMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mQwertyMode;
        return i0;
    }

    /** isShortcutKey(ILandroid/view/KeyEvent;)Z */
    public static int isShortcutKey(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItemWithShortcutForKey(arg1, arg2);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isShortcutsVisible()Z */
    public static int isShortcutsVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mShortcutsVisible;
        return i0;
    }

    /** onItemActionRequestChanged(Landroidx/appcompat/view/menu/MenuItemImpl;)V */
    public static void onItemActionRequestChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = iA1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(iA1);
        return;
    }

    /** onItemVisibleChanged(Landroidx/appcompat/view/menu/MenuItemImpl;)V */
    public static void onItemVisibleChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsVisibleItemsStale = iA1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(iA1);
        return;
    }

    /** onItemsChanged(Z)V */
    public static void onItemsChanged(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged;
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsVisibleItemsStale = i1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mIsActionItemsStale = i1;
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).dispatchPresenterUpdate(arg1);
                    block = 6; continue;
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented = i1;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mStructureChangedWhileDispatchPrevented = i1;
                case 6:
                    return;
            }
        }
    }

    /** performIdentifierAction(II)Z */
    public static int performIdentifierAction(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItem(arg1);
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).performItemAction(oA1, arg2);
        return arg1;
    }

    /** performItemAction(Landroid/view/MenuItem;I)Z */
    public static int performItemAction(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).performItemAction(arg1, o0, arg2);
        return iA1;
    }

    /** performItemAction(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/MenuPresenter;I)Z */
    public static int performItemAction$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 24; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).isEnabled();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).invoke();
                    o2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getSupportActionProvider();
                    i3 = 1;
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    i4 = ((api.androidx.core.view.ActionProvider) o2).hasSubMenu();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i4 = i3;
                    block = 7; continue;
                case 6:
                    i4 = i0;
                case 7:
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasCollapsibleActionView();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).expandActionView();
                    i1 = i1 | iA1;
                    if (i1 == 0) { block = 23; continue; }
                case 9:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(i3);
                    block = 23; continue;
                case 10:
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasSubMenu();
                    if (i5 != 0) { block = 15; continue; }
                case 11:
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    iA1 = arg3 & 1;
                    if (iA1 != 0) { block = 23; continue; }
                case 14:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(i3);
                    block = 23; continue;
                case 15:
                    arg3 = arg3 & 4;
                    if (arg3 != 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(i0);
                case 17:
                    arg3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).hasSubMenu();
                    if (arg3 != 0) { block = 19; continue; }
                case 18:
                    oA3 = api.androidx.appcompat.view.menu.SubMenuBuilder.$allocate();
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getContext();
                    ((api.androidx.appcompat.view.menu.SubMenuBuilder) oA3).$init(o0, self, arg1);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).setSubMenu(oA3);
                case 19:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) arg1).getSubMenu();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.SubMenuBuilder.class);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.core.view.ActionProvider) o2).onPrepareSubMenu(arg1);
                case 21:
                    iA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).dispatchSubMenuSelected(arg1, arg2);
                    i1 = i1 | iA1;
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(i3);
                case 23:
                    return i1;
                case 24:
                    return i0;
            }
        }
    }

    /** performShortcut(ILandroid/view/KeyEvent;I)Z */
    public static int performShortcut(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItemWithShortcutForKey(arg1, arg2);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).performItemAction(oA1, arg3);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    iA2 = arg3 & 2;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    iA2 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).close(iA2);
                case 5:
                    return arg1;
            }
        }
    }

    /** removeGroup(I)V */
    public static void removeGroup(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findGroupIndex(arg1);
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 - i0;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 2:
                    i4 = i3 + 1;
                    if (i3 >= i1) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o3).getGroupId();
                    if (i3 != arg1) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).removeItemAtInt(i0, i2);
                    i3 = i4;
                    block = 2; continue;
                case 5:
                    arg1 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg1);
                case 6:
                    return;
            }
        }
    }

    /** removeItem(I)V */
    public static void removeItem(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItemIndex(arg1);
        i0 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).removeItemAtInt(arg1, i0);
        return;
    }

    /** removeItemAt(I)V */
    public static void removeItemAt(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).removeItemAtInt(arg1, i0);
        return;
    }

    /** removeMenuPresenter(Landroidx/appcompat/view/menu/MenuPresenter;)V */
    public static void removeMenuPresenter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuPresenter.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    if (o2 != arg1) { block = 1; continue; }
                case 4:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPresenters;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).remove(o1);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** restoreActionViewStates(Landroid/os/Bundle;)V */
    public static void restoreActionViewStates(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getActionViewStatesKey();
                    o0 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o0);
                    i1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 10; continue; }
                case 4:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getItem(i2);
                    o4 = ((api.android.view.MenuItem) o3).getActionView();
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.android.view.View) o4).getId();
                    i6 = -1;
                    if (i5 == i6) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o4).restoreHierarchyState(o0);
                case 7:
                    i4 = ((api.android.view.MenuItem) o3).hasSubMenu();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.android.view.MenuItem) o3).getSubMenu();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.SubMenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o3).restoreActionViewStates(arg1);
                case 9:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 10:
                    o0 = "android:menu:expandedactionview";
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    if (iA1 <= 0) { block = 13; continue; }
                case 11:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).findItem(iA1);
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    ((api.android.view.MenuItem) arg1).expandActionView();
                case 13:
                    return;
            }
        }
    }

    /** restorePresenterStates(Landroid/os/Bundle;)V */
    public static void restorePresenterStates(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).dispatchRestoreInstanceState(arg1);
        return;
    }

    /** saveActionViewStates(Landroid/os/Bundle;)V */
    public static void saveActionViewStates(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getItem(i2);
                    o4 = ((api.android.view.MenuItem) o3).getActionView();
                    if (o4 == null) { block = 8; continue; }
                case 3:
                    i5 = ((api.android.view.View) o4).getId();
                    i6 = -1;
                    if (i5 == i6) { block = 8; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init();
                case 6:
                    ((api.android.view.View) o4).saveHierarchyState(o1);
                    i4 = ((api.android.view.MenuItem) o3).isActionViewExpanded();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = "android:menu:expandedactionview";
                    i5 = ((api.android.view.MenuItem) o3).getItemId();
                    ((api.android.os.BaseBundle) arg1).putInt(o4, i5);
                case 8:
                    i4 = ((api.android.view.MenuItem) o3).hasSubMenu();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.android.view.MenuItem) o3).getSubMenu();
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.view.menu.SubMenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o3).saveActionViewStates(arg1);
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).getActionViewStatesKey();
                    ((api.android.os.Bundle) arg1).putSparseParcelableArray(o0, o1);
                case 13:
                    return;
            }
        }
    }

    /** savePresenterStates(Landroid/os/Bundle;)V */
    public static void savePresenterStates(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).dispatchSaveInstanceState(arg1);
        return;
    }

    /** setCallback(Landroidx/appcompat/view/menu/MenuBuilder$Callback;)V */
    public static void setCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mCallback = arg1;
        return;
    }

    /** setCurrentMenuInfo(Landroid/view/ContextMenu$ContextMenuInfo;)V */
    public static void setCurrentMenuInfo(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mCurrentMenuInfo = arg1;
        return;
    }

    /** setDefaultShowAsAction(I)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setDefaultShowAsAction(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mDefaultShowAsAction = arg1;
        return self;
    }

    /** setExclusiveItemChecked(Landroid/view/MenuItem;)V */
    public static void setExclusiveItemChecked(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MenuItem) arg1).getGroupId();
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).stopDispatchingItemsChanged();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 12; continue; }
                case 2:
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getGroupId();
                    if (i5 != i0) { block = 11; continue; }
                case 3:
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).isExclusiveCheckable();
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).isCheckable();
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    if (o4 != arg1) { block = 9; continue; }
                case 8:
                    i5 = 1;
                    block = 10; continue;
                case 9:
                    i5 = i2;
                case 10:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).setCheckedInt(i5);
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).startDispatchingItemsChanged();
                    return;
            }
        }
    }

    /** setGroupCheckable(IZZ)V */
    public static void setGroupCheckable(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getGroupId();
                    if (i3 != arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).setExclusiveCheckable(arg3);
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).setCheckable(arg2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setGroupDividerEnabled(Z)V */
    public static void setGroupDividerEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mGroupDividerEnabled = arg1;
        return;
    }

    /** setGroupEnabled(IZ)V */
    public static void setGroupEnabled(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i3 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getGroupId();
                    if (i3 != arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).setEnabled(arg2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setGroupVisible(IZ)V */
    public static void setGroupVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 1;
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o4 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
                    o4 = ((api.java.util.ArrayList) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    i5 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).getGroupId();
                    if (i5 != arg1) { block = 5; continue; }
                case 3:
                    i4 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o4).setVisibleInt(arg2);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(i3);
                case 8:
                    return;
            }
        }
    }

    /** setHeaderIconInt(I)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setHeaderIconInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        i3 = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setHeaderInternal(i1, o2, i3, o4, o5);
        return self;
    }

    /** setHeaderIconInt(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setHeaderIconInt$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setHeaderInternal(i1, o2, i3, o4, o5);
        return self;
    }

    /** setHeaderTitleInt(I)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setHeaderTitleInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        i1 = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setHeaderInternal(i1, o2, i3, o4, o5);
        return self;
    }

    /** setHeaderTitleInt(Ljava/lang/CharSequence;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setHeaderTitleInt$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o2 = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setHeaderInternal(i1, o2, i3, o4, o5);
        return self;
    }

    /** setHeaderViewInt(Landroid/view/View;)Landroidx/appcompat/view/menu/MenuBuilder; */
    public static Object setHeaderViewInt(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o5 = arg1;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setHeaderInternal(i1, o2, i3, o4, o5);
        return self;
    }

    /** setOptionalIconsVisible(Z)V */
    public static void setOptionalIconsVisible(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mOptionalIconsVisible = arg1;
        return;
    }

    /** setOverrideVisibleItems(Z)V */
    public static void setOverrideVisibleItems(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mOverrideVisibleItems = arg1;
        return;
    }

    /** setQwertyMode(Z)V */
    public static void setQwertyMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).mQwertyMode = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg1);
        return;
    }

    /** setShortcutsVisible(Z)V */
    public static void setShortcutsVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mShortcutsVisible;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).setShortcutsVisibleInner(arg1);
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(arg1);
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItems;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** startDispatchingItemsChanged()V */
    public static void startDispatchingItemsChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged = i0;
                    i1 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented = i0;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mStructureChangedWhileDispatchPrevented;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).onItemsChanged(i0);
                case 2:
                    return;
            }
        }
    }

    /** stopDispatchingItemsChanged()V */
    public static void stopDispatchingItemsChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mPreventDispatchingItemsChanged = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mItemsChangedWhileDispatchPrevented = i0;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) self).mStructureChangedWhileDispatchPrevented = i0;
                case 2:
                    return;
            }
        }
    }
}
