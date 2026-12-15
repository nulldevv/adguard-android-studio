package lowered.androidx.core.view.accessibility;

/** AccessibilityNodeProviderCompat.java (androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) */
public final class AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19 {
    /** Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat; */
    public Object mCompat;

    /** <init>(Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.view.accessibility.AccessibilityNodeProvider) self).$init();
        ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) self).mCompat = arg1;
        return;
    }

    /** createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo; */
    public static Object createAccessibilityNodeInfo(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) self).mCompat;
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).createAccessibilityNodeInfo(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).unwrap();
                    return oA1;
            }
        }
    }

    /** findAccessibilityNodeInfosByText(Ljava/lang/String;I)Ljava/util/List; */
    public static Object findAccessibilityNodeInfosByText(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) self).mCompat;
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).findAccessibilityNodeInfosByText(arg1, arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.class);
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o2).unwrap();
                    ((api.java.util.List) oA2).add(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return oA2;
            }
        }
    }

    /** findFocus(I)Landroid/view/accessibility/AccessibilityNodeInfo; */
    public static Object findFocus(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) self).mCompat;
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).findFocus(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) oA1).unwrap();
                    return oA1;
            }
        }
    }

    /** performAction(IILandroid/os/Bundle;)Z */
    public static int performAction(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi19) self).mCompat;
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) o0).performAction(arg1, arg2, arg3);
        return arg1;
    }
}
