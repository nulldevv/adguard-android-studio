package lowered.v2;

/** v2.d */
public final class d {
    /** Ljava/lang/Integer; */
    public Object a;
    /** Landroid/view/View; */
    public Object b;
    /** Landroidx/coordinatorlayout/widget/CoordinatorLayout; */
    public Object c;
    public boolean d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v2.d) self).d;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.v2.d) self).b;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.v2.d) self).c;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i2 = 2;
                    o3 = new int[i2];
                    ((api.android.view.View) o0).getLocationOnScreen(o3);
                    i4 = 1;
                    i5 = ((int[]) o3)[i4];
                    o6 = ((api.v2.d) self).a;
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    if (i5 == i6) { block = 15; continue; }
                case 9:
                    i5 = ((int[]) o3)[i4];
                    i6 = ((api.android.view.View) o0).getHeight();
                    i5 = i5 + i6;
                    i3 = ((int[]) o3)[i4];
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.v2.d) self).a = o3;
                    o2 = new int[i2];
                    ((api.android.view.View) o1).getLocationOnScreen(o2);
                    i2 = ((int[]) o2)[i4];
                    i1 = ((api.android.view.View) o1).getHeight();
                    i2 = i2 + i1;
                    i5 = i5 - i2;
                    if (i5 == 0) { block = 15; continue; }
                case 10:
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    i2 = (o1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    block = 13; continue;
                case 12:
                    i1 = 0;
                    o1 = null;
                case 13:
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i2 = i2 + i5;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin = i2;
                    ((api.android.view.View) o0).setLayoutParams(o1);
                case 15:
                    return;
            }
        }
    }

    /** b(Landroid/view/View;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.v2.d) self).a = o0;
                    ((api.v2.d) self).b = o0;
                    ((api.v2.d) self).c = o0;
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.View) arg1).getParent();
                    block = 4; continue;
                case 3:
                    o1 = o0;
                case 4:
                    i1 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 5:
                    o1 = ((api.v2.d) self).c;
                    if (o1 != null) { block = 11; continue; }
                case 6:
                    o1 = ((api.android.view.View) arg1).getParent();
                    o2 = "getParent(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    i2 = (o1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    ((api.v2.d) self).c = o1;
                    ((api.v2.d) self).b = arg1;
                    block = 1; continue;
                case 8:
                    iA1 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = o1;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 1; continue;
                case 10:
                    arg1 = o0;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.d) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin = i2;
                    ((api.android.view.View) o0).setLayoutParams(o1);
                case 3:
                    return;
            }
        }
    }

    /** d(Z)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v2.d) self).d;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.d) self).a = o0;
                    ((api.v2.d) self).c();
                case 3:
                    ((api.v2.d) self).d = arg1;
                    ((api.v2.d) self).a();
                    return;
            }
        }
    }
}
