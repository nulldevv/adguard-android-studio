package lowered.androidx.customview.widget;

/** ExploreByTouchHelper.java (androidx.customview.widget.ExploreByTouchHelper) */
public abstract class ExploreByTouchHelper {
    public static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = -2147483648;
    /** Landroid/graphics/Rect; */
    public static Object INVALID_PARENT_BOUNDS;
    /** Landroidx/customview/widget/FocusStrategy$BoundsAdapter; */
    public static Object NODE_ADAPTER;
    /** Landroidx/customview/widget/FocusStrategy$CollectionAdapter; */
    public static Object SPARSE_VALUES_ADAPTER;
    public int mAccessibilityFocusedVirtualViewId;
    /** Landroid/view/View; */
    public Object mHost;
    public int mHoveredVirtualViewId;
    public int mKeyboardFocusedVirtualViewId;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object mManager;
    /** Landroidx/customview/widget/ExploreByTouchHelper$MyNodeProvider; */
    public Object mNodeProvider;
    /** [I */
    public int[] mTempGlobalRect;
    /** Landroid/graphics/Rect; */
    public Object mTempParentRect;
    /** Landroid/graphics/Rect; */
    public Object mTempScreenRect;
    /** Landroid/graphics/Rect; */
    public Object mTempVisibleRect;

    /** getVirtualViewAt(FF)I */
    public abstract int getVirtualViewAt(float arg1, float arg2);

    /** getVisibleVirtualViews(Ljava/util/List;)V */
    public abstract void getVisibleVirtualViews(Object arg1);

    /** onPerformActionForVirtualView(IILandroid/os/Bundle;)Z */
    public abstract boolean onPerformActionForVirtualView(int arg1, int arg2, Object arg3);

