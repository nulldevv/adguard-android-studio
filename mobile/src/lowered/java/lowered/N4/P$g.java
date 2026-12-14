package lowered.N4;

/** N4.P$g */
public final class P$g {
    /** LN4/S; */
    public Object a;
    /** LN4/P; */
    public Object b;
    /** LN4/e0; */
    public Object c;

    /** <init>(LN4/S;LN4/P;LN4/e0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.N4.P$g) self).a = arg1;
        ((api.N4.P$g) self).b = arg2;
        ((api.N4.P$g) self).c = arg3;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = ((api.N4.P$g) self).a;
                    iA1 = ((api.N4.S) arg1).h();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionItemInfo(arg1);
                    block = 8; continue;
                case 2:
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getCollectionItemInfo();
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    o0 = ((api.N4.P$g) self).b;
                    o1 = ((api.N4.P$g) self).c;
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) o0).getCurrentList();
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                    o0 = ((api.java.util.List) o0).subList(i2, i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.N4.S.class);
                    i3 = ((api.N4.S) o3).h();
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 7:
                    i4 = ((api.java.util.List) o1).size();
                    i5 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) arg1).getRowSpan();
                    i6 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) arg1).getColumnIndex();
                    i7 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) arg1).getColumnSpan();
                    i8 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isHeading();
                    i9 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) arg1).isSelected();
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i4, i5, i6, i7, i8, i9);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCollectionItemInfo(arg1);
                case 8:
                    return;
            }
        }
    }
}
