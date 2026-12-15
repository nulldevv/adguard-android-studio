package lowered.u4;

/** BottomSelectionIndicatorListener.kt (u4.b) */
public final class BottomSelectionIndicatorListener {
    /** Landroid/view/View; */
    public Object selectionIndicator;
    /** Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public Object navigationView;
    /** Lu4/a; */
    public Object indicatorViewModel;
    /** Landroid/view/ViewGroup; */
    public Object wrapper;
    /** Lt7/a; */
    public Object getCount;
    /** Lt7/a; */
    public Object getXShift;

    /** <init>(Landroid/view/View;Lcom/google/android/material/bottomnavigation/BottomNavigationView;Lu4/a;)V */
    public static void initialize(Object self, Object selectionIndicator, Object navigationView, Object indicatorViewModel) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "selectionIndicator";
                    api.kotlin.jvm.internal.Intrinsics.g(selectionIndicator, o0);
                    o0 = "navigationView";
                    api.kotlin.jvm.internal.Intrinsics.g(navigationView, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator = selectionIndicator;
                    ((api.u4.BottomSelectionIndicatorListener) self).navigationView = navigationView;
                    ((api.u4.BottomSelectionIndicatorListener) self).indicatorViewModel = indicatorViewModel;
                    selectionIndicator = api.W4.NavigationExtensions.a(navigationView);
                    ((api.u4.BottomSelectionIndicatorListener) self).wrapper = selectionIndicator;
                    selectionIndicator = api.u4.BottomSelectionIndicatorListener$a.$allocate();
                    ((api.u4.BottomSelectionIndicatorListener$a) selectionIndicator).$init(self);
                    ((api.u4.BottomSelectionIndicatorListener) self).getCount = selectionIndicator;
                    selectionIndicator = api.u4.BottomSelectionIndicatorListener$b.$allocate();
                    ((api.u4.BottomSelectionIndicatorListener$b) selectionIndicator).$init(self);
                    ((api.u4.BottomSelectionIndicatorListener) self).getXShift = selectionIndicator;
                    if (indicatorViewModel == null) { block = 3; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.u4.BottomNavigationViewModel) indicatorViewModel).b());
                    iA2 = 0;
                    navigationView = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.u4.BottomNavigationViewModel) indicatorViewModel).b());
                    iA2 = 0;
                    navigationView = null;
                    ((api.u4.BottomSelectionIndicatorListener) self).c(Float.intBitsToFloat(iA1), iA2);
                case 3:
                    return;
            }
        }
    }

    /** a(Lu4/b;)Landroid/view/ViewGroup; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.u4.BottomSelectionIndicatorListener) arg1).wrapper;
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
                    ((api.u4.BottomSelectionIndicatorListener) arg1).c(Float.intBitsToFloat(bits1), arg3);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Integer;)V */
    public static void b(Object self, Object destId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u4.BottomSelectionIndicatorListener) self).getCount;
                    o0 = ((api.t7.Functions$a) o0).invoke();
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
                    o1 = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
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
                    o3 = ((api.u4.BottomSelectionIndicatorListener) self).getXShift;
                    o3 = ((api.t7.Functions$a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 9:
                    if (i5 >= i0) { block = 18; continue; }
                case 10:
                    o6 = ((api.u4.BottomSelectionIndicatorListener) self).wrapper;
                    o6 = ((api.android.view.ViewGroup) o6).getChildAt(i5);
                    i7 = ((api.android.view.View) o6).getId();
                    if (destId != null) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    i8 = ((api.java.lang.Integer) destId).intValue();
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
                    destId = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
                    iA1 = ((api.android.view.View) destId).getLeft();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA1));
                    destId = ((api.u4.BottomSelectionIndicatorListener) self).indicatorViewModel;
                    if (destId != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.u4.BottomNavigationViewModel) destId).d(Float.intBitsToFloat(i3));
                case 16:
                    iA1 = 2;
                    api.u4.BottomSelectionIndicatorListener.d(self, Float.intBitsToFloat(i3), i4, iA1, o2);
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
    public static void c(Object self, float translationX, int withAnimation) throws Throwable {
        int bits1 = Float.floatToRawIntBits(translationX);
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (withAnimation != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
                    ((api.android.view.View) oA2).setTranslationX(Float.intBitsToFloat(bits1));
                    return;
                case 2:
                    oA2 = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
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
    public static void e(Object self, Object navController) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (navController == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) navController).getCurrentDestination();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = ((api.u4.BottomSelectionIndicatorListener) self).wrapper;
                    navController = api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions.b(navController, o0, o1);
                    if (navController == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Integer) navController).intValue();
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    navController = null;
                case 7:
                    ((api.u4.BottomSelectionIndicatorListener) self).f();
                    navController = api.java.lang.Integer.valueOf(iA1);
                    ((api.u4.BottomSelectionIndicatorListener) self).b(navController);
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
                    o0 = ((api.u4.BottomSelectionIndicatorListener) self).wrapper;
                    o0 = ((api.android.view.View) o0).getContext();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = api.i3.b.c;
                    i1 = api.y3.DimensionExtensions.d(o0, i1);
                    i2 = api.i3.b.b;
                    i0 = api.y3.DimensionExtensions.d(o0, i2);
                    o2 = ((api.u4.BottomSelectionIndicatorListener) self).navigationView;
                    o2 = ((api.com.google.android.material.navigation.NavigationBarView) o2).getMenu();
                    i2 = ((api.android.view.Menu) o2).size();
                    i3 = 0;
                    o3 = null;
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.u4.BottomSelectionIndicatorListener) self).wrapper;
                    o2 = ((api.android.view.ViewGroup) o2).getChildAt(i3);
                    i3 = ((api.android.view.View) o2).getWidth();
                case 2:
                    o2 = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    i3 = i3 - i0;
                    i0 = api.java.lang.Math.max(i1, i3);
                    ((api.android.view.ViewGroup$LayoutParams) o2).width = i0;
                    o0 = ((api.u4.BottomSelectionIndicatorListener) self).selectionIndicator;
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object controller, Object destination, Object arguments) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arguments = "controller";
                    api.kotlin.jvm.internal.Intrinsics.g(controller, arguments);
                    arguments = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(destination, arguments);
                    ((api.u4.BottomSelectionIndicatorListener) self).f();
                    iA3 = ((api.androidx.navigation.NavDestination) destination).getId();
                    arguments = api.java.lang.Integer.valueOf(iA3);
                    o0 = ((api.u4.BottomSelectionIndicatorListener) self).wrapper;
                    controller = api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions.b(controller, arguments, o0);
                    if (controller == null) { block = 5; continue; }
                case 1:
                    arguments = ((api.u4.BottomSelectionIndicatorListener) self).navigationView;
                    iA3 = ((api.com.google.android.material.navigation.NavigationBarView) arguments).getSelectedItemId();
                    i0 = ((api.java.lang.Integer) controller).intValue();
                    if (iA3 == i0) { block = 5; continue; }
                case 2:
                    arguments = ((api.u4.BottomSelectionIndicatorListener) self).navigationView;
                    arguments = ((api.com.google.android.material.navigation.NavigationBarView) arguments).getMenu();
                    i0 = ((api.java.lang.Integer) controller).intValue();
                    arguments = ((api.android.view.Menu) arguments).findItem(i0);
                    if (arguments != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    ((api.android.view.MenuItem) arguments).setChecked(i0);
                case 5:
                    if (controller == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Integer) controller).intValue();
                    block = 8; continue;
                case 7:
                    iA1 = ((api.androidx.navigation.NavDestination) destination).getId();
                case 8:
                    controller = api.java.lang.Integer.valueOf(iA1);
                    ((api.u4.BottomSelectionIndicatorListener) self).b(controller);
                    return;
            }
        }
    }
}
