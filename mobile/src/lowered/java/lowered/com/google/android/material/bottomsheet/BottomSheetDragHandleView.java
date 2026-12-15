package lowered.com.google.android.material.bottomsheet;

/** BottomSheetDragHandleView.java (com.google.android.material.bottomsheet.BottomSheetDragHandleView) */
public final class BottomSheetDragHandleView {
    public static int DEF_STYLE_RES;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    public boolean accessibilityServiceEnabled;
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public Object bottomSheetBehavior;
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback; */
    public Object bottomSheetCallback;
    public String clickFeedback;
    public String clickToCollapseActionLabel;
    public boolean clickToExpand;
    public String clickToExpandActionLabel;
    public boolean interactable;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Material3_BottomSheet_DragHandle;
        api.com.google.android.material.bottomsheet.BottomSheetDragHandleView.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.bottomSheetDragHandleStyle;
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        i0 = api.com.google.android.material.bottomsheet.BottomSheetDragHandleView.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getResources();
        iA2 = api.com.google.android.material.R$string.bottomsheet_action_expand;
        arg1 = ((api.android.content.res.Resources) arg1).getString(iA2);
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpandActionLabel = arg1;
        arg1 = ((api.android.view.View) self).getResources();
        iA2 = api.com.google.android.material.R$string.bottomsheet_action_collapse;
        arg1 = ((api.android.content.res.Resources) arg1).getString(iA2);
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToCollapseActionLabel = arg1;
        arg1 = ((api.android.view.View) self).getResources();
        iA2 = api.com.google.android.material.R$string.bottomsheet_drag_handle_clicked;
        arg1 = ((api.android.content.res.Resources) arg1).getString(iA2);
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickFeedback = arg1;
        arg1 = api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$1.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$1) arg1).$init(self);
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetCallback = arg1;
        arg1 = ((api.android.view.View) self).getContext();
        arg2 = "accessibility";
        arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityManager.class);
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).updateInteractableState();
        arg1 = api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$2.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$2) arg1).$init(self);
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
        return;
    }

    /** a(Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView;Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityViewCommand$CommandArguments;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) arg1).lambda$onBottomSheetStateChanged$0(arg2, arg3);
        return iA0;
    }

    /** access$000(Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView;I)V */
    public static void access$000(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) arg1).onBottomSheetStateChanged(arg2);
        return;
    }

    /** access$100(Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView;)Z */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) arg1).expandOrCollapseBottomSheetIfPossible();
        return iA0;
    }

    /** announceAccessibilityEvent(Ljava/lang/String;)V */
    public static void announceAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 16384;
                    o0 = api.android.view.accessibility.AccessibilityEvent.obtain(i0);
                    o1 = ((api.android.view.accessibility.AccessibilityRecord) o0).getText();
                    ((api.java.util.List) o1).add(arg1);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager;
                    ((api.android.view.accessibility.AccessibilityManager) arg1).sendAccessibilityEvent(o0);
                    return;
            }
        }
    }

    /** expandOrCollapseBottomSheetIfPossible()Z */
    public static int expandOrCollapseBottomSheetIfPossible(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).interactable;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickFeedback;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).announceAccessibilityEvent(o0);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).isFitToContents();
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).shouldSkipHalfExpandedStateWhenDragging();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).getState();
                    i3 = 6;
                    i4 = 3;
                    i5 = 4;
                    if (i0 != i5) { block = 8; continue; }
                case 6:
                    if (i1 == 0) { block = 15; continue; }
                case 7:
                    block = 16; continue;
                case 8:
                    if (i0 != i4) { block = 12; continue; }
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 16; continue;
                case 11:
                    i3 = i5;
                    block = 16; continue;
                case 12:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpand;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i4 = i5;
                case 15:
                    i3 = i4;
                case 16:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setState(i3);
                    return i2;
            }
        }
    }

    /** findParentBottomSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public static Object findParentBottomSheetBehavior(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                case 1:
                    o0 = api.com.google.android.material.bottomsheet.BottomSheetDragHandleView.getParentView(o0);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    i2 = (o1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).getBehavior();
                    i2 = (o1 instanceof api.com.google.android.material.bottomsheet.BottomSheetBehavior ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.bottomsheet.BottomSheetBehavior.class);
                    return o1;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getParentView(Landroid/view/View;)Landroid/view/View; */
    public static Object getParentView(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** lambda$onBottomSheetStateChanged$0(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityViewCommand$CommandArguments;)Z */
    public static int lambda$onBottomSheetStateChanged$0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).expandOrCollapseBottomSheetIfPossible();
        return iA1;
    }

    /** onBottomSheetStateChanged(I)V */
    public static void onBottomSheetStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpand = arg1;
                    block = 4; continue;
                case 2:
                    i0 = 3;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpand = arg1;
                case 4:
                    oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpand;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToExpandActionLabel;
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).clickToCollapseActionLabel;
                case 7:
                    o1 = api.com.google.android.material.bottomsheet.a.$allocate();
                    ((api.com.google.android.material.bottomsheet.a) o1).$init(self);
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(self, oA1, o0, o1);
                    return;
            }
        }
    }

    /** setBottomSheetBehavior(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V */
    public static void setBottomSheetBehavior(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetCallback;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).removeBottomSheetCallback(o1);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setAccessibilityDelegateView(o1);
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).setAccessibilityDelegateView(self);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).getState();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).onBottomSheetStateChanged(iA1);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetCallback;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).addBottomSheetCallback(o0);
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).updateInteractableState();
                    return;
            }
        }
    }

    /** updateInteractableState()V */
    public static void updateInteractableState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityServiceEnabled;
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).interactable = i0;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).bottomSheetBehavior;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 2;
                case 7:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, i1);
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).interactable;
                    ((api.android.view.View) self).setClickable(i0);
                    return;
            }
        }
    }

    /** onAccessibilityStateChanged(Z)V */
    public static void onAccessibilityStateChanged(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityServiceEnabled = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).updateInteractableState();
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).findParentBottomSheetBehavior();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).setBottomSheetBehavior(o0);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.accessibility.AccessibilityManager) o0).addAccessibilityStateChangeListener(self);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).onAccessibilityStateChanged(i0);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).accessibilityManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.accessibility.AccessibilityManager) o0).removeAccessibilityStateChangeListener(self);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView) self).setBottomSheetBehavior(o0);
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }
}
