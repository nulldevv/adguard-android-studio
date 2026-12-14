package lowered.N4;

/** N4.a$j */
public final class a$j {
    /** LN4/P; */
    public Object a;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;LN4/P;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.N4.a$j) self).a = arg2;
        ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) self).$init(arg1);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getCollectionInfo();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N4.a$j) self).a;
                    i0 = ((api.N4.P) o0).k();
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) arg1).getColumnCount();
                    i2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) arg1).isHierarchical();
                    iA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) arg1).getSelectionMode();
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i0, i1, i2, iA1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionInfo(arg1);
                case 2:
                    return;
            }
        }
    }
}
