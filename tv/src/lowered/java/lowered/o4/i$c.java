package lowered.o4;

/** o4.i$c */
public final class i$c {
    /** Lo4/i; */
    public Object a;

    /** <init>(Lo4/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.o4.i$c) self).a = arg1;
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "host";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "info";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.android.view.View$AccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.o4.i$c) self).a;
        o0 = "android.widget.Switch";
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).setClassName(o0);
        i0 = 1;
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).setCheckable(i0);
        i0 = ((api.o4.n) arg1).isChecked();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).setChecked(i0);
        arg1 = ((api.o4.n) arg1).d();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).setText(arg1);
        return;
    }
}
