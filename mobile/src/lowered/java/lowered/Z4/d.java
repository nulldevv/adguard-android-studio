package lowered.Z4;

/** Z4.d */
public final class d {
    /** Ljava/util/Set; */
    public Object A;
    /** Ljava/util/Set; */
    public Object B;
    /** Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public Object C;
    /** Landroid/view/View; */
    public Object D;
    /** Landroid/view/View; */
    public Object E;
    /** Lu4/b; */
    public Object F;
    /** Le7/g; */
    public Object G;
    /** LT4/d$a; */
    public Object H;
    public int v;
    public int w;
    public int x;
    /** Ljava/lang/Integer; */
    public Object y;
    public int z;

    /** <init>(IIIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        o0 = "hideBottomNavFor";
        o9 = arg8;
        api.kotlin.jvm.internal.p.g(o9, o0);
        o0 = "destinationsWithCustomWindowInsets";
        o10 = arg9;
        api.kotlin.jvm.internal.p.g(o10, o0);
        o2 = api.Z4.d$a.$allocate();
        i0 = arg1;
        ((api.Z4.d$a) o2).$init(arg1);
        o1 = self;
        i3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        o7 = arg6;
        i8 = arg7;
        ((api.Z4.d) o1).$init(o2, i3, i4, i5, i6, o7, i8, o9, o10);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;IIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA6 = 0, iA8 = 0;
        o0 = self;
        o1 = arg8;
        o2 = arg9;
        o3 = "navGraphIdLambda";
        o4 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o3);
        o3 = "destinationsWithoutBottomNav";
        api.kotlin.jvm.internal.p.g(o1, o3);
        o3 = "destinationsWithCustomWindowInsets";
        api.kotlin.jvm.internal.p.g(o2, o3);
        ((api.Z4.l) self).$init(arg1, arg2);
        i3 = arg3;
        ((api.Z4.d) o0).v = i3;
        i3 = arg4;
        ((api.Z4.d) o0).w = i3;
        i3 = arg5;
        ((api.Z4.d) o0).x = i3;
        o3 = arg6;
        ((api.Z4.d) o0).y = o3;
        i3 = arg7;
        ((api.Z4.d) o0).z = i3;
        ((api.Z4.d) o0).A = o1;
        ((api.Z4.d) o0).B = o2;
        o1 = api.v3.c.$allocate();
        i2 = 0;
        o2 = null;
        ((api.v3.c) o1).$init(o2);
        o3 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o4 = api.u4.a.class;
        o4 = api.kotlin.jvm.internal.H.b(o4);
        o5 = api.v3.a.$allocate();
        ((api.v3.a) o5).$init(self);
        o6 = api.v3.b.$allocate();
        ((api.v3.b) o6).$init(o2, self);
        ((api.androidx.lifecycle.ViewModelLazy) o3).$init(o4, o5, o1, o6);
        ((api.Z4.d) o0).G = o3;
        o1 = api.T4.d$a.$allocate();
        i2 = 61;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        arg1 = o1;
        arg2 = i4;
        arg3 = i5;
        arg4 = i6;
        arg5 = i7;
        iA6 = i8;
        arg7 = i9;
        iA8 = i2;
        arg9 = o3;
        ((api.T4.d$a) arg1).$init(arg2, arg3, arg4, arg5, iA6, arg7, iA8, arg9);
        ((api.Z4.d) o0).H = o1;
        return;
    }

    /** R(LZ4/d;Landroid/view/View;IIIIIIII)V */
    public static void R(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.Z4.d.V(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** S(LZ4/d;Landroid/view/MenuItem;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        api.Z4.d.U(arg1, arg2);
        return;
    }

    /** T(LZ4/d;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void T(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.Z4.d.W(arg1, arg2, arg3, arg4);
        return;
    }

    /** U(LZ4/d;Landroid/view/MenuItem;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "item";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.Z4.l) arg1).K();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.android.view.MenuItem) arg2).getItemId();
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = ((api.Z4.l) arg1).K();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    api.androidx.navigation.ui.NavigationUI.onNavDestinationSelected(arg2, arg1, i0);
                case 6:
                    return;
            }
        }
    }

    /** V(LZ4/d;Landroid/view/View;IIIIIIII)V */
    public static void V(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    arg5 = arg5 - arg3;
                    arg9 = arg9 - arg7;
                    if (arg5 == arg9) { block = 3; continue; }
                case 1:
                    arg2 = ((api.Z4.d) arg1).F;
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.Z4.l) arg1).K();
                    ((api.u4.b) arg2).e(arg1);
                case 3:
                    return;
            }
        }
    }

    /** W(LZ4/d;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void W(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg4);
                    arg4 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.g(arg2, arg4);
                    arg2 = "destination";
                    api.kotlin.jvm.internal.p.g(arg3, arg2);
                    arg2 = ((api.Z4.d) arg1).A;
                    iA3 = ((api.androidx.navigation.NavDestination) arg3).getId();
                    arg4 = api.java.lang.Integer.valueOf(iA3);
                    iA1 = ((api.java.util.Set) arg2).contains(arg4);
                    arg4 = ((api.Z4.d) arg1).Y();
                    i0 = iA1 ^ 1;
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.android.view.View) arg4).setVisibility(i0);
                    arg4 = ((api.Z4.d) arg1).Z();
                    i0 = iA1 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    ((api.android.view.View) arg4).setVisibility(i0);
                    arg4 = ((api.Z4.d) arg1).E;
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    ((api.android.view.View) arg4).setVisibility(i1);
                case 11:
                    arg2 = ((api.Z4.d) arg1).B;
                    iA2 = ((api.androidx.navigation.NavDestination) arg3).getId();
                    arg3 = api.java.lang.Integer.valueOf(iA2);
                    iA1 = ((api.java.util.Set) arg2).contains(arg3);
                    ((api.T4.d) arg1).H(iA1);
                    return;
            }
        }
    }

    /** X(LZ4/d;)Lu4/a; */
    public static Object X(Object arg1) throws Throwable {
        arg1 = ((api.Z4.d) arg1).b0();
        return arg1;
    }

    /** C()LT4/d$a; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.d) self).H;
        return o0;
    }

    /** Y()Lcom/google/android/material/bottomnavigation/BottomNavigationView; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.d) self).C;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "bottomNavigationView";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** Z()Landroid/view/View; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.d) self).D;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "bottomSelectionIndicatorView";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** a0()Lu4/b; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.d) self).F;
        return o0;
    }

    /** b0()Lu4/a; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.d) self).G;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.u4.a.class);
        return o0;
    }

    /** c0(I)V */
    public static void c0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.d) self).b0();
                    ((api.u4.a) o0).c(arg1);
                    o0 = ((api.Z4.d) self).Y();
                    i0 = ((api.com.google.android.material.navigation.NavigationBarView) o0).getSelectedItemId();
                    o1 = ((api.Z4.l) self).K();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavController) o1).getCurrentDestination();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.Z4.d) self).Y();
                    o2 = ((api.com.google.android.material.navigation.NavigationBarView) o2).getMenu();
                    ((api.android.view.Menu) o2).clear();
                    o2 = ((api.Z4.d) self).Y();
                    ((api.com.google.android.material.navigation.NavigationBarView) o2).inflateMenu(arg1);
                    oA1 = ((api.Z4.d) self).Y();
                    o2 = api.Z4.d$c.$allocate();
                    ((api.Z4.d$c) o2).$init(self, i0, o1);
                    api.W4.f.b(oA1, o2);
                    return;
            }
        }
    }

    /** d0(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.Z4.d) self).C = arg1;
        return;
    }

    /** e0(Landroid/view/View;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.Z4.d) self).D = arg1;
        return;
    }

    /** f0(Lu4/b;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        ((api.Z4.d) self).F = arg1;
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.d) self).$parent$r(arg1);
                    iA1 = ((api.Z4.d) self).v;
                    ((api.T4.d) self).setContentView(iA1);
                    iA1 = ((api.Z4.d) self).w;
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.bottomnavigation.BottomNavigationView.class);
                    ((api.Z4.d) self).d0(arg1);
                    arg1 = ((api.Z4.d) self).y;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.Z4.d) self).E = arg1;
                    arg1 = ((api.Z4.l) self).K();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.Z4.d) self).Y();
                    i2 = 0;
                    o2 = null;
                    api.androidx.navigation.ui.NavigationUI.setupWithNavController(o1, arg1, i2);
                case 5:
                    arg1 = ((api.Z4.d) self).Y();
                    o1 = api.Z4.a.$allocate();
                    ((api.Z4.a) o1).$init(self);
                    ((api.com.google.android.material.navigation.NavigationBarView) arg1).setOnItemReselectedListener(o1);
                    arg1 = ((api.Z4.d) self).Y();
                    i1 = ((api.Z4.d) self).x;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.Z4.d) self).e0(arg1);
                    arg1 = ((api.Z4.d) self).Y();
                    o0 = api.Z4.b.$allocate();
                    ((api.Z4.b) o0).$init(self);
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                    arg1 = ((api.Z4.d) self).A;
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.Z4.l) self).K();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = api.Z4.c.$allocate();
                    ((api.Z4.c) o0).$init(self);
                    ((api.androidx.navigation.NavController) arg1).addOnDestinationChangedListener(o0);
                case 8:
                    return;
            }
        }
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Z4.d) self).b0();
                    i0 = ((api.u4.a) o0).a();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z4.d) self).b0();
                    i1 = ((api.Z4.d) self).z;
                    ((api.u4.a) o0).c(i1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.Z4.d) self).b0();
                    i0 = ((api.u4.a) o0).a();
                    i1 = ((api.Z4.d) self).z;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.Z4.d) self).b0();
                    i0 = ((api.u4.a) o0).a();
                    ((api.Z4.d) self).c0(i0);
                case 4:
                    ((api.Z4.l) self).$parent$u(arg1);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.Z4.l) self).$parent$v();
        o0 = ((api.Z4.d) self).Y();
        o1 = api.Z4.d$b.$allocate();
        ((api.Z4.d$b) o1).$init(self);
        api.W4.f.b(o0, o1);
        return;
    }
}
