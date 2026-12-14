package lowered.t5;

/** t5.f$b */
public final class f$b {
    /** Lt5/f; */
    public Object a;

    /** <init>(Lt5/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.t5.f$b) self).a = arg1;
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.t5.f$b) self).a;
                    o0 = ((api.t5.f) o0).i();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    ((api.android.view.View$AccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    return;
            }
        }
    }
}
