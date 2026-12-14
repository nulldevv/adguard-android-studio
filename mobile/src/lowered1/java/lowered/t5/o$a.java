package lowered.t5;

/** t5.o$a */
public final class o$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "info";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.android.view.View$AccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = api.android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.ACTION_CLICK;
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).addAction(arg1);
        return;
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 16;
                    if (arg2 != i0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) arg1).performClick();
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    iA1 = ((api.android.view.View$AccessibilityDelegate) self).$parent$performAccessibilityAction(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
