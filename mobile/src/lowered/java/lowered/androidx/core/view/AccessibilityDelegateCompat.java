package lowered.androidx.core.view;

/** androidx.core.view.AccessibilityDelegateCompat */
public final class AccessibilityDelegateCompat {
    /** Landroid/view/View$AccessibilityDelegate; */
    public static Object DEFAULT_DELEGATE;
    /** Landroid/view/View$AccessibilityDelegate; */
    public Object mBridge;
    /** Landroid/view/View$AccessibilityDelegate; */
    public Object mOriginalDelegate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.view.View$AccessibilityDelegate.$allocate();
        ((api.android.view.View$AccessibilityDelegate) o0).$init();
        api.androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.AccessibilityDelegateCompat.DEFAULT_DELEGATE;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init(o0);
        return;
    }

    /** <init>(Landroid/view/View$AccessibilityDelegate;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate = arg1;
        arg1 = api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter.$allocate();
        ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) arg1).$init(self);
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).mBridge = arg1;
        return;
    }

    /** getActionList(Landroid/view/View;)Ljava/util/List; */
    public static Object getActionList(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_accessibility_actions;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                case 2:
                    return arg1;
            }
        }
    }

    /** isSpanStillValid(Landroid/text/style/ClickableSpan;Landroid/view/View;)Z */
    public static int isSpanStillValid(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg2).createAccessibilityNodeInfo();
                    arg2 = ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).getText();
                    arg2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getClickableSpans(arg2);
                    i1 = i0;
                case 2:
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((Object[]) arg2)[i1];
                    i2 = ((api.java.lang.Object) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** performClickableSpanAction(ILandroid/view/View;)Z */
    public static int performClickableSpanAction(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_accessibility_clickable_spans;
                    o0 = ((api.android.view.View) arg2).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.util.SparseArray.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    oA1 = ((api.android.util.SparseArray) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.ref.WeakReference.class);
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    oA1 = ((api.java.lang.ref.Reference) oA1).get();
                    oA1 = bridge.Runtime.cast(oA1, api.android.text.style.ClickableSpan.class);
                    i0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).isSpanStillValid(oA1, arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.text.style.ClickableSpan) oA1).onClick(arg2);
                    arg1 = 1;
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        iA1 = ((api.android.view.View$AccessibilityDelegate) o0).dispatchPopulateAccessibilityEvent(arg1, arg2);
        return iA1;
    }

    /** getAccessibilityNodeProvider(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat; */
    public static Object getAccessibilityNodeProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
                    arg1 = ((api.android.view.View$AccessibilityDelegate) o0).getAccessibilityNodeProvider(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).$init(arg1);
                    return o0;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getBridge()Landroid/view/View$AccessibilityDelegate; */
    public static Object getBridge(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mBridge;
        return o0;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        ((api.android.view.View$AccessibilityDelegate) o0).onInitializeAccessibilityEvent(arg1, arg2);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        arg2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).unwrap();
        ((api.android.view.View$AccessibilityDelegate) o0).onInitializeAccessibilityNodeInfo(arg1, arg2);
        return;
    }

    /** onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        ((api.android.view.View$AccessibilityDelegate) o0).onPopulateAccessibilityEvent(arg1, arg2);
        return;
    }

    /** onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int onRequestSendAccessibilityEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        iA1 = ((api.android.view.View$AccessibilityDelegate) o0).onRequestSendAccessibilityEvent(arg1, arg2, arg3);
        return iA1;
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.AccessibilityDelegateCompat.getActionList(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.List) o0).size();
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    i4 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o3).getId();
                    if (i4 != arg2) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o3).perform(arg1, arg3);
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
                    i1 = ((api.android.view.View$AccessibilityDelegate) o0).performAccessibilityAction(arg1, arg2, arg3);
                case 7:
                    if (i1 != 0) { block = 11; continue; }
                case 8:
                    i0 = api.androidx.core.R$id.accessibility_action_clickable_span;
                    if (arg2 != i0) { block = 11; continue; }
                case 9:
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    oA2 = "ACCESSIBILITY_CLICKABLE_SPAN_ID";
                    i0 = -1;
                    arg2 = ((api.android.os.BaseBundle) arg3).getInt(oA2, i0);
                    i1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).performClickableSpanAction(arg2, arg1);
                case 11:
                    return i1;
            }
        }
    }

    /** sendAccessibilityEvent(Landroid/view/View;I)V */
    public static void sendAccessibilityEvent(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        ((api.android.view.View$AccessibilityDelegate) o0).sendAccessibilityEvent(arg1, arg2);
        return;
    }

    /** sendAccessibilityEventUnchecked(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void sendAccessibilityEventUnchecked(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).mOriginalDelegate;
        ((api.android.view.View$AccessibilityDelegate) o0).sendAccessibilityEventUnchecked(arg1, arg2);
        return;
    }
}
