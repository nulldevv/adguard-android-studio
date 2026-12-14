package lowered.u4;

/** u4.b */
public final class b {
    /** Landroid/view/View; */
    public Object a;
    /** Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public Object b;
    /** Lu4/a; */
    public Object c;
    /** Landroid/view/ViewGroup; */
    public Object d;
    /** Lt7/a; */
    public Object e;
    /** Lt7/a; */
    public Object f;

    /** <init>(Landroid/view/View;Lcom/google/android/material/bottomnavigation/BottomNavigationView;Lu4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "selectionIndicator";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "navigationView";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.u4.b) self).a = arg1;
                    ((api.u4.b) self).b = arg2;
                    ((api.u4.b) self).c = arg3;
                    arg1 = api.W4.h.a(arg2);
                    ((api.u4.b) self).d = arg1;
                    arg1 = api.u4.b$a.$allocate();
                    ((api.u4.b$a) arg1).$init(self);
                    ((api.u4.b) self).e = arg1;
                    arg1 = api.u4.b$b.$allocate();
                    ((api.u4.b$b) arg1).$init(self);
                    ((api.u4.b) self).f = arg1;
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.u4.a) arg3).b());
                    iA2 = 0;
                    arg2 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.u4.a) arg3).b());
                    iA2 = 0;
                    arg2 = null;
                    ((api.u4.b) self).c(Float.intBitsToFloat(iA1), iA2);
                case 3:
                    return;
            }
        }
    }

    /** a(Lu4/b;)Landroid/view/ViewGroup; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.u4.b) arg1).d;
        return arg1;
    }

    /** d(Lu4/b;FZILjava/lang/Object;)V */
    public static void d(Object arg1, float arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                case 2:
                    ((api.u4.b) arg1).c(Float.intBitsToFloat(bits1), arg3);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Integer;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u4.b) self).e;
                    o0 = ((api.t7.a) o0).invoke();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 18; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.u4.b) self).a;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).width;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = ((api.java.lang.Number) o1).intValue();
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    if (o1 == null) { block = 18; continue; }
                case 8:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o3 = ((api.u4.b) self).f;
                    o3 = ((api.t7.a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 9:
                    if (i5 >= i0) { block = 18; continue; }
                case 10:
                    o6 = ((api.u4.b) self).d;
                    o6 = ((api.android.view.ViewGroup) o6).getChildAt(i5);
                    i7 = ((api.android.view.View) o6).getId();
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    i8 = ((api.java.lang.Integer) arg1).intValue();
                    if (i8 != i7) { block = 17; continue; }
                case 13:
                    iA1 = ((api.android.view.View) o6).getLeft();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                    iA1 = ((api.android.view.View) o6).getWidth();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = 0x40000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                    arg1 = ((api.u4.b) self).a;
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA1));
                    arg1 = ((api.u4.b) self).c;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.u4.a) arg1).d(Float.intBitsToFloat(i3));
                case 16:
                    iA1 = 2;
                    api.u4.b.d(self, Float.intBitsToFloat(i3), i4, iA1, o2);
                    block = 18; continue;
                case 17:
                    i5 = i5 + 1;
                    block = 9; continue;
                case 18:
                    return;
            }
        }
    }

    /** c(FZ)V */
    public static void c(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.u4.b) self).a;
                    ((api.android.view.View) oA2).setTranslationX(Float.intBitsToFloat(bits1));
                    return;
                case 2:
                    oA2 = ((api.u4.b) self).a;
                    oA2 = api.androidx.core.view.ViewCompat.animate(oA2);
                    i0 = 0x3f800000;
                    oA2 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA2).alpha(Float.intBitsToFloat(i0));
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA2).translationX(Float.intBitsToFloat(bits1));
                    oA2 = api.androidx.interpolator.view.animation.FastOutSlowInInterpolator.$allocate();
                    ((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) oA2).$init();
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).setInterpolator(oA2);
                    l0 = 200L;
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).setDuration(l0);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).start();
                    return;
            }
        }
    }

    /** e(Landroidx/navigation/NavController;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) arg1).getCurrentDestination();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = ((api.u4.b) self).d;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.k.b(arg1, o0, o1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    ((api.u4.b) self).f();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.u4.b) self).b(arg1);
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u4.b) self).d;
                    o0 = ((api.android.view.View) o0).getContext();
                    api.kotlin.jvm.internal.p.d(o0);
                    i1 = api.i3.b.c;
                    i1 = api.y3.f.d(o0, i1);
                    i2 = api.i3.b.b;
                    i0 = api.y3.f.d(o0, i2);
                    o2 = ((api.u4.b) self).b;
                    o2 = ((api.com.google.android.material.navigation.NavigationBarView) o2).getMenu();
                    i2 = ((api.android.view.Menu) o2).size();
                    i3 = 0;
                    o3 = null;
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.u4.b) self).d;
                    o2 = ((api.android.view.ViewGroup) o2).getChildAt(i3);
                    i3 = ((api.android.view.View) o2).getWidth();
                case 2:
                    o2 = ((api.u4.b) self).a;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    i3 = i3 - i0;
                    i0 = api.java.lang.Math.max(i1, i3);
                    ((api.android.view.ViewGroup$LayoutParams) o2).width = i0;
                    o0 = ((api.u4.b) self).a;
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "controller";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "destination";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    ((api.u4.b) self).f();
                    iA3 = ((api.androidx.navigation.NavDestination) arg2).getId();
                    arg3 = api.java.lang.Integer.valueOf(iA3);
                    o0 = ((api.u4.b) self).d;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.k.b(arg1, arg3, o0);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg3 = ((api.u4.b) self).b;
                    iA3 = ((api.com.google.android.material.navigation.NavigationBarView) arg3).getSelectedItemId();
                    i0 = ((api.java.lang.Integer) arg1).intValue();
                    if (iA3 == i0) { block = 5; continue; }
                case 2:
                    arg3 = ((api.u4.b) self).b;
                    arg3 = ((api.com.google.android.material.navigation.NavigationBarView) arg3).getMenu();
                    i0 = ((api.java.lang.Integer) arg1).intValue();
                    arg3 = ((api.android.view.Menu) arg3).findItem(i0);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    ((api.android.view.MenuItem) arg3).setChecked(i0);
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 8; continue;
                case 7:
                    iA1 = ((api.androidx.navigation.NavDestination) arg2).getId();
                case 8:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.u4.b) self).b(arg1);
                    return;
            }
        }
    }
}
