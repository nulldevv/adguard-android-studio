package lowered.Z4;

/** Z4.l */
public final class l {
    /** LZ4/l$b; */
    public static Object t;
    /** LC3/a; */
    public static Object u;
    /** Lkotlin/jvm/functions/Function1; */
    public Object q;
    public int r;
    /** Landroidx/navigation/NavController; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.Z4.l$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z4.l$b) o0).$init(o1);
        api.Z4.l.t = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.Z4.l.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.Z4.l.u = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.Z4.l$a.$allocate();
        ((api.Z4.l$a) o0).$init(arg1);
        ((api.Z4.l) self).$init(o0, arg2);
        return;
    }

    /** <init>(IIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.i3.f.K;
                case 2:
                    ((api.Z4.l) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** <init>(Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "navGraphIdLambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.T4.d) self).$init();
        ((api.Z4.l) self).q = arg1;
        ((api.Z4.l) self).r = arg2;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;IILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.i3.f.K;
                case 2:
                    ((api.Z4.l) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** I(Landroidx/fragment/app/Fragment;)Z */
    public static int I(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z4.k ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z4.k.class);
                    iA1 = ((api.Z4.k) arg1).v();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** J()Landroidx/fragment/app/Fragment; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i1 = ((api.Z4.l) self).r;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getChildFragmentManager();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** K()Landroidx/navigation/NavController; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z4.l) self).s;
        return o0;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z4.l.u;
                    o1 = "Unable to find current fragment!";
                    ((api.C3.a) o0).warn(o1);
                    return;
                case 2:
                    i1 = ((api.Z4.l) self).I(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getArguments();
                    o0 = api.x3.c.a(o0);
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.Z4.l) self).s;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.androidx.navigation.NavController) o1).popBackStack(i0, i2);
                    if (i1 != 0) { block = 11; continue; }
                case 7:
                    try {
                        o1 = ((api.Z4.l) self).s;
                        if (o1 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.navigation.NavController) o1).navigate(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = caughtError;
                    o2 = api.Z4.l.u;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to back destination ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).warn(o0, o1);
                    ((api.Z4.l) self).N();
                case 11:
                    return;
                case 12:
                    ((api.Z4.l) self).N();
                    return;
            }
        }
    }

    /** M(ILandroid/os/Bundle;)V */
    public static void M(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).navigate(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).s;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.navigation.NavController) o0).popBackStack();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.android.app.Activity) self).finishAfterTransition();
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.Z4.l) self).N();
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getArguments();
                    o0 = api.x3.c.a(o0);
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.Z4.l) self).s;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.androidx.navigation.NavController) o1).popBackStack(i0, i2);
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    try {
                        o1 = ((api.Z4.l) self).s;
                        if (o1 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.navigation.NavController) o1).navigate(i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = caughtError;
                    o2 = api.Z4.l.u;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to navigate to back destination ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).warn(o0, o1);
                    ((api.Z4.l) self).N();
                case 9:
                    return;
                case 10:
                    ((api.Z4.l) self).N();
                    return;
            }
        }
    }

    /** P(Landroid/content/Intent;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z4.g.d;
                    arg1 = ((api.Z4.g$a) o0).a(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.Z4.g) arg1).b();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.Z4.l) self).s;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavController) o0).getCurrentDestination();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = ((api.Z4.g) arg1).b();
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.Z4.g) arg1).c();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 9:
                    if (i2 >= i1) { block = 11; continue; }
                case 10:
                    i3 = ((int[]) o0)[i2];
                    o4 = ((api.Z4.g) arg1).a();
                    ((api.Z4.l) self).M(i3, o4);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    i0 = ((api.Z4.g) arg1).b();
                    arg1 = ((api.Z4.g) arg1).a();
                    ((api.Z4.l) self).M(i0, arg1);
                    return;
            }
        }
    }

    /** Q(I)V */
    public static void Q(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z4.l) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).setGraph(arg1);
                case 2:
                    return;
            }
        }
    }

    /** s(Landroid/content/Intent;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.T4.d) self).$parent$s(arg1);
        ((api.Z4.l) self).P(arg1);
        return;
    }

    /** u(Landroid/os/Bundle;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedInstanceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.T4.d) self).$parent$u(arg1);
                    o0 = ((api.Z4.l) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).restoreState(arg1);
                case 2:
                    arg1 = api.Z4.g.d;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.Z4.g$a) arg1).a(o0);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        ((api.T4.d) self).$parent$v();
        o0 = ((api.android.app.Activity) self).getIntent();
        ((api.Z4.l) self).P(o0);
        return;
    }

    /** w(I)V */
    public static void w(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.d) self).$parent$w(arg1);
                    arg1 = ((api.Z4.l) self).r;
                    oA1 = api.androidx.navigation.ActivityKt.findNavController(self, arg1);
                    ((api.Z4.l) self).s = oA1;
                    oA1 = ((api.Z4.l) self).q;
                    oA1 = ((api.kotlin.jvm.functions.Function1) oA1).invoke(self);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) oA1).intValue();
                    ((api.Z4.l) self).Q(arg1);
                    oA1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i0 = ((api.Z4.l) self).r;
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).findFragmentById(i0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.Z4.l$c.$allocate();
                    ((api.Z4.l$c) o0).$init(self);
                    api.Z4.f.a(self, oA1, o0);
                case 2:
                    return;
            }
        }
    }
}
