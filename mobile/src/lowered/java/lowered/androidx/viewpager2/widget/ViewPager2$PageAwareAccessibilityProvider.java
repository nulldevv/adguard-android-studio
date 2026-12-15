package lowered.androidx.viewpager2.widget;

/** ViewPager2.java (androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) */
public final class ViewPager2$PageAwareAccessibilityProvider {
    /** Landroidx/core/view/accessibility/AccessibilityViewCommand; */
    public Object mActionPageBackward;
    /** Landroidx/core/view/accessibility/AccessibilityViewCommand; */
    public Object mActionPageForward;
    /** Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver; */
    public Object mAdapterDataObserver;
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0 = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) self).$init(arg1, o0);
        arg1 = api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$1.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$1) arg1).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageForward = arg1;
        arg1 = api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$2.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$2) arg1).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageBackward = arg1;
        return;
    }

    /** addCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void addCollectionInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getAdapter();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getOrientation();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getAdapter();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    i2 = i1;
                    block = 5; continue;
                case 3:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getAdapter();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    i2 = i0;
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                    i2 = i0;
                case 5:
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i0, i2, i1, i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
                    return;
            }
        }
    }

    /** addScrollActions(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void addScrollActions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getAdapter();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).isUserInputEnabled();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).mCurrentItem;
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    i1 = 8192;
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).addAction(i1);
                case 7:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).mCurrentItem;
                    i2 = 1;
                    i0 = i0 - i2;
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    i0 = 4096;
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).addAction(i0);
                case 9:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setScrollable(i2);
                case 10:
                    return;
            }
        }
    }

    /** handlesGetAccessibilityClassName()Z */
    public static int handlesGetAccessibilityClassName(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** handlesPerformAccessibilityAction(ILandroid/os/Bundle;)Z */
    public static int handlesPerformAccessibilityAction(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 8192;
                    if (arg1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 4096;
                    if (arg1 != iA2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** onAttachAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void onAttachAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mAdapterDataObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).registerAdapterDataObserver(o0);
                case 2:
                    return;
            }
        }
    }

    /** onDetachAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void onDetachAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mAdapterDataObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).unregisterAdapterDataObserver(o0);
                case 2:
                    return;
            }
        }
    }

    /** onGetAccessibilityClassName()Ljava/lang/String; */
    public static Object onGetAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).handlesGetAccessibilityClassName();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "androidx.viewpager.widget.ViewPager";
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** onInitialize(Landroidx/viewpager2/widget/CompositeOnPageChangeCallback;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onInitialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 2;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg2, iA1);
                    arg1 = api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3) arg1).$init(self);
                    ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mAdapterDataObserver = arg1;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    iA1 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    iA2 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, iA2);
                case 2:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).addCollectionInfo(arg1);
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).addScrollActions(arg1);
        return;
    }

    /** onPerformAccessibilityAction(ILandroid/os/Bundle;)Z */
    public static int onPerformAccessibilityAction(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).handlesPerformAccessibilityAction(arg1, arg2);
                    if (iA2 == 0) { block = 5; continue; }
                case 1:
                    iA2 = 8192;
                    i0 = 1;
                    if (arg1 != iA2) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) oA1).getCurrentItem();
                    arg1 = arg1 - i0;
                    block = 4; continue;
                case 3:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) oA1).getCurrentItem();
                    arg1 = arg1 + i0;
                case 4:
                    ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).setCurrentItemFromAccessibilityCommand(arg1);
                    return i0;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** onRestorePendingState()V */
    public static void onRestorePendingState(Object self) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
        return;
    }

    /** onRvInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onRvInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setSource(o0);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).onGetAccessibilityClassName();
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        return;
    }

    /** onSetLayoutDirection()V */
    public static void onSetLayoutDirection(Object self) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
        return;
    }

    /** onSetNewCurrentItem()V */
    public static void onSetNewCurrentItem(Object self) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
        return;
    }

    /** onSetOrientation()V */
    public static void onSetOrientation(Object self) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
        return;
    }

    /** onSetUserInputEnabled()V */
    public static void onSetUserInputEnabled(Object self) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).updatePageAccessibilityActions();
        return;
    }

    /** setCurrentItemFromAccessibilityCommand(I)V */
    public static void setCurrentItemFromAccessibilityCommand(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).isUserInputEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = 1;
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).setCurrentItemInternal(arg1, i1);
                case 2:
                    return;
            }
        }
    }

    /** updatePageAccessibilityActions()V */
    public static void updatePageAccessibilityActions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = 0x1020048;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i1);
                    i2 = 0x1020049;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i2);
                    i3 = 0x1020046;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i3);
                    i4 = 0x1020047;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i4);
                    o5 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o5 = ((api.androidx.viewpager2.widget.ViewPager2) o5).getAdapter();
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    o5 = ((api.androidx.viewpager2.widget.ViewPager2) o5).getAdapter();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o5).getItemCount();
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o6 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i6 = ((api.androidx.viewpager2.widget.ViewPager2) o6).isUserInputEnabled();
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o6 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i6 = ((api.androidx.viewpager2.widget.ViewPager2) o6).getOrientation();
                    i7 = 0;
                    o7 = null;
                    if (i6 != 0) { block = 16; continue; }
                case 7:
                    o3 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i3 = ((api.androidx.viewpager2.widget.ViewPager2) o3).isRtl();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i4 = i1;
                    block = 10; continue;
                case 9:
                    i4 = i2;
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    i1 = i2;
                case 12:
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i2 = ((api.androidx.viewpager2.widget.ViewPager2) o2).mCurrentItem;
                    i5 = i5 + -1;
                    if (i2 >= i5) { block = 14; continue; }
                case 13:
                    o2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o2).$init(i4, o7);
                    o3 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageForward;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(o0, o2, o7, o3);
                case 14:
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i2 = ((api.androidx.viewpager2.widget.ViewPager2) o2).mCurrentItem;
                    if (i2 <= 0) { block = 20; continue; }
                case 15:
                    o2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o2).$init(i1, o7);
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageBackward;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(o0, o2, o7, o1);
                    block = 20; continue;
                case 16:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).mCurrentItem;
                    i5 = i5 + -1;
                    if (i1 >= i5) { block = 18; continue; }
                case 17:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o1).$init(i4, o7);
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageForward;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(o0, o1, o7, o2);
                case 18:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).mCurrentItem;
                    if (i1 <= 0) { block = 20; continue; }
                case 19:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o1).$init(i3, o7);
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) self).mActionPageBackward;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(o0, o1, o7, o2);
                case 20:
                    return;
            }
        }
    }
}
