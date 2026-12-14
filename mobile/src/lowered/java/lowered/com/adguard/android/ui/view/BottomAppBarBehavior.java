package lowered.com.adguard.android.ui.view;

/** com.adguard.android.ui.view.BottomAppBarBehavior */
public final class BottomAppBarBehavior {
    /** Ljava/util/HashSet; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.com.adguard.android.ui.view.BottomAppBarBehavior) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.com.adguard.android.ui.view.BottomAppBarBehavior) self).a = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    ((api.com.adguard.android.ui.view.BottomAppBarBehavior) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a([I)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "ids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.view.BottomAppBarBehavior) self).a;
        arg1 = api.f7.i.K0(arg1);
        ((api.java.util.AbstractCollection) o0).addAll(arg1);
        return;
    }

    /** layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int layoutDependsOn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "parent";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "child";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "dependency";
        api.kotlin.jvm.internal.p.g(arg3, arg1);
        iA1 = (arg3 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
        return iA1;
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int onDependentViewChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "dependency";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = (arg3 instanceof api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onDependentViewChanged(arg1, arg2, arg3);
                    return iA1;
                case 5:
                    i2 = ((api.android.view.View) o0).getHeight();
                    i3 = ((api.android.view.View) arg1).getHeight();
                    i3 = i3 - i2;
                    i4 = 0;
                    o4 = null;
                    i3 = api.java.lang.Math.max(i4, i3);
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.view.View) o0).setY(Float.intBitsToFloat(i3));
                    ((api.android.view.View) o0).requestLayout();
                    arg1 = api.androidx.core.view.ViewGroupKt.getChildren(arg1);
                    arg1 = ((api.M8.h) arg1).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i5 = api.kotlin.jvm.internal.p.b(o3, arg2);
                    if (i5 != 0) { block = 6; continue; }
                case 8:
                    i5 = api.kotlin.jvm.internal.p.b(o3, arg3);
                    if (i5 != 0) { block = 6; continue; }
                case 9:
                    o5 = ((api.com.adguard.android.ui.view.BottomAppBarBehavior) self).a;
                    i6 = ((api.android.view.View) o3).getId();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    i5 = ((api.java.util.HashSet) o5).contains(o6);
                    if (i5 != 0) { block = 6; continue; }
                case 10:
                    o5 = ((api.android.view.View) o3).getLayoutParams();
                    i6 = (o5 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 13; continue;
                case 12:
                    o5 = o1;
                case 13:
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o5).bottomMargin = i2;
                case 16:
                    ((api.android.view.View) o3).setNestedScrollingEnabled(i4);
                    ((api.android.view.View) o3).requestLayout();
                    block = 6; continue;
                case 17:
                    arg1 = ((api.android.view.View) arg2).getLayoutParams();
                    iA3 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (iA3 == 0) { block = 19; continue; }
                case 18:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 19:
                    if (o1 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o0).getOffset();
                    i2 = i2 - iA1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin = i2;
                case 22:
                    ((api.android.view.View) arg2).requestLayout();
                    return i4;
            }
        }
    }
}
