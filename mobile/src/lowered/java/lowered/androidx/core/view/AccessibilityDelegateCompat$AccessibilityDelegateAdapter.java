package lowered.androidx.core.view;

/** androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter */
public final class AccessibilityDelegateCompat$AccessibilityDelegateAdapter {
    /** Landroidx/core/view/AccessibilityDelegateCompat; */
    public Object mCompat;

    /** <init>(Landroidx/core/view/AccessibilityDelegateCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat = arg1;
        return;
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) o0).dispatchPopulateAccessibilityEvent(arg1, arg2);
        return iA1;
    }

    /** getAccessibilityNodeProvider(Landroid/view/View;)Landroid/view/accessibility/AccessibilityNodeProvider; */
    public static Object getAccessibilityNodeProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
                    arg1 = ((api.androidx.core.view.AccessibilityDelegateCompat) o0).getAccessibilityNodeProvider(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) arg1).getProvider();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeProvider.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        ((api.androidx.core.view.AccessibilityDelegateCompat) o0).onInitializeAccessibilityEvent(arg1, arg2);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg2);
                    i1 = api.androidx.core.view.ViewCompat.isScreenReaderFocusable(arg1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setScreenReaderFocusable(i1);
                    i1 = api.androidx.core.view.ViewCompat.isAccessibilityHeading(arg1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setHeading(i1);
                    o1 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setPaneTitle(o1);
                    o1 = api.androidx.core.view.ViewCompat.getStateDescription(arg1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).setStateDescription(o1);
                    o1 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
                    ((api.androidx.core.view.AccessibilityDelegateCompat) o1).onInitializeAccessibilityNodeInfo(arg1, o0);
                    arg2 = ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).getText();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addSpansToExtras(arg2, arg1);
                    arg1 = api.androidx.core.view.AccessibilityDelegateCompat.getActionList(arg1);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    if (iA2 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(iA2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).addAction(o1);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        ((api.androidx.core.view.AccessibilityDelegateCompat) o0).onPopulateAccessibilityEvent(arg1, arg2);
        return;
    }

    /** onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int onRequestSendAccessibilityEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) o0).onRequestSendAccessibilityEvent(arg1, arg2, arg3);
        return iA1;
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) o0).performAccessibilityAction(arg1, arg2, arg3);
        return iA1;
    }

    /** sendAccessibilityEvent(Landroid/view/View;I)V */
    public static void sendAccessibilityEvent(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        ((api.androidx.core.view.AccessibilityDelegateCompat) o0).sendAccessibilityEvent(arg1, arg2);
        return;
    }

    /** sendAccessibilityEventUnchecked(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void sendAccessibilityEventUnchecked(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter) self).mCompat;
        ((api.androidx.core.view.AccessibilityDelegateCompat) o0).sendAccessibilityEventUnchecked(arg1, arg2);
        return;
    }
}
