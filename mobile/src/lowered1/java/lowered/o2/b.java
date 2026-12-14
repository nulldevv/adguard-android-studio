package lowered.o2;

/** o2.b */
public final class b {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object a;
    /** Lo2/A0; */
    public Object b;
    /** Landroid/view/View; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/A0;Landroid/view/View;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "newRowView";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.o2.b) self).b;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.o2.b) self).c = arg2;
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) arg2).setAlpha(Float.intBitsToFloat(iA1));
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) arg2).setEnabled(iA1);
                    ((api.o2.b) self).f(arg2);
                    return;
            }
        }
    }

    /** b(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o6 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView.$allocate();
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        o1 = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).$init(o1, o2, i3, i4, o5);
        iA1 = api.e.e.N0;
        ((api.androidx.appcompat.widget.AppCompatImageView) o6).setImageResource(iA1);
        return o6;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.o2.b) self).b = o0;
                    o1 = ((api.o2.b) self).c;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i8 = 28;
                    i9 = 0;
                    o9 = null;
                    i2 = 1;
                    l3 = 0L;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    api.h5.a.g(o1, i2, l3, l5, o7, i8, o9);
                case 2:
                    ((api.o2.b) self).c = o0;
                    o1 = ((api.o2.b) self).a;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o1).e();
                    ((api.o2.b) self).d(o1);
                    ((api.o2.b) self).a = o0;
                case 4:
                    return;
            }
        }
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 5:
                    return;
            }
        }
    }

    /** e(Lo2/A0;Landroid/view/View;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.o2.b) self).b = arg1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.o2.b) self).c = arg2;
                    i8 = 28;
                    i9 = 0;
                    o9 = null;
                    i2 = 1;
                    l3 = 0L;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    o1 = arg2;
                    api.h5.a.k(o1, i2, l3, l5, o7, i8, o9);
                    ((api.o2.b) self).f(arg2);
                case 2:
                    return;
            }
        }
    }

    /** f(Landroid/view/View;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.o2.b) self).a;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    o1 = ((api.o2.b) self).b(arg1);
                    ((api.o2.b) self).a = o1;
                case 7:
                    arg1 = ((api.android.view.View) o1).getParent();
                    if (arg1 == o0) { block = 9; continue; }
                case 8:
                    ((api.o2.b) self).d(o1);
                    arg1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i2 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).$init(i2, i2);
                    i2 = 17;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).gravity = i2;
                    o2 = api.e7.E.a;
                    ((api.android.view.ViewGroup) o0).addView(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(iA1));
                    i9 = 30;
                    i10 = 0;
                    o10 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    l6 = 0L;
                    i8 = 0;
                    o8 = null;
                    o2 = o1;
                    api.h5.a.g(o2, i3, l4, l6, o8, i9, o10);
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o1).d();
                    return;
            }
        }
    }
}
