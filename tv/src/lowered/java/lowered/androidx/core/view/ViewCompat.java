package lowered.androidx.core.view;

/** ViewCompat.java (androidx.core.view.ViewCompat) */
public final class ViewCompat {
    /** [I */
    public static int[] ACCESSIBILITY_ACTIONS_RESOURCE_IDS;
    public static final int ACCESSIBILITY_LIVE_REGION_ASSERTIVE = 2;
    public static final int ACCESSIBILITY_LIVE_REGION_NONE = 0;
    public static final int ACCESSIBILITY_LIVE_REGION_POLITE = 1;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_AUTO = 0;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO = 2;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS = 4;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_AUTO = 0;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO = 2;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS = 8;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES_EXCLUDE_DESCENDANTS = 4;
    public static final int LAYER_TYPE_HARDWARE = 2;
    public static final int LAYER_TYPE_NONE = 0;
    public static final int LAYER_TYPE_SOFTWARE = 1;
    public static final int LAYOUT_DIRECTION_INHERIT = 2;
    public static final int LAYOUT_DIRECTION_LOCALE = 3;
    public static final int LAYOUT_DIRECTION_LTR = 0;
    public static final int LAYOUT_DIRECTION_RTL = 1;
    public static final int MEASURED_HEIGHT_STATE_SHIFT = 16;
    public static final int MEASURED_SIZE_MASK = 16777215;
    public static final int MEASURED_STATE_MASK = -16777216;
    public static final int MEASURED_STATE_TOO_SMALL = 16777216;
    /** Landroidx/core/view/OnReceiveContentViewBehavior; */
    public static Object NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR;
    public static final int OVER_SCROLL_ALWAYS = 0;
    public static final int OVER_SCROLL_IF_CONTENT_SCROLLS = 1;
    public static final int OVER_SCROLL_NEVER = 2;
    public static final int SCROLL_AXIS_HORIZONTAL = 1;
    public static final int SCROLL_AXIS_NONE = 0;
    public static final int SCROLL_AXIS_VERTICAL = 2;
    public static final int SCROLL_INDICATOR_BOTTOM = 2;
    public static final int SCROLL_INDICATOR_END = 32;
    public static final int SCROLL_INDICATOR_LEFT = 4;
    public static final int SCROLL_INDICATOR_RIGHT = 8;
    public static final int SCROLL_INDICATOR_START = 16;
    public static final int SCROLL_INDICATOR_TOP = 1;
    public static final String TAG = "ViewCompat";
    public static final int TYPE_NON_TOUCH = 1;
    public static int TYPE_TOUCH;
    public static boolean sAccessibilityDelegateCheckFailed;
    /** Ljava/lang/reflect/Field; */
    public static Object sAccessibilityDelegateField;
    /** Landroidx/core/view/ViewCompat$AccessibilityPaneVisibilityManager; */
    public static Object sAccessibilityPaneVisibilityManager;
    /** Ljava/lang/reflect/Method; */
    public static Object sChildrenDrawingOrderMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sDispatchFinishTemporaryDetach;
    /** Ljava/lang/reflect/Method; */
    public static Object sDispatchStartTemporaryDetach;
    public static boolean sTempDetachBound;
    /** Ljava/lang/ThreadLocal; */
    public static Object sThreadLocalRect;
    /** Ljava/util/WeakHashMap; */
    public static Object sTransitionNameMap;
    /** Ljava/util/WeakHashMap; */
    public static Object sViewPropertyAnimatorMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0;
        i0 = api.androidx.core.R$id.accessibility_custom_action_0;
        i1 = api.androidx.core.R$id.accessibility_custom_action_1;
        i2 = api.androidx.core.R$id.accessibility_custom_action_2;
        i3 = api.androidx.core.R$id.accessibility_custom_action_3;
        i4 = api.androidx.core.R$id.accessibility_custom_action_4;
        i5 = api.androidx.core.R$id.accessibility_custom_action_5;
        i6 = api.androidx.core.R$id.accessibility_custom_action_6;
        i7 = api.androidx.core.R$id.accessibility_custom_action_7;
        i8 = api.androidx.core.R$id.accessibility_custom_action_8;
        i9 = api.androidx.core.R$id.accessibility_custom_action_9;
        i10 = api.androidx.core.R$id.accessibility_custom_action_10;
        i11 = api.androidx.core.R$id.accessibility_custom_action_11;
        i12 = api.androidx.core.R$id.accessibility_custom_action_12;
        i13 = api.androidx.core.R$id.accessibility_custom_action_13;
        i14 = api.androidx.core.R$id.accessibility_custom_action_14;
        i15 = api.androidx.core.R$id.accessibility_custom_action_15;
        i16 = api.androidx.core.R$id.accessibility_custom_action_16;
        i17 = api.androidx.core.R$id.accessibility_custom_action_17;
        i18 = api.androidx.core.R$id.accessibility_custom_action_18;
        i19 = api.androidx.core.R$id.accessibility_custom_action_19;
        i20 = api.androidx.core.R$id.accessibility_custom_action_20;
        i21 = api.androidx.core.R$id.accessibility_custom_action_21;
        i22 = api.androidx.core.R$id.accessibility_custom_action_22;
        i23 = api.androidx.core.R$id.accessibility_custom_action_23;
        i24 = api.androidx.core.R$id.accessibility_custom_action_24;
        i25 = api.androidx.core.R$id.accessibility_custom_action_25;
        i26 = api.androidx.core.R$id.accessibility_custom_action_26;
        i27 = api.androidx.core.R$id.accessibility_custom_action_27;
        i28 = api.androidx.core.R$id.accessibility_custom_action_28;
        i29 = api.androidx.core.R$id.accessibility_custom_action_29;
        i30 = api.androidx.core.R$id.accessibility_custom_action_30;
        i31 = api.androidx.core.R$id.accessibility_custom_action_31;
        o0 = new int[] {i0, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31};
        api.androidx.core.view.ViewCompat.ACCESSIBILITY_ACTIONS_RESOURCE_IDS = o0;
        o0 = api.androidx.core.view.D.$allocate();
        ((api.androidx.core.view.D) o0).$init();
        api.androidx.core.view.ViewCompat.NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR = o0;
        o0 = api.androidx.core.view.ViewCompat$AccessibilityPaneVisibilityManager.$allocate();
        ((api.androidx.core.view.ViewCompat$AccessibilityPaneVisibilityManager) o0).$init();
        api.androidx.core.view.ViewCompat.sAccessibilityPaneVisibilityManager = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat.lambda$static$0(arg1);
        return arg1;
    }

    /** accessibilityHeadingProperty()Landroidx/core/view/ViewCompat$AccessibilityViewProperty; */
    public static Object accessibilityHeadingProperty() throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i3 = 0;
        o0 = api.androidx.core.view.ViewCompat$4.$allocate();
        i1 = api.androidx.core.R$id.tag_accessibility_heading;
        o2 = api.java.lang.Boolean.class;
        i3 = 28;
        ((api.androidx.core.view.ViewCompat$4) o0).$init(i1, o2, i3);
        return o0;
    }

    /** addAccessibilityAction(Landroid/view/View;Ljava/lang/CharSequence;Landroidx/core/view/accessibility/AccessibilityViewCommand;)I */
    public static int addAccessibilityAction(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getAvailableActionIdFromResources(arg1, arg2);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o1).$init(i0, arg2, arg3);
                    api.androidx.core.view.ViewCompat.addAccessibilityAction(arg1, o1);
                case 2:
                    return i0;
            }
        }
    }

    /** addAccessibilityAction(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;)V */
    public static void addAccessibilityAction$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        api.androidx.core.view.ViewCompat.ensureAccessibilityDelegateCompat(arg1);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg2).getId();
        api.androidx.core.view.ViewCompat.removeActionWithId(i0, arg1);
        o0 = api.androidx.core.view.ViewCompat.getActionList(arg1);
        ((api.java.util.List) o0).add(arg2);
        iA1 = 0;
        arg2 = null;
        api.androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(arg1, iA1);
        return;
    }

    /** addKeyboardNavigationClusters(Landroid/view/View;Ljava/util/Collection;I)V */
    public static void addKeyboardNavigationClusters(Object arg1, Object arg2, int arg3) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.addKeyboardNavigationClusters(arg1, arg2, arg3);
        return;
    }

    /** addOnUnhandledKeyEventListener(Landroid/view/View;Landroidx/core/view/ViewCompat$OnUnhandledKeyEventListenerCompat;)V */
    public static void addOnUnhandledKeyEventListener(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api28Impl.addOnUnhandledKeyEventListener(arg1, arg2);
        return;
    }

    /** animate(Landroid/view/View;)Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public static Object animate(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.sViewPropertyAnimatorMap;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o0).$init();
                    api.androidx.core.view.ViewCompat.sViewPropertyAnimatorMap = o0;
                case 2:
                    o0 = api.androidx.core.view.ViewCompat.sViewPropertyAnimatorMap;
                    o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.ViewPropertyAnimatorCompat.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.core.view.ViewPropertyAnimatorCompat.$allocate();
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).$init(arg1);
                    o1 = api.androidx.core.view.ViewCompat.sViewPropertyAnimatorMap;
                    ((api.java.util.WeakHashMap) o1).put(arg1, o0);
                case 4:
                    return o0;
            }
        }
    }

    /** bindTempDetach()V */
    public static void bindTempDetach() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.View.class;
                case 1:
                    try {
                        o1 = "dispatchStartTemporaryDetach";
                        i2 = 0;
                        o2 = null;
                        o1 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        api.androidx.core.view.ViewCompat.sDispatchStartTemporaryDetach = o1;
                        o1 = "dispatchFinishTemporaryDetach";
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        api.androidx.core.view.ViewCompat.sDispatchFinishTemporaryDetach = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "ViewCompat";
                    o2 = "Couldn\'t find method";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                case 4:
                    i0 = 1;
                    api.androidx.core.view.ViewCompat.sTempDetachBound = i0;
                    return;
            }
        }
    }

    /** canScrollHorizontally(Landroid/view/View;I)Z */
    public static int canScrollHorizontally(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).canScrollHorizontally(arg2);
        return iA0;
    }

    /** canScrollVertically(Landroid/view/View;I)Z */
    public static int canScrollVertically(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).canScrollVertically(arg2);
        return iA0;
    }

    /** cancelDragAndDrop(Landroid/view/View;)V */
    public static void cancelDragAndDrop(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat$Api24Impl.cancelDragAndDrop(arg1);
        return;
    }

    /** combineMeasuredStates(II)I */
    public static int combineMeasuredStates(int arg1, int arg2) throws Throwable {
        arg1 = api.android.view.View.combineMeasuredStates(arg1, arg2);
        return arg1;
    }

    /** compatOffsetLeftAndRight(Landroid/view/View;I)V */
    public static void compatOffsetLeftAndRight(Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) arg1).offsetLeftAndRight(arg2);
                    arg2 = ((api.android.view.View) arg1).getVisibility();
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.tickleInvalidationFlag(arg1);
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    api.androidx.core.view.ViewCompat.tickleInvalidationFlag(arg1);
                case 3:
                    return;
            }
        }
    }

    /** compatOffsetTopAndBottom(Landroid/view/View;I)V */
    public static void compatOffsetTopAndBottom(Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) arg1).offsetTopAndBottom(arg2);
                    arg2 = ((api.android.view.View) arg1).getVisibility();
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.tickleInvalidationFlag(arg1);
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    api.androidx.core.view.ViewCompat.tickleInvalidationFlag(arg1);
                case 3:
                    return;
            }
        }
    }

    /** computeSystemWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Landroid/graphics/Rect;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object computeSystemWindowInsets(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api21Impl.computeSystemWindowInsets(arg1, arg2, arg3);
        return arg1;
    }

    /** dispatchApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object dispatchApplyWindowInsets(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).toWindowInsets();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.androidx.core.view.ViewCompat$Api20Impl.dispatchApplyWindowInsets(arg1, o0);
                    i0 = ((api.android.view.WindowInsets) o1).$equals(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o1, arg1);
                    return arg1;
                case 3:
                    return arg2;
            }
        }
    }

    /** dispatchFinishTemporaryDetach(Landroid/view/View;)V */
    public static void dispatchFinishTemporaryDetach(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat$Api24Impl.dispatchFinishTemporaryDetach(arg1);
        return;
    }

    /** dispatchNestedFling(Landroid/view/View;FFZ)Z */
    public static int dispatchNestedFling(Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.dispatchNestedFling(arg1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg4);
        return iA0;
    }

    /** dispatchNestedPreFling(Landroid/view/View;FF)Z */
    public static int dispatchNestedPreFling(Object arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.dispatchNestedPreFling(arg1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return iA0;
    }

    /** dispatchNestedPreScroll(Landroid/view/View;II[I[I)Z */
    public static int dispatchNestedPreScroll(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.dispatchNestedPreScroll(arg1, arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** dispatchNestedPreScroll(Landroid/view/View;II[I[II)Z */
    public static int dispatchNestedPreScroll$2(Object arg1, int arg2, int arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingChild2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.NestedScrollingChild2.class);
                    i2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    iA0 = ((api.androidx.core.view.NestedScrollingChild2) o1).dispatchNestedPreScroll(i2, i3, o4, o5, i6);
                    return iA0;
                case 2:
                    if (arg6 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.androidx.core.view.ViewCompat.dispatchNestedPreScroll(arg1, arg2, arg3, arg4, arg5);
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** dispatchNestedScroll(Landroid/view/View;IIII[II[I)V */
    public static void dispatchNestedScroll(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null, o7 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = (o0 instanceof api.androidx.core.view.NestedScrollingChild3 ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.view.NestedScrollingChild3.class);
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    o7 = arg6;
                    i8 = arg7;
                    o9 = arg8;
                    ((api.androidx.core.view.NestedScrollingChild3) o2).dispatchNestedScroll(i3, i4, i5, i6, o7, i8, o9);
                    block = 3; continue;
                case 2:
                    api.androidx.core.view.ViewCompat.dispatchNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
                case 3:
                    return;
            }
        }
    }

    /** dispatchNestedScroll(Landroid/view/View;IIII[I)Z */
    public static int dispatchNestedScroll$2(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.dispatchNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA0;
    }

    /** dispatchNestedScroll(Landroid/view/View;IIII[II)Z */
    public static int dispatchNestedScroll$3(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object o1 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingChild2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.NestedScrollingChild2.class);
                    i2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    o6 = arg6;
                    i7 = arg7;
                    iA0 = ((api.androidx.core.view.NestedScrollingChild2) o1).dispatchNestedScroll(i2, i3, i4, i5, o6, i7);
                    return iA0;
                case 2:
                    if (arg7 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.androidx.core.view.ViewCompat.dispatchNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6);
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** dispatchStartTemporaryDetach(Landroid/view/View;)V */
    public static void dispatchStartTemporaryDetach(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat$Api24Impl.dispatchStartTemporaryDetach(arg1);
        return;
    }

    /** dispatchUnhandledKeyEventBeforeCallback(Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int dispatchUnhandledKeyEventBeforeCallback(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = 0;
        arg1 = null;
        return iA0;
    }

    /** dispatchUnhandledKeyEventBeforeHierarchy(Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int dispatchUnhandledKeyEventBeforeHierarchy(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = 0;
        arg1 = null;
        return iA0;
    }

    /** enableAccessibleClickableSpanSupport(Landroid/view/View;)V */
    public static void enableAccessibleClickableSpanSupport(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat.ensureAccessibilityDelegateCompat(arg1);
        return;
    }

    /** ensureAccessibilityDelegateCompat(Landroid/view/View;)V */
    public static void ensureAccessibilityDelegateCompat(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.getAccessibilityDelegate(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.AccessibilityDelegateCompat.$allocate();
                    ((api.androidx.core.view.AccessibilityDelegateCompat) o0).$init();
                case 2:
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
                    return;
            }
        }
    }

    /** generateViewId()I */
    public static int generateViewId() throws Throwable {
        int i0 = 0;
        i0 = api.android.view.View.generateViewId();
        return i0;
    }

    /** getAccessibilityDelegate(Landroid/view/View;)Landroidx/core/view/AccessibilityDelegateCompat; */
    public static Object getAccessibilityDelegate(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.ViewCompat.getAccessibilityDelegateInternal(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter.class);
                    arg1 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) arg1).mCompat;
                    return arg1;
                case 4:
                    o0 = api.androidx.core.view.AccessibilityDelegateCompat.$allocate();
                    ((api.androidx.core.view.AccessibilityDelegateCompat) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getAccessibilityDelegateInternal(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate; */
    public static Object getAccessibilityDelegateInternal(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat$Api29Impl.getAccessibilityDelegate(arg1);
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.ViewCompat.getAccessibilityDelegateThroughReflection(arg1);
                    return arg1;
            }
        }
    }

    /** getAccessibilityDelegateThroughReflection(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate; */
    public static Object getAccessibilityDelegateThroughReflection(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.androidx.core.view.ViewCompat.sAccessibilityDelegateField;
                    i2 = 1;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    try {
                        o0 = api.android.view.View.class;
                        o3 = "mAccessibilityDelegate";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o3);
                        api.androidx.core.view.ViewCompat.sAccessibilityDelegateField = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    api.androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed = i2;
                    return o1;
                case 6:
                    try {
                        o0 = api.androidx.core.view.ViewCompat.sAccessibilityDelegateField;
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        i0 = (arg1 instanceof api.android.view.View$AccessibilityDelegate ? 1 : 0);
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.android.view.View$AccessibilityDelegate.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    return o1;
                case 10:
                    api.androidx.core.view.ViewCompat.sAccessibilityDelegateCheckFailed = i2;
                    return o1;
            }
        }
    }

    /** getAccessibilityLiveRegion(Landroid/view/View;)I */
    public static int getAccessibilityLiveRegion(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getAccessibilityLiveRegion();
        return iA0;
    }

    /** getAccessibilityNodeProvider(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat; */
    public static Object getAccessibilityNodeProvider(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getAccessibilityNodeProvider();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).$init(arg1);
                    return o0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getAccessibilityPaneTitle(Landroid/view/View;)Ljava/lang/CharSequence; */
    public static Object getAccessibilityPaneTitle(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewCompat.paneTitleProperty();
        arg1 = ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
        return arg1;
    }

    /** getActionList(Landroid/view/View;)Ljava/util/List; */
    public static Object getActionList(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_accessibility_actions;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = api.androidx.core.R$id.tag_accessibility_actions;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getAlpha(Landroid/view/View;)F */
    public static float getAlpha(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
        return Float.intBitsToFloat(iA0);
    }

    /** getAutofillId(Landroid/view/View;)Landroidx/core/view/autofill/AutofillIdCompat; */
    public static Object getAutofillId(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api26Impl.getAutofillId(arg1);
        arg1 = api.androidx.core.view.autofill.AutofillIdCompat.toAutofillIdCompat(arg1);
        return arg1;
    }

    /** getAvailableActionIdFromResources(Landroid/view/View;Ljava/lang/CharSequence;)I */
    public static int getAvailableActionIdFromResources(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.ViewCompat.getActionList(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.List) arg1).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o2).getLabel();
                    i2 = api.android.text.TextUtils.$equals(arg2, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    iA0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg1).getId();
                    return iA0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    i2 = iA1;
                    i1 = i0;
                case 6:
                    o3 = api.androidx.core.view.ViewCompat.ACCESSIBILITY_ACTIONS_RESOURCE_IDS;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i1 >= i4) { block = 17; continue; }
                case 7:
                    if (i2 != iA1) { block = 17; continue; }
                case 8:
                    i3 = ((int[]) o3)[i1];
                    i4 = 1;
                    i5 = i0;
                    i6 = i4;
                case 9:
                    i7 = ((api.java.util.List) arg1).size();
                    if (i5 >= i7) { block = 14; continue; }
                case 10:
                    o7 = ((api.java.util.List) arg1).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    i7 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o7).getId();
                    if (i7 == i3) { block = 12; continue; }
                case 11:
                    i7 = i4;
                    block = 13; continue;
                case 12:
                    i7 = i0;
                case 13:
                    i6 = i6 & i7;
                    i5 = i5 + 1;
                    block = 9; continue;
                case 14:
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    i2 = i3;
                case 16:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 17:
                    return i2;
            }
        }
    }

    /** getBackgroundTintList(Landroid/view/View;)Landroid/content/res/ColorStateList; */
    public static Object getBackgroundTintList(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api21Impl.getBackgroundTintList(arg1);
        return arg1;
    }

    /** getBackgroundTintMode(Landroid/view/View;)Landroid/graphics/PorterDuff$Mode; */
    public static Object getBackgroundTintMode(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api21Impl.getBackgroundTintMode(arg1);
        return arg1;
    }

    /** getClipBounds(Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object getClipBounds(Object arg1) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getClipBounds();
        return arg1;
    }

    /** getContentCaptureSession(Landroid/view/View;)Landroidx/core/view/contentcapture/ContentCaptureSessionCompat; */
    public static Object getContentCaptureSession(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat$Api29Impl.getContentCaptureSession(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    arg1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat.toContentCaptureSessionCompat(o0, arg1);
                    return arg1;
                case 4:
                    return o2;
            }
        }
    }

    /** getDisplay(Landroid/view/View;)Landroid/view/Display; */
    public static Object getDisplay(Object arg1) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getDisplay();
        return arg1;
    }

    /** getElevation(Landroid/view/View;)F */
    public static float getElevation(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat$Api21Impl.getElevation(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getEmptyTempRect()Landroid/graphics/Rect; */
    public static Object getEmptyTempRect() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.sThreadLocalRect;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o0).$init();
                    api.androidx.core.view.ViewCompat.sThreadLocalRect = o0;
                case 2:
                    o0 = api.androidx.core.view.ViewCompat.sThreadLocalRect;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = api.androidx.core.view.ViewCompat.sThreadLocalRect;
                    ((api.java.lang.ThreadLocal) o1).set(o0);
                case 4:
                    ((api.android.graphics.Rect) o0).setEmpty();
                    return o0;
            }
        }
    }

    /** getFallback(Landroid/view/View;)Landroidx/core/view/OnReceiveContentViewBehavior; */
    public static Object getFallback(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.OnReceiveContentViewBehavior ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.OnReceiveContentViewBehavior.class);
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.view.ViewCompat.NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR;
                    return arg1;
            }
        }
    }

    /** getFitsSystemWindows(Landroid/view/View;)Z */
    public static int getFitsSystemWindows(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getFitsSystemWindows();
        return iA0;
    }

    /** getImportantForAccessibility(Landroid/view/View;)I */
    public static int getImportantForAccessibility(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getImportantForAccessibility();
        return iA0;
    }

    /** getImportantForAutofill(Landroid/view/View;)I */
    public static int getImportantForAutofill(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.getImportantForAutofill(arg1);
        return iA0;
    }

    /** getImportantForContentCapture(Landroid/view/View;)I */
    public static int getImportantForContentCapture(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.view.ViewCompat$Api30Impl.getImportantForContentCapture(arg1);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** getLabelFor(Landroid/view/View;)I */
    public static int getLabelFor(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getLabelFor();
        return iA0;
    }

    /** getLayerType(Landroid/view/View;)I */
    public static int getLayerType(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getLayerType();
        return iA0;
    }

    /** getLayoutDirection(Landroid/view/View;)I */
    public static int getLayoutDirection(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getLayoutDirection();
        return iA0;
    }

    /** getMatrix(Landroid/view/View;)Landroid/graphics/Matrix; */
    public static Object getMatrix(Object arg1) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getMatrix();
        return arg1;
    }

    /** getMeasuredHeightAndState(Landroid/view/View;)I */
    public static int getMeasuredHeightAndState(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getMeasuredHeightAndState();
        return iA0;
    }

    /** getMeasuredState(Landroid/view/View;)I */
    public static int getMeasuredState(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getMeasuredState();
        return iA0;
    }

    /** getMeasuredWidthAndState(Landroid/view/View;)I */
    public static int getMeasuredWidthAndState(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getMeasuredWidthAndState();
        return iA0;
    }

    /** getMinimumHeight(Landroid/view/View;)I */
    public static int getMinimumHeight(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getMinimumHeight();
        return iA0;
    }

    /** getMinimumWidth(Landroid/view/View;)I */
    public static int getMinimumWidth(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getMinimumWidth();
        return iA0;
    }

    /** getNextClusterForwardId(Landroid/view/View;)I */
    public static int getNextClusterForwardId(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.getNextClusterForwardId(arg1);
        return iA0;
    }

    /** getOnReceiveContentMimeTypes(Landroid/view/View;)[Ljava/lang/String; */
    public static Object getOnReceiveContentMimeTypes(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat$Api31Impl.getReceiveContentMimeTypes(arg1);
                    return arg1;
                case 2:
                    i0 = api.androidx.core.R$id.tag_on_receive_content_mime_types;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
            }
        }
    }

    /** getOverScrollMode(Landroid/view/View;)I */
    public static int getOverScrollMode(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getOverScrollMode();
        return iA0;
    }

    /** getPaddingEnd(Landroid/view/View;)I */
    public static int getPaddingEnd(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getPaddingEnd();
        return iA0;
    }

    /** getPaddingStart(Landroid/view/View;)I */
    public static int getPaddingStart(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getPaddingStart();
        return iA0;
    }

    /** getParentForAccessibility(Landroid/view/View;)Landroid/view/ViewParent; */
    public static Object getParentForAccessibility(Object arg1) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getParentForAccessibility();
        return arg1;
    }

    /** getPivotX(Landroid/view/View;)F */
    public static float getPivotX(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getPivotX());
        return Float.intBitsToFloat(iA0);
    }

    /** getPivotY(Landroid/view/View;)F */
    public static float getPivotY(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getPivotY());
        return Float.intBitsToFloat(iA0);
    }

    /** getRootWindowInsets(Landroid/view/View;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object getRootWindowInsets(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api23Impl.getRootWindowInsets(arg1);
        return arg1;
    }

    /** getRotation(Landroid/view/View;)F */
    public static float getRotation(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotation());
        return Float.intBitsToFloat(iA0);
    }

    /** getRotationX(Landroid/view/View;)F */
    public static float getRotationX(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationX());
        return Float.intBitsToFloat(iA0);
    }

    /** getRotationY(Landroid/view/View;)F */
    public static float getRotationY(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationY());
        return Float.intBitsToFloat(iA0);
    }

    /** getScaleX(Landroid/view/View;)F */
    public static float getScaleX(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleX());
        return Float.intBitsToFloat(iA0);
    }

    /** getScaleY(Landroid/view/View;)F */
    public static float getScaleY(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleY());
        return Float.intBitsToFloat(iA0);
    }

    /** getScrollIndicators(Landroid/view/View;)I */
    public static int getScrollIndicators(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api23Impl.getScrollIndicators(arg1);
        return iA0;
    }

    /** getStateDescription(Landroid/view/View;)Ljava/lang/CharSequence; */
    public static Object getStateDescription(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewCompat.stateDescriptionProperty();
        arg1 = ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
        return arg1;
    }

    /** getSystemGestureExclusionRects(Landroid/view/View;)Ljava/util/List; */
    public static Object getSystemGestureExclusionRects(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat$Api29Impl.getSystemGestureExclusionRects(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }

    /** getTransitionName(Landroid/view/View;)Ljava/lang/String; */
    public static Object getTransitionName(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api21Impl.getTransitionName(arg1);
        return arg1;
    }

    /** getTranslationX(Landroid/view/View;)F */
    public static float getTranslationX(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
        return Float.intBitsToFloat(iA0);
    }

    /** getTranslationY(Landroid/view/View;)F */
    public static float getTranslationY(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
        return Float.intBitsToFloat(iA0);
    }

    /** getTranslationZ(Landroid/view/View;)F */
    public static float getTranslationZ(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat$Api21Impl.getTranslationZ(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getWindowInsetsController(Landroid/view/View;)Landroidx/core/view/WindowInsetsControllerCompat; */
    public static Object getWindowInsetsController(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat$Api30Impl.getWindowInsetsController(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.android.view.View) arg1).getContext();
                case 3:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = api.androidx.core.view.WindowCompat.getInsetsController(o0, arg1);
                case 7:
                    return o2;
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 3; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** getWindowSystemUiVisibility(Landroid/view/View;)I */
    public static int getWindowSystemUiVisibility(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).getWindowSystemUiVisibility();
        return iA0;
    }

    /** getX(Landroid/view/View;)F */
    public static float getX(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
        return Float.intBitsToFloat(iA0);
    }

    /** getY(Landroid/view/View;)F */
    public static float getY(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
        return Float.intBitsToFloat(iA0);
    }

    /** getZ(Landroid/view/View;)F */
    public static float getZ(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat$Api21Impl.getZ(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** hasAccessibilityDelegate(Landroid/view/View;)Z */
    public static int hasAccessibilityDelegate(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.ViewCompat.getAccessibilityDelegateInternal(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** hasExplicitFocusable(Landroid/view/View;)Z */
    public static int hasExplicitFocusable(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.hasExplicitFocusable(arg1);
        return iA0;
    }

    /** hasNestedScrollingParent(Landroid/view/View;)Z */
    public static int hasNestedScrollingParent(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.hasNestedScrollingParent(arg1);
        return iA0;
    }

    /** hasNestedScrollingParent(Landroid/view/View;I)Z */
    public static int hasNestedScrollingParent$2(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingChild2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingChild2.class);
                    ((api.androidx.core.view.NestedScrollingChild2) arg1).hasNestedScrollingParent(arg2);
                    block = 4; continue;
                case 2:
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.androidx.core.view.ViewCompat.hasNestedScrollingParent(arg1);
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** hasOnClickListeners(Landroid/view/View;)Z */
    public static int hasOnClickListeners(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).hasOnClickListeners();
        return iA0;
    }

    /** hasOverlappingRendering(Landroid/view/View;)Z */
    public static int hasOverlappingRendering(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).hasOverlappingRendering();
        return iA0;
    }

    /** hasTransientState(Landroid/view/View;)Z */
    public static int hasTransientState(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).hasTransientState();
        return iA0;
    }

    /** isAccessibilityHeading(Landroid/view/View;)Z */
    public static int isAccessibilityHeading(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.accessibilityHeadingProperty();
                    arg1 = ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isAttachedToWindow(Landroid/view/View;)Z */
    public static int isAttachedToWindow(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isAttachedToWindow();
        return iA0;
    }

    /** isFocusedByDefault(Landroid/view/View;)Z */
    public static int isFocusedByDefault(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.isFocusedByDefault(arg1);
        return iA0;
    }

    /** isImportantForAccessibility(Landroid/view/View;)Z */
    public static int isImportantForAccessibility(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.isImportantForAccessibility(arg1);
        return iA0;
    }

    /** isImportantForAutofill(Landroid/view/View;)Z */
    public static int isImportantForAutofill(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.isImportantForAutofill(arg1);
        return iA0;
    }

    /** isImportantForContentCapture(Landroid/view/View;)Z */
    public static int isImportantForContentCapture(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.view.ViewCompat$Api30Impl.isImportantForContentCapture(arg1);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** isInLayout(Landroid/view/View;)Z */
    public static int isInLayout(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isInLayout();
        return iA0;
    }

    /** isKeyboardNavigationCluster(Landroid/view/View;)Z */
    public static int isKeyboardNavigationCluster(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.isKeyboardNavigationCluster(arg1);
        return iA0;
    }

    /** isLaidOut(Landroid/view/View;)Z */
    public static int isLaidOut(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isLaidOut();
        return iA0;
    }

    /** isLayoutDirectionResolved(Landroid/view/View;)Z */
    public static int isLayoutDirectionResolved(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isLayoutDirectionResolved();
        return iA0;
    }

    /** isNestedScrollingEnabled(Landroid/view/View;)Z */
    public static int isNestedScrollingEnabled(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.isNestedScrollingEnabled(arg1);
        return iA0;
    }

    /** isOpaque(Landroid/view/View;)Z */
    public static int isOpaque(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isOpaque();
        return iA0;
    }

    /** isPaddingRelative(Landroid/view/View;)Z */
    public static int isPaddingRelative(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).isPaddingRelative();
        return iA0;
    }

    /** isScreenReaderFocusable(Landroid/view/View;)Z */
    public static int isScreenReaderFocusable(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.screenReaderFocusableProperty();
                    arg1 = ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** jumpDrawablesToCurrentState(Landroid/view/View;)V */
    public static void jumpDrawablesToCurrentState(Object arg1) throws Throwable {
        ((api.android.view.View) arg1).jumpDrawablesToCurrentState();
        return;
    }

    /** keyboardNavigationClusterSearch(Landroid/view/View;Landroid/view/View;I)Landroid/view/View; */
    public static Object keyboardNavigationClusterSearch(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api26Impl.keyboardNavigationClusterSearch(arg1, arg2, arg3);
        return arg1;
    }

    /** lambda$static$0(Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object lambda$static$0(Object arg1) throws Throwable {
        return arg1;
    }

    /** notifyViewAccessibilityStateChangedIfNeeded(Landroid/view/View;I)V */
    public static void notifyViewAccessibilityStateChangedIfNeeded(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "accessibility";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.accessibility.AccessibilityManager.class);
                    i1 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.view.View) arg1).isShown();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.android.view.View) arg1).getWindowVisibility();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    i2 = ((api.android.view.View) arg1).getAccessibilityLiveRegion();
                    i3 = 32;
                    if (i2 != 0) { block = 17; continue; }
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    if (arg2 != i3) { block = 12; continue; }
                case 11:
                    o1 = api.android.view.accessibility.AccessibilityEvent.obtain();
                    ((api.android.view.View) arg1).onInitializeAccessibilityEvent(o1);
                    ((api.android.view.accessibility.AccessibilityEvent) o1).setEventType(i3);
                    ((api.android.view.accessibility.AccessibilityEvent) o1).setContentChangeTypes(arg2);
                    ((api.android.view.accessibility.AccessibilityRecord) o1).setSource(arg1);
                    ((api.android.view.View) arg1).onPopulateAccessibilityEvent(o1);
                    oA1 = ((api.android.view.accessibility.AccessibilityRecord) o1).getText();
                    arg1 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    ((api.java.util.List) oA1).add(arg1);
                    ((api.android.view.accessibility.AccessibilityManager) o0).sendAccessibilityEvent(o1);
                    block = 23; continue;
                case 12:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == null) { block = 23; continue; }
                case 13:
                    o0 = ((api.android.view.View) arg1).getParent();
                case 14:
                    try {
                        ((api.android.view.ViewParent) o0).notifySubtreeAccessibilityStateChanged(arg1, arg1, arg2);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 23; continue;
                case 16:
                    oA1 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " does not fully implement ViewParent";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "ViewCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, arg1, oA1);
                    block = 23; continue;
                case 17:
                    o0 = api.android.view.accessibility.AccessibilityEvent.obtain();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i3 = 2048;
                case 20:
                    ((api.android.view.accessibility.AccessibilityEvent) o0).setEventType(i3);
                    ((api.android.view.accessibility.AccessibilityEvent) o0).setContentChangeTypes(arg2);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    oA1 = ((api.android.view.accessibility.AccessibilityRecord) o0).getText();
                    o1 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    ((api.java.util.List) oA1).add(o1);
                    api.androidx.core.view.ViewCompat.setImportantForAccessibilityIfNeeded(arg1);
                case 22:
                    ((api.android.view.View) arg1).sendAccessibilityEventUnchecked(o0);
                case 23:
                    return;
            }
        }
    }

    /** offsetLeftAndRight(Landroid/view/View;I)V */
    public static void offsetLeftAndRight(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).offsetLeftAndRight(arg2);
        return;
    }

    /** offsetTopAndBottom(Landroid/view/View;I)V */
    public static void offsetTopAndBottom(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).offsetTopAndBottom(arg2);
        return;
    }

    /** onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onApplyWindowInsets(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).toWindowInsets();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.androidx.core.view.ViewCompat$Api20Impl.onApplyWindowInsets(arg1, o0);
                    i0 = ((api.android.view.WindowInsets) o1).$equals(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o1, arg1);
                    return arg1;
                case 3:
                    return arg2;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).onInitializeAccessibilityEvent(arg2);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).unwrap();
        ((api.android.view.View) arg1).onInitializeAccessibilityNodeInfo(arg2);
        return;
    }

    /** onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).onPopulateAccessibilityEvent(arg2);
        return;
    }

    /** paneTitleProperty()Landroidx/core/view/ViewCompat$AccessibilityViewProperty; */
    public static Object paneTitleProperty() throws Throwable {
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.androidx.core.view.ViewCompat$2.$allocate();
        i1 = api.androidx.core.R$id.tag_accessibility_pane_title;
        i2 = 8;
        i3 = 28;
        o4 = api.java.lang.CharSequence.class;
        ((api.androidx.core.view.ViewCompat$2) o0).$init(i1, o4, i2, i3);
        return o0;
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).performAccessibilityAction(arg2, arg3);
        return iA0;
    }

    /** performHapticFeedback(Landroid/view/View;I)Z */
    public static int performHapticFeedback(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.core.view.HapticFeedbackConstantsCompat.getFeedbackConstantOrFallback(arg2);
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    iA0 = ((api.android.view.View) arg1).performHapticFeedback(arg2);
                    return iA0;
            }
        }
    }

    /** performHapticFeedback(Landroid/view/View;II)Z */
    public static int performHapticFeedback$2(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.core.view.HapticFeedbackConstantsCompat.getFeedbackConstantOrFallback(arg2);
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    iA0 = ((api.android.view.View) arg1).performHapticFeedback(arg2, arg3);
                    return iA0;
            }
        }
    }

    /** performReceiveContent(Landroid/view/View;Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object performReceiveContent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = "ViewCompat";
                    i0 = api.android.util.Log.isLoggable(o1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "performReceiveContent: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o2 = ", view=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.android.view.View) arg1).getId();
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o1, o0);
                case 2:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.view.ViewCompat$Api31Impl.performReceiveContent(arg1, arg2);
                    return arg1;
                case 4:
                    i0 = api.androidx.core.R$id.tag_on_receive_content_listener;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.OnReceiveContentListener.class);
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    arg2 = ((api.androidx.core.view.OnReceiveContentListener) o0).onReceiveContent(arg1, arg2);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    arg1 = api.androidx.core.view.ViewCompat.getFallback(arg1);
                    arg1 = ((api.androidx.core.view.OnReceiveContentViewBehavior) arg1).onReceiveContent(arg2);
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.androidx.core.view.ViewCompat.getFallback(arg1);
                    arg1 = ((api.androidx.core.view.OnReceiveContentViewBehavior) arg1).onReceiveContent(arg2);
                    return arg1;
            }
        }
    }

    /** postInvalidateOnAnimation(Landroid/view/View;)V */
    public static void postInvalidateOnAnimation(Object arg1) throws Throwable {
        ((api.android.view.View) arg1).postInvalidateOnAnimation();
        return;
    }

    /** postInvalidateOnAnimation(Landroid/view/View;IIII)V */
    public static void postInvalidateOnAnimation$2(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) arg1).postInvalidateOnAnimation(arg2, arg3, arg4, arg5);
        return;
    }

    /** postOnAnimation(Landroid/view/View;Ljava/lang/Runnable;)V */
    public static void postOnAnimation(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).postOnAnimation(arg2);
        return;
    }

    /** postOnAnimationDelayed(Landroid/view/View;Ljava/lang/Runnable;J)V */
    public static void postOnAnimationDelayed(Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.android.view.View) arg1).postOnAnimationDelayed(arg2, arg3);
        return;
    }

    /** removeAccessibilityAction(Landroid/view/View;I)V */
    public static void removeAccessibilityAction(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        api.androidx.core.view.ViewCompat.removeActionWithId(arg2, arg1);
        arg2 = 0;
        oA1 = null;
        api.androidx.core.view.ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(arg1, arg2);
        return;
    }

    /** removeActionWithId(ILandroid/view/View;)V */
    public static void removeActionWithId(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.core.view.ViewCompat.getActionList(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o1).getId();
                    if (i1 != arg1) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) arg2).remove(i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** removeOnUnhandledKeyEventListener(Landroid/view/View;Landroidx/core/view/ViewCompat$OnUnhandledKeyEventListenerCompat;)V */
    public static void removeOnUnhandledKeyEventListener(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api28Impl.removeOnUnhandledKeyEventListener(arg1, arg2);
        return;
    }

    /** replaceAccessibilityAction(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;Ljava/lang/CharSequence;Landroidx/core/view/accessibility/AccessibilityViewCommand;)V */
    public static void replaceAccessibilityAction(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 3; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg2).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, iA1);
                    block = 4; continue;
                case 3:
                    arg2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg2).createReplacementAction(arg3, arg4);
                    api.androidx.core.view.ViewCompat.addAccessibilityAction(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** requestApplyInsets(Landroid/view/View;)V */
    public static void requestApplyInsets(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat$Api20Impl.requestApplyInsets(arg1);
        return;
    }

    /** requireViewById(Landroid/view/View;I)Landroid/view/View; */
    public static Object requireViewById(Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.core.view.ViewCompat$Api28Impl.requireViewById(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        return arg1;
    }

    /** resolveSizeAndState(III)I */
    public static int resolveSizeAndState(int arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.android.view.View.resolveSizeAndState(arg1, arg2, arg3);
        return arg1;
    }

    /** restoreDefaultFocus(Landroid/view/View;)Z */
    public static int restoreDefaultFocus(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api26Impl.restoreDefaultFocus(arg1);
        return iA0;
    }

    /** saveAttributeDataForStyleable(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V */
    public static void saveAttributeDataForStyleable(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat$Api29Impl.saveAttributeDataForStyleable(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
                case 2:
                    return;
            }
        }
    }

    /** screenReaderFocusableProperty()Landroidx/core/view/ViewCompat$AccessibilityViewProperty; */
    public static Object screenReaderFocusableProperty() throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i3 = 0;
        o0 = api.androidx.core.view.ViewCompat$1.$allocate();
        i1 = api.androidx.core.R$id.tag_screen_reader_focusable;
        o2 = api.java.lang.Boolean.class;
        i3 = 28;
        ((api.androidx.core.view.ViewCompat$1) o0).$init(i1, o2, i3);
        return o0;
    }

    /** setAccessibilityDelegate(Landroid/view/View;Landroidx/core/view/AccessibilityDelegateCompat;)V */
    public static void setAccessibilityDelegate(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat.getAccessibilityDelegateInternal(arg1);
                    i0 = (o0 instanceof api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = api.androidx.core.view.AccessibilityDelegateCompat.$allocate();
                    ((api.androidx.core.view.AccessibilityDelegateCompat) arg2).$init();
                case 3:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibilityIfNeeded(arg1);
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.core.view.AccessibilityDelegateCompat) arg2).getBridge();
                case 6:
                    ((api.android.view.View) arg1).setAccessibilityDelegate(arg2);
                    return;
            }
        }
    }

    /** setAccessibilityHeading(Landroid/view/View;Z)V */
    public static void setAccessibilityHeading(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.androidx.core.view.ViewCompat.accessibilityHeadingProperty();
        oA1 = api.java.lang.Boolean.valueOf(arg2);
        ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).set(arg1, oA1);
        return;
    }

    /** setAccessibilityLiveRegion(Landroid/view/View;I)V */
    public static void setAccessibilityLiveRegion(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setAccessibilityLiveRegion(arg2);
        return;
    }

    /** setAccessibilityPaneTitle(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void setAccessibilityPaneTitle(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.paneTitleProperty();
                    ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).set(arg1, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.view.ViewCompat.sAccessibilityPaneVisibilityManager;
                    ((api.androidx.core.view.ViewCompat$AccessibilityPaneVisibilityManager) arg2).addAccessibilityPane(arg1);
                    block = 3; continue;
                case 2:
                    arg2 = api.androidx.core.view.ViewCompat.sAccessibilityPaneVisibilityManager;
                    ((api.androidx.core.view.ViewCompat$AccessibilityPaneVisibilityManager) arg2).removeAccessibilityPane(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setActivated(Landroid/view/View;Z)V */
    public static void setActivated(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setActivated(arg2);
        return;
    }

    /** setAlpha(Landroid/view/View;F)V */
    public static void setAlpha(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits1));
        return;
    }

    /** setAutofillHints(Landroid/view/View;[Ljava/lang/String;)V */
    public static void setAutofillHints(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setAutofillHints(arg1, arg2);
        return;
    }

    /** setAutofillId(Landroid/view/View;Landroidx/core/view/autofill/AutofillIdCompat;)V */
    public static void setAutofillId(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api28Impl.setAutofillId(arg1, arg2);
        return;
    }

    /** setBackground(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).setBackground(arg2);
        return;
    }

    /** setBackgroundTintList(Landroid/view/View;Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.setBackgroundTintList(arg1, arg2);
        return;
    }

    /** setBackgroundTintMode(Landroid/view/View;Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.setBackgroundTintMode(arg1, arg2);
        return;
    }

    /** setChildrenDrawingOrderEnabled(Landroid/view/ViewGroup;Z)V */
    public static void setChildrenDrawingOrderEnabled(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Unable to invoke childrenDrawingOrderEnabled";
                    o1 = api.androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod;
                    o2 = "ViewCompat";
                    if (o1 != null) { block = 5; continue; }
                case 1:
                    try {
                        o1 = api.android.view.ViewGroup.class;
                        o3 = "setChildrenDrawingOrderEnabled";
                        o4 = api.java.lang.Boolean.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod = o1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o3 = "Unable to find childrenDrawingOrderEnabled";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o1);
                case 4:
                    o1 = api.androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod;
                    i3 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i3);
                case 5:
                    try {
                        o1 = api.androidx.core.view.ViewCompat.sChildrenDrawingOrderMethod;
                        oA1 = api.java.lang.Boolean.valueOf(arg2);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) o1).invoke(arg1, oA1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 13; continue;
                case 7:
                    arg1 = caughtError;
                    block = 10; continue;
                case 8:
                    arg1 = caughtError;
                    block = 11; continue;
                case 9:
                    arg1 = caughtError;
                    block = 12; continue;
                case 10:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                    block = 13; continue;
                case 11:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                    block = 13; continue;
                case 12:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                case 13:
                    return;
            }
        }
    }

    /** setClipBounds(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void setClipBounds(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).setClipBounds(arg2);
        return;
    }

    /** setContentCaptureSession(Landroid/view/View;Landroidx/core/view/contentcapture/ContentCaptureSessionCompat;)V */
    public static void setContentCaptureSession(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat$Api29Impl.setContentCaptureSession(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setElevation(Landroid/view/View;F)V */
    public static void setElevation(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.view.ViewCompat$Api21Impl.setElevation(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setFitsSystemWindows(Landroid/view/View;Z)V */
    public static void setFitsSystemWindows(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setFitsSystemWindows(arg2);
        return;
    }

    /** setFocusedByDefault(Landroid/view/View;Z)V */
    public static void setFocusedByDefault(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setFocusedByDefault(arg1, arg2);
        return;
    }

    /** setHasTransientState(Landroid/view/View;Z)V */
    public static void setHasTransientState(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setHasTransientState(arg2);
        return;
    }

    /** setImportantForAccessibility(Landroid/view/View;I)V */
    public static void setImportantForAccessibility(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setImportantForAccessibility(arg2);
        return;
    }

    /** setImportantForAccessibilityIfNeeded(Landroid/view/View;)V */
    public static void setImportantForAccessibilityIfNeeded(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getImportantForAccessibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.android.view.View) arg1).setImportantForAccessibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** setImportantForAutofill(Landroid/view/View;I)V */
    public static void setImportantForAutofill(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setImportantForAutofill(arg1, arg2);
        return;
    }

    /** setImportantForContentCapture(Landroid/view/View;I)V */
    public static void setImportantForContentCapture(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat$Api30Impl.setImportantForContentCapture(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setKeyboardNavigationCluster(Landroid/view/View;Z)V */
    public static void setKeyboardNavigationCluster(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setKeyboardNavigationCluster(arg1, arg2);
        return;
    }

    /** setLabelFor(Landroid/view/View;I)V */
    public static void setLabelFor(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setLabelFor(arg2);
        return;
    }

    /** setLayerPaint(Landroid/view/View;Landroid/graphics/Paint;)V */
    public static void setLayerPaint(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).setLayerPaint(arg2);
        return;
    }

    /** setLayerType(Landroid/view/View;ILandroid/graphics/Paint;)V */
    public static void setLayerType(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.android.view.View) arg1).setLayerType(arg2, arg3);
        return;
    }

    /** setLayoutDirection(Landroid/view/View;I)V */
    public static void setLayoutDirection(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setLayoutDirection(arg2);
        return;
    }

    /** setNestedScrollingEnabled(Landroid/view/View;Z)V */
    public static void setNestedScrollingEnabled(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.setNestedScrollingEnabled(arg1, arg2);
        return;
    }

    /** setNextClusterForwardId(Landroid/view/View;I)V */
    public static void setNextClusterForwardId(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setNextClusterForwardId(arg1, arg2);
        return;
    }

    /** setOnApplyWindowInsetsListener(Landroid/view/View;Landroidx/core/view/OnApplyWindowInsetsListener;)V */
    public static void setOnApplyWindowInsetsListener(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.setOnApplyWindowInsetsListener(arg1, arg2);
        return;
    }

    /** setOnReceiveContentListener(Landroid/view/View;[Ljava/lang/String;Landroidx/core/view/OnReceiveContentListener;)V */
    public static void setOnReceiveContentListener(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat$Api31Impl.setOnReceiveContentListener(arg1, arg2, arg3);
                    return;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg2 = null;
                case 5:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg3 == null) { block = 10; continue; }
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = i0;
                case 9:
                    o3 = "When the listener is set, MIME types must also be set";
                    api.androidx.core.util.Preconditions.checkArgument(i2, o3);
                case 10:
                    if (arg2 == null) { block = 17; continue; }
                case 11:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i3 = i0;
                case 12:
                    if (i3 >= i2) { block = 16; continue; }
                case 13:
                    o4 = ((Object[]) arg2)[i3];
                    o5 = "*";
                    i4 = ((api.java.lang.String) o4).startsWith(o5);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    i0 = i1;
                    block = 16; continue;
                case 15:
                    i3 = i3 + 1;
                    block = 12; continue;
                case 16:
                    i0 = i0 ^ i1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "A MIME type set here must not start with *: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.java.util.Arrays.$toString$2(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.androidx.core.util.Preconditions.checkArgument(i0, o1);
                case 17:
                    i0 = api.androidx.core.R$id.tag_on_receive_content_mime_types;
                    ((api.android.view.View) arg1).setTag(i0, arg2);
                    iA1 = api.androidx.core.R$id.tag_on_receive_content_listener;
                    ((api.android.view.View) arg1).setTag(iA1, arg3);
                    return;
            }
        }
    }

    /** setOverScrollMode(Landroid/view/View;I)V */
    public static void setOverScrollMode(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setOverScrollMode(arg2);
        return;
    }

    /** setPaddingRelative(Landroid/view/View;IIII)V */
    public static void setPaddingRelative(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) arg1).setPaddingRelative(arg2, arg3, arg4, arg5);
        return;
    }

    /** setPivotX(Landroid/view/View;F)V */
    public static void setPivotX(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setPivotX(Float.intBitsToFloat(bits1));
        return;
    }

    /** setPivotY(Landroid/view/View;F)V */
    public static void setPivotY(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setPivotY(Float.intBitsToFloat(bits1));
        return;
    }

    /** setPointerIcon(Landroid/view/View;Landroidx/core/view/PointerIconCompat;)V */
    public static void setPointerIcon(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.core.view.PointerIconCompat) arg2).getPointerIcon();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.PointerIcon.class);
                    api.androidx.core.view.ViewCompat$Api24Impl.setPointerIcon(arg1, arg2);
                    return;
            }
        }
    }

    /** setRotation(Landroid/view/View;F)V */
    public static void setRotation(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setRotation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setRotationX(Landroid/view/View;F)V */
    public static void setRotationX(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setRotationX(Float.intBitsToFloat(bits1));
        return;
    }

    /** setRotationY(Landroid/view/View;F)V */
    public static void setRotationY(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setRotationY(Float.intBitsToFloat(bits1));
        return;
    }

    /** setSaveFromParentEnabled(Landroid/view/View;Z)V */
    public static void setSaveFromParentEnabled(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setSaveFromParentEnabled(arg2);
        return;
    }

    /** setScaleX(Landroid/view/View;F)V */
    public static void setScaleX(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(bits1));
        return;
    }

    /** setScaleY(Landroid/view/View;F)V */
    public static void setScaleY(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(bits1));
        return;
    }

    /** setScreenReaderFocusable(Landroid/view/View;Z)V */
    public static void setScreenReaderFocusable(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.androidx.core.view.ViewCompat.screenReaderFocusableProperty();
        oA1 = api.java.lang.Boolean.valueOf(arg2);
        ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).set(arg1, oA1);
        return;
    }

    /** setScrollIndicators(Landroid/view/View;I)V */
    public static void setScrollIndicators(Object arg1, int arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api23Impl.setScrollIndicators(arg1, arg2);
        return;
    }

    /** setScrollIndicators(Landroid/view/View;II)V */
    public static void setScrollIndicators$2(Object arg1, int arg2, int arg3) throws Throwable {
        api.androidx.core.view.ViewCompat$Api23Impl.setScrollIndicators(arg1, arg2, arg3);
        return;
    }

    /** setStateDescription(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void setStateDescription(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.ViewCompat.stateDescriptionProperty();
        ((api.androidx.core.view.ViewCompat$AccessibilityViewProperty) o0).set(arg1, arg2);
        return;
    }

    /** setSystemGestureExclusionRects(Landroid/view/View;Ljava/util/List;)V */
    public static void setSystemGestureExclusionRects(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat$Api29Impl.setSystemGestureExclusionRects(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setTooltipText(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void setTooltipText(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api26Impl.setTooltipText(arg1, arg2);
        return;
    }

    /** setTransitionName(Landroid/view/View;Ljava/lang/String;)V */
    public static void setTransitionName(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.setTransitionName(arg1, arg2);
        return;
    }

    /** setTranslationX(Landroid/view/View;F)V */
    public static void setTranslationX(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(bits1));
        return;
    }

    /** setTranslationY(Landroid/view/View;F)V */
    public static void setTranslationY(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(bits1));
        return;
    }

    /** setTranslationZ(Landroid/view/View;F)V */
    public static void setTranslationZ(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.view.ViewCompat$Api21Impl.setTranslationZ(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setWindowInsetsAnimationCallback(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat$Callback;)V */
    public static void setWindowInsetsAnimationCallback(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.WindowInsetsAnimationCompat.setCallback(arg1, arg2);
        return;
    }

    /** setX(Landroid/view/View;F)V */
    public static void setX(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setX(Float.intBitsToFloat(bits1));
        return;
    }

    /** setY(Landroid/view/View;F)V */
    public static void setY(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.view.View) arg1).setY(Float.intBitsToFloat(bits1));
        return;
    }

    /** setZ(Landroid/view/View;F)V */
    public static void setZ(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.view.ViewCompat$Api21Impl.setZ(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** startDragAndDrop(Landroid/view/View;Landroid/content/ClipData;Landroid/view/View$DragShadowBuilder;Ljava/lang/Object;I)Z */
    public static int startDragAndDrop(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api24Impl.startDragAndDrop(arg1, arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** startNestedScroll(Landroid/view/View;I)Z */
    public static int startNestedScroll(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.ViewCompat$Api21Impl.startNestedScroll(arg1, arg2);
        return iA0;
    }

    /** startNestedScroll(Landroid/view/View;II)Z */
    public static int startNestedScroll$2(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingChild2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingChild2.class);
                    iA0 = ((api.androidx.core.view.NestedScrollingChild2) arg1).startNestedScroll(arg2, arg3);
                    return iA0;
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.androidx.core.view.ViewCompat.startNestedScroll(arg1, arg2);
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** stateDescriptionProperty()Landroidx/core/view/ViewCompat$AccessibilityViewProperty; */
    public static Object stateDescriptionProperty() throws Throwable {
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.androidx.core.view.ViewCompat$3.$allocate();
        i1 = api.androidx.core.R$id.tag_state_description;
        i2 = 64;
        i3 = 30;
        o4 = api.java.lang.CharSequence.class;
        ((api.androidx.core.view.ViewCompat$3) o0).$init(i1, o4, i2, i3);
        return o0;
    }

    /** stopNestedScroll(Landroid/view/View;)V */
    public static void stopNestedScroll(Object arg1) throws Throwable {
        api.androidx.core.view.ViewCompat$Api21Impl.stopNestedScroll(arg1);
        return;
    }

    /** stopNestedScroll(Landroid/view/View;I)V */
    public static void stopNestedScroll$2(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingChild2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingChild2.class);
                    ((api.androidx.core.view.NestedScrollingChild2) arg1).stopNestedScroll(arg2);
                    block = 4; continue;
                case 2:
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    api.androidx.core.view.ViewCompat.stopNestedScroll(arg1);
                case 4:
                    return;
            }
        }
    }

    /** tickleInvalidationFlag(Landroid/view/View;)V */
    public static void tickleInvalidationFlag(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
        i1 = 0x3f800000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i1));
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
        return;
    }

    /** updateDragShadow(Landroid/view/View;Landroid/view/View$DragShadowBuilder;)V */
    public static void updateDragShadow(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.view.ViewCompat$Api24Impl.updateDragShadow(arg1, arg2);
        return;
    }
}