    /** onPopulateNodeForVirtualView(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public abstract void onPopulateNodeForVirtualView(int arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        i1 = 0x7fffffff;
        i2 = -2147483648;
        ((api.android.graphics.Rect) o0).$init(i1, i1, i2, i2);
        api.androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS = o0;
        o0 = api.androidx.customview.widget.ExploreByTouchHelper$1.$allocate();
        ((api.androidx.customview.widget.ExploreByTouchHelper$1) o0).$init();
        api.androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER = o0;
        o0 = api.androidx.customview.widget.ExploreByTouchHelper$2.$allocate();
        ((api.androidx.customview.widget.ExploreByTouchHelper$2) o0).$init();
        api.androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER = o0;
        return;
    }

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempParentRect = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempVisibleRect = o0;
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect = o0;
                    i0 = -2147483648;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId = i0;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId = i0;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHoveredVirtualViewId = i0;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost = arg1;
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "accessibility";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.accessibility.AccessibilityManager.class);
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager = o0;
                    i0 = 1;
                    ((api.android.view.View) arg1).setFocusable(i0);
                    i1 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, i0);
                case 3:
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "View may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** clearAccessibilityFocus(I)Z */
    public static int clearAccessibilityFocus(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    i0 = -2147483648;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId = i0;
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.android.view.View) o0).invalidate();
                    i0 = 0x10000;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(arg1, i0);
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** clickKeyboardFocusedVirtualView()Z */
    public static int clickKeyboardFocusedVirtualView(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i1 = 16;
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPerformActionForVirtualView(i0, i1, o2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** createEvent(II)Landroid/view/accessibility/AccessibilityEvent; */
    public static Object createEvent(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createEventForChild(arg1, arg2);
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createEventForHost(arg2);
                    return oA1;
            }
        }
    }

    /** createEventForChild(II)Landroid/view/accessibility/AccessibilityEvent; */
    public static Object createEventForChild(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.android.view.accessibility.AccessibilityEvent.obtain(arg2);
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).obtainAccessibilityNodeInfo(arg1);
                    o1 = ((api.android.view.accessibility.AccessibilityRecord) oA2).getText();
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getText();
                    ((api.java.util.List) o1).add(o2);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getContentDescription();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setContentDescription(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).isScrollable();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setScrollable(i1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).isPassword();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setPassword(i1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).isEnabled();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setEnabled(i1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).isChecked();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setChecked(i1);
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPopulateEventForVirtualView(arg1, oA2);
                    o1 = ((api.android.view.accessibility.AccessibilityRecord) oA2).getText();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.android.view.accessibility.AccessibilityRecord) oA2).getContentDescription();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    oA2 = "Callbacks must add text or a content description in populateEventForVirtualViewId()";
                    ((api.java.lang.RuntimeException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getClassName();
                    ((api.android.view.accessibility.AccessibilityRecord) oA2).setClassName(o0);
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    api.androidx.core.view.accessibility.AccessibilityRecordCompat.setSource(oA2, o0, arg1);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    oA1 = ((api.android.content.Context) oA1).getPackageName();
                    ((api.android.view.accessibility.AccessibilityEvent) oA2).setPackageName(oA1);
                    return oA2;
            }
        }
    }

    /** createEventForHost(I)Landroid/view/accessibility/AccessibilityEvent; */
    public static Object createEventForHost(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.android.view.accessibility.AccessibilityEvent.obtain(arg1);
        o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
        ((api.android.view.View) o0).onInitializeAccessibilityEvent(oA1);
        return oA1;
    }

    /** createNodeForChild(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object createNodeForChild(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain();
                    i1 = 1;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setEnabled(i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setFocusable(i1);
                    o2 = "android.view.View";
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setClassName(o2);
                    o2 = api.androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setBoundsInParent(o2);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setBoundsInScreen(o2);
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setParent(o3);
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPopulateNodeForVirtualView(arg1, o0);
                    o3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getText();
                    if (o3 != null) { block = 4; continue; }
                case 1:
                    o3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getContentDescription();
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Callbacks must add text or a content description in populateNodeForVirtualViewId()";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempParentRect;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getBoundsInParent(o3);
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempParentRect;
                    i3 = ((api.android.graphics.Rect) o3).$equals(o2);
                    if (i3 != 0) { block = 31; continue; }
                case 5:
                    i3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getActions();
                    i4 = i3 & 64;
                    if (i4 != 0) { block = 30; continue; }
                case 6:
                    i4 = 128;
                    i3 = i3 & i4;
                    if (i3 != 0) { block = 29; continue; }
                case 7:
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o3 = ((api.android.view.View) o3).getContext();
                    o3 = ((api.android.content.Context) o3).getPackageName();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setPackageName(o3);
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setSource(o3, arg1);
                    i3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId;
                    i5 = 0;
                    o5 = null;
                    if (i3 != arg1) { block = 9; continue; }
                case 8:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setAccessibilityFocused(i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addAction(i4);
                    block = 10; continue;
                case 9:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setAccessibilityFocused(i5);
                    i3 = 64;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addAction(i3);
                case 10:
                    i3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    if (i3 != arg1) { block = 12; continue; }
                case 11:
                    arg1 = i1;
                    block = 13; continue;
                case 12:
                    arg1 = i5;
                case 13:
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    i3 = 2;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addAction(i3);
                    block = 17; continue;
                case 15:
                    i3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).isFocusable();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addAction(i1);
                case 17:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setFocused(arg1);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect;
                    ((api.android.view.View) oA1).getLocationOnScreen(o3);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getBoundsInScreen(oA1);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    arg1 = ((api.android.graphics.Rect) oA1).$equals(o2);
                    if (arg1 == 0) { block = 24; continue; }
                case 18:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getBoundsInParent(oA1);
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).mParentVirtualDescendantId;
                    i2 = -1;
                    if (arg1 == i2) { block = 23; continue; }
                case 19:
                    oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain();
                    i3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).mParentVirtualDescendantId;
                case 20:
                    if (i3 == i2) { block = 22; continue; }
                case 21:
                    o4 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).setParent(o4, i2);
                    o4 = api.androidx.customview.widget.ExploreByTouchHelper.INVALID_PARENT_BOUNDS;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).setBoundsInParent(o4);
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPopulateNodeForVirtualView(i3, oA1);
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempParentRect;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).getBoundsInParent(o3);
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    o4 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempParentRect;
                    i6 = ((api.android.graphics.Rect) o4).left;
                    i4 = ((api.android.graphics.Rect) o4).top;
                    ((api.android.graphics.Rect) o3).offset(i6, i4);
                    i3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).mParentVirtualDescendantId;
                    block = 20; continue;
                case 22:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).recycle();
                case 23:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    o2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect;
                    i2 = ((int[]) o2)[i5];
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i3 = ((api.android.view.View) o3).getScrollX();
                    i2 = i2 - i3;
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect;
                    i3 = ((int[]) o3)[i1];
                    o4 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i4 = ((api.android.view.View) o4).getScrollY();
                    i3 = i3 - i4;
                    ((api.android.graphics.Rect) oA1).offset(i2, i3);
                case 24:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempVisibleRect;
                    arg1 = ((api.android.view.View) oA1).getLocalVisibleRect(o2);
                    if (arg1 == 0) { block = 28; continue; }
                case 25:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempVisibleRect;
                    o2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect;
                    i2 = ((int[]) o2)[i5];
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i3 = ((api.android.view.View) o3).getScrollX();
                    i2 = i2 - i3;
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempGlobalRect;
                    i3 = ((int[]) o3)[i1];
                    o4 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i4 = ((api.android.view.View) o4).getScrollY();
                    i3 = i3 - i4;
                    ((api.android.graphics.Rect) oA1).offset(i2, i3);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    o2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempVisibleRect;
                    arg1 = ((api.android.graphics.Rect) oA1).intersect(o2);
                    if (arg1 == 0) { block = 28; continue; }
                case 26:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setBoundsInScreen(oA1);
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mTempScreenRect;
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).isVisibleToUser(oA1);
                    if (arg1 == 0) { block = 28; continue; }
                case 27:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setVisibleToUser(i1);
                case 28:
                    return o0;
                case 29:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 30:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 31:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Callbacks must set parent bounds in populateNodeForVirtualViewId()";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** createNodeForHost()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object createNodeForHost(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain(o0);
                    o1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    api.androidx.core.view.ViewCompat.onInitializeAccessibilityNodeInfo(o1, o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).getVisibleVirtualViews(o1);
                    i2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).getChildCount();
                    if (i2 <= 0) { block = 4; continue; }
                case 1:
                    i2 = ((api.java.util.ArrayList) o1).size();
                    if (i2 > 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Views cannot have both real and virtual children";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    i2 = ((api.java.util.ArrayList) o1).size();
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o5 = ((api.java.util.ArrayList) o1).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addChild(o4, i5);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** getAllNodes()Landroidx/collection/SparseArrayCompat; */
    public static Object getAllNodes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).getVisibleVirtualViews(o0);
                    o1 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.List) o0).size();
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o3 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createNodeForChild(i3);
                    o4 = ((api.java.util.List) o0).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.androidx.collection.SparseArrayCompat) o1).put(i4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** getBoundsInParent(ILandroid/graphics/Rect;)V */
    public static void getBoundsInParent(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).obtainAccessibilityNodeInfo(arg1);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).getBoundsInParent(arg2);
        return;
    }

    /** guessPreviouslyFocusedRect(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/graphics/Rect; */
    public static Object guessPreviouslyFocusedRect(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    iA0 = ((api.android.view.View) arg1).getHeight();
                    i1 = 17;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == i1) { block = 8; continue; }
                case 1:
                    i1 = 33;
                    if (arg2 == i1) { block = 7; continue; }
                case 2:
                    i1 = 66;
                    i3 = -1;
                    if (arg2 == i1) { block = 6; continue; }
                case 3:
                    iA0 = 130;
                    if (arg2 != iA0) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.Rect) arg3).set(i2, i3, i0, i3);
                    block = 9; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 6:
                    ((api.android.graphics.Rect) arg3).set(i3, i2, i3, iA0);
                    block = 9; continue;
                case 7:
                    ((api.android.graphics.Rect) arg3).set(i2, iA0, i0, iA0);
                    block = 9; continue;
                case 8:
                    ((api.android.graphics.Rect) arg3).set(i0, i2, i0, iA0);
                case 9:
                    return arg3;
            }
        }
    }

    /** isVisibleToUser(Landroid/graphics/Rect;)Z */
    public static int isVisibleToUser(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 14; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) arg1).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    iA1 = ((api.android.view.View) arg1).getWindowVisibility();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    arg1 = ((api.android.view.View) arg1).getParent();
                case 6:
                    i1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 11; continue; }
                case 8:
                    i1 = ((api.android.view.View) arg1).getVisibility();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    block = 6; continue;
                case 11:
                    return i0;
                case 12:
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    i0 = 1;
                case 14:
                    return i0;
            }
        }
    }

    /** keyToDirection(I)I */
    public static int keyToDirection(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 19;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 21;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 22;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = 130;
                    return arg1;
                case 4:
                    arg1 = 66;
                    return arg1;
                case 5:
                    arg1 = 17;
                    return arg1;
                case 6:
                    arg1 = 33;
                    return arg1;
            }
        }
    }

    /** moveFocus(ILandroid/graphics/Rect;)Z */
    public static int moveFocus(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).getAllNodes();
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    i8 = -2147483648;
                    if (i0 != i8) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o3 = o0;
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.collection.SparseArrayCompat) o7).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.class);
                    block = 2; continue;
                case 4:
                    i0 = 1;
                    if (arg1 == i0) { block = 18; continue; }
                case 5:
                    i1 = 2;
                    if (arg1 == i1) { block = 18; continue; }
                case 6:
                    i0 = 17;
                    if (arg1 == i0) { block = 12; continue; }
                case 7:
                    i0 = 33;
                    if (arg1 == i0) { block = 12; continue; }
                case 8:
                    i0 = 66;
                    if (arg1 == i0) { block = 12; continue; }
                case 9:
                    i0 = 130;
                    if (arg1 != i0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 12:
                    o4 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o4).$init();
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    if (i0 == i8) { block = 14; continue; }
                case 13:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).getBoundsInParent(i0, o4);
                    block = 17; continue;
                case 14:
                    if (arg2 == null) { block = 16; continue; }
                case 15:
                    ((api.android.graphics.Rect) o4).set(arg2);
                    block = 17; continue;
                case 16:
                    arg2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    api.androidx.customview.widget.ExploreByTouchHelper.guessPreviouslyFocusedRect(arg2, arg1, o4);
                case 17:
                    o1 = api.androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER;
                    o2 = api.androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER;
                    o0 = o7;
                    i5 = arg1;
                    oA1 = api.androidx.customview.widget.FocusStrategy.findNextFocusInAbsoluteDirection(o0, o1, o2, o3, o4, i5);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.class);
                    block = 22; continue;
                case 18:
                    arg2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    iA2 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg2);
                    if (iA2 != i0) { block = 20; continue; }
                case 19:
                    i5 = i0;
                    block = 21; continue;
                case 20:
                    iA2 = 0;
                    arg2 = null;
                    i5 = iA2;
                case 21:
                    o1 = api.androidx.customview.widget.ExploreByTouchHelper.SPARSE_VALUES_ADAPTER;
                    o2 = api.androidx.customview.widget.ExploreByTouchHelper.NODE_ADAPTER;
                    i6 = 0;
                    o6 = null;
                    o0 = o7;
                    i4 = arg1;
                    oA1 = api.androidx.customview.widget.FocusStrategy.findNextFocusInRelativeDirection(o0, o1, o2, o3, i4, i5, i6);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.class);
                case 22:
                    if (oA1 != null) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) o7).indexOfValue(oA1);
                    i8 = ((api.androidx.collection.SparseArrayCompat) o7).keyAt(arg1);
                case 25:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).requestKeyboardFocusForVirtualView(i8);
                    return arg1;
            }
        }
    }

    /** performActionForChild(IILandroid/os/Bundle;)Z */
    public static int performActionForChild(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg2 == i0) { block = 7; continue; }
                case 2:
                    i0 = 64;
                    if (arg2 == i0) { block = 6; continue; }
                case 3:
                    i0 = 128;
                    if (arg2 == i0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPerformActionForVirtualView(arg1, arg2, arg3);
                    return arg1;
                case 5:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).clearAccessibilityFocus(arg1);
                    return arg1;
                case 6:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).requestAccessibilityFocus(arg1);
                    return arg1;
                case 7:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).clearKeyboardFocusForVirtualView(arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).requestKeyboardFocusForVirtualView(arg1);
                    return arg1;
            }
        }
    }

    /** performActionForHost(ILandroid/os/Bundle;)Z */
    public static int performActionForHost(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
        arg1 = api.androidx.core.view.ViewCompat.performAccessibilityAction(o0, arg1, arg2);
        return arg1;
    }

    /** requestAccessibilityFocus(I)Z */
    public static int requestAccessibilityFocus(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isTouchExplorationEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId;
                    if (i0 == arg1) { block = 7; continue; }
                case 4:
                    i1 = -2147483648;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).clearAccessibilityFocus(i0);
                case 6:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId = arg1;
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.android.view.View) o0).invalidate();
                    i0 = 32768;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(arg1, i0);
                    arg1 = 1;
                    return arg1;
                case 7:
                    return i1;
            }
        }
    }

    /** updateHoveredVirtualView(I)V */
    public static void updateHoveredVirtualView(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHoveredVirtualViewId;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHoveredVirtualViewId = arg1;
                    i1 = 128;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(arg1, i1);
                    arg1 = 256;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(i0, arg1);
                    return;
            }
        }
    }

    /** clearKeyboardFocusForVirtualView(I)Z */
    public static int clearKeyboardFocusForVirtualView(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    i1 = 0;
                    o1 = null;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = -2147483648;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId = i0;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).onVirtualViewKeyboardFocusChanged(arg1, i1);
                    i0 = 8;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(arg1, i0);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** dispatchHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchHoverEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isTouchExplorationEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i2 = 7;
                    i3 = 1;
                    i4 = -2147483648;
                    if (i0 == i2) { block = 10; continue; }
                case 4:
                    i2 = 9;
                    if (i0 == i2) { block = 10; continue; }
                case 5:
                    iA1 = 10;
                    if (i0 == iA1) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    iA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHoveredVirtualViewId;
                    if (iA1 == i4) { block = 9; continue; }
                case 8:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).updateHoveredVirtualView(i4);
                    return i3;
                case 9:
                    return i1;
                case 10:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).getVirtualViewAt(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).updateHoveredVirtualView(iA1);
                    if (iA1 == i4) { block = 12; continue; }
                case 11:
                    i1 = i3;
                case 12:
                    return i1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg1).getAction();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 18; continue; }
                case 1:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i3 = 61;
                    i4 = 0;
                    o4 = null;
                    if (i0 == i3) { block = 14; continue; }
                case 2:
                    i3 = 66;
                    if (i0 == i3) { block = 11; continue; }
                case 3:
                    switch (i0) {
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                        case 21: block = 5; continue;
                        case 22: block = 5; continue;
                        case 23: block = 11; continue;
                    }
                case 4:
                    block = 18; continue;
                case 5:
                    i3 = ((api.android.view.KeyEvent) arg1).hasNoModifiers();
                    if (i3 == 0) { block = 18; continue; }
                case 6:
                    i0 = api.androidx.customview.widget.ExploreByTouchHelper.keyToDirection(i0);
                    iA1 = ((api.android.view.KeyEvent) arg1).getRepeatCount();
                    iA1 = iA1 + i2;
                    i3 = i1;
                case 7:
                    if (i1 >= iA1) { block = 10; continue; }
                case 8:
                    i5 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).moveFocus(i0, o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    i1 = i1 + 1;
                    i3 = i2;
                    block = 7; continue;
                case 10:
                    i1 = i3;
                    block = 18; continue;
                case 11:
                    i0 = ((api.android.view.KeyEvent) arg1).hasNoModifiers();
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    iA1 = ((api.android.view.KeyEvent) arg1).getRepeatCount();
                    if (iA1 != 0) { block = 18; continue; }
                case 13:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).clickKeyboardFocusedVirtualView();
                    i1 = i2;
                    block = 18; continue;
                case 14:
                    i0 = ((api.android.view.KeyEvent) arg1).hasNoModifiers();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = 2;
                    i1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).moveFocus(iA1, o4);
                    block = 18; continue;
                case 16:
                    iA1 = ((api.android.view.KeyEvent) arg1).hasModifiers(i2);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    i1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).moveFocus(i2, o4);
                case 18:
                    return i1;
            }
        }
    }

    /** getAccessibilityFocusedVirtualViewId()I */
    public static int getAccessibilityFocusedVirtualViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mAccessibilityFocusedVirtualViewId;
        return i0;
    }

    /** getAccessibilityNodeProvider(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat; */
    public static Object getAccessibilityNodeProvider(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mNodeProvider;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider.$allocate();
                    ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) arg1).$init(self);
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mNodeProvider = arg1;
                case 2:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mNodeProvider;
                    return arg1;
            }
        }
    }

    /** getFocusedVirtualView()I */
    public static int getFocusedVirtualView(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).getAccessibilityFocusedVirtualViewId();
        return i0;
    }

    /** getKeyboardFocusedVirtualViewId()I */
    public static int getKeyboardFocusedVirtualViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
        return i0;
    }

    /** invalidateRoot()V */
    public static void invalidateRoot(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = -1;
        i1 = 1;
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).invalidateVirtualView(i0, i1);
        return;
    }

    /** invalidateVirtualView(I)V */
    public static void invalidateVirtualView(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).invalidateVirtualView(arg1, i0);
        return;
    }

    /** invalidateVirtualView(II)V */
    public static void invalidateVirtualView$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 2048;
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createEvent(arg1, i1);
                    api.androidx.core.view.accessibility.AccessibilityEventCompat.setContentChangeTypes(oA1, arg2);
                    oA2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    ((api.android.view.ViewParent) o0).requestSendAccessibilityEvent(oA2, oA1);
                case 4:
                    return;
            }
        }
    }

    /** obtainAccessibilityNodeInfo(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object obtainAccessibilityNodeInfo(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createNodeForHost();
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createNodeForChild(arg1);
                    return oA1;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).clearKeyboardFocusForVirtualView(i0);
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).moveFocus(arg2, arg3);
                case 4:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityEvent(arg1, arg2);
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPopulateEventForHost(arg2);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).onPopulateNodeForHost(arg2);
        return;
    }

    /** onPopulateEventForHost(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateEventForHost(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPopulateEventForVirtualView(ILandroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateEventForVirtualView(Object self, int arg1, Object arg2) throws Throwable {
        return;
    }

    /** onPopulateNodeForHost(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onPopulateNodeForHost(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onVirtualViewKeyboardFocusChanged(IZ)V */
    public static void onVirtualViewKeyboardFocusChanged(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** performAction(IILandroid/os/Bundle;)Z */
    public static int performAction(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).performActionForChild(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).performActionForHost(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** requestKeyboardFocusForVirtualView(I)Z */
    public static int requestKeyboardFocusForVirtualView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i0 = ((api.android.view.View) o0).isFocused();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    i0 = ((api.android.view.View) o0).requestFocus();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId;
                    if (i0 != arg1) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i2 = -2147483648;
                    if (i0 == i2) { block = 7; continue; }
                case 6:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).clearKeyboardFocusForVirtualView(i0);
                case 7:
                    if (arg1 != i2) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).mKeyboardFocusedVirtualViewId = arg1;
                    i0 = 1;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).onVirtualViewKeyboardFocusChanged(arg1, i0);
                    i1 = 8;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).sendEventForVirtualView(arg1, i1);
                    return i0;
            }
        }
    }

    /** sendEventForVirtualView(II)Z */
    public static int sendEventForVirtualView(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).createEvent(arg1, arg2);
                    oA2 = ((api.androidx.customview.widget.ExploreByTouchHelper) self).mHost;
                    arg1 = ((api.android.view.ViewParent) o0).requestSendAccessibilityEvent(oA2, oA1);
                    return arg1;
                case 6:
                    return i1;
            }
        }
    }
}
