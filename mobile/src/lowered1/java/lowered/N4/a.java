package lowered.N4;

/** N4.a */
public abstract class a {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object a;
    /** Lm3/e; */
    public Object b;
    /** LN4/W; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** LN4/g; */
    public Object e;
    /** LN4/k; */
    public Object f;
    /** LN4/i; */
    public Object g;
    /** LN4/h; */
    public Object h;
    /** LN4/e; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** k(LN4/P;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public abstract Object k(Object arg1);

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "recycler";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N4.a) self).a = arg1;
        ((api.N4.a) self).b = arg2;
        arg1 = api.N4.W.$allocate();
        ((api.N4.W) arg1).$init();
        ((api.N4.a) self).c = arg1;
        arg1 = api.N4.e.$allocate();
        ((api.N4.e) arg1).$init();
        ((api.N4.a) self).i = arg1;
        return;
    }

    /** a(LN4/a;)LN4/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.N4.a) arg1).i;
        return arg1;
    }

    /** b(LN4/a;)LN4/g; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.N4.a) arg1).e;
        return arg1;
    }

    /** c(LN4/a;)Lkotlin/jvm/functions/Function1; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N4.a) arg1).d;
        return arg1;
    }

    /** d(LN4/a;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N4.a) arg1).a;
        return arg1;
    }

    /** e(LN4/a;)LN4/i; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N4.a) arg1).g;
        return arg1;
    }

    /** f(LN4/a;LN4/f;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/b; */
    public static Object f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.a) arg1).A(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** g(LN4/a;LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j; */
    public static Object g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.a) arg1).B(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** h(LN4/a;LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k; */
    public static Object h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.a) arg1).C(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** i(LN4/a;Ljava/util/List;)I */
    public static int i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N4.a) arg1).O(arg2);
        return iA0;
    }

    /** j(LN4/a;Ljava/util/List;)I */
    public static int j(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N4.a) arg1).Q(arg2);
        return iA0;
    }

    /** A(LN4/f;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/b; */
    public static Object A(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.f) arg1).n();
                    o1 = api.N4.a$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.N4.f) arg1).l();
                    o0 = ((api.N4.a) self).J(arg3, o0);
                    o1 = ((api.N4.f) arg1).q();
                    o1 = ((api.N4.a) self).K(arg3, o1);
                    o2 = ((api.N4.f) arg1).p();
                    arg3 = ((api.N4.a) self).I(arg3, o2);
                case 3:
                    o6 = arg3;
                    o4 = o0;
                    o5 = o1;
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = ((api.N4.f) arg1).l();
                    o0 = ((api.N4.a) self).L(arg3, o0);
                    o1 = ((api.N4.f) arg1).q();
                    o1 = ((api.N4.a) self).M(arg3, o1);
                    o2 = ((api.N4.f) arg1).p();
                    arg3 = ((api.N4.a) self).I(arg3, o2);
                    block = 3; continue;
                case 6:
                    o2 = arg1;
                    o3 = arg2;
                    o7 = arg4;
                    arg1 = ((api.N4.f) o2).k(o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** B(LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j; */
    public static Object B(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.N4.l) arg1).p();
        o3 = ((api.N4.a) self).J(arg3, o0);
        o0 = ((api.N4.l) arg1).r();
        o4 = ((api.N4.a) self).K(arg3, o0);
        o0 = ((api.N4.l) arg1).q();
        o5 = ((api.N4.a) self).I(arg3, o0);
        o1 = arg1;
        o2 = arg2;
        o6 = arg4;
        arg1 = ((api.N4.l) o1).o(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** C(LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k; */
    public static Object C(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.N4.m) arg1).p();
        o3 = ((api.N4.a) self).L(arg3, o0);
        o0 = ((api.N4.m) arg1).r();
        o4 = ((api.N4.a) self).M(arg3, o0);
        o0 = ((api.N4.m) arg1).q();
        o5 = ((api.N4.a) self).I(arg3, o0);
        o1 = arg1;
        o2 = arg2;
        o6 = arg4;
        arg1 = ((api.N4.m) o1).o(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;LO4/c;LN4/X;)V */
    public static void D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$n.$allocate();
        ((api.N4.a$n) o0).$init(arg3);
        ((api.O4.c) arg2).e(o0);
        arg2 = api.N4.a$o.$allocate();
        ((api.N4.a$o) arg2).$init(arg3);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a) arg1).b(arg2);
        return;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;Lj3/a;)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.N4.a) self).R(arg2);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.N4.a$p.$allocate();
                    ((api.N4.a$p) o0).$init(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a) arg1).a(o0);
                    o0 = api.N4.a$q.$allocate();
                    ((api.N4.a$q) o0).$init(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a) arg1).b(o0);
                case 4:
                    return;
            }
        }
    }

    /** F(Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o2 = api.N4.a$r.$allocate();
                    ((api.N4.a$r) o2).$init(arg2);
                    arg2 = ((api.N4.a) self).e;
                    o0 = api.N4.b.class;
                    i3 = 0;
                    o3 = null;
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.N4.H) arg2).d();
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    arg2 = ((api.C5.b) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    o4 = ((api.N4.a) self).i;
                    i4 = ((api.N4.F) o4).a();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.f7.q.I0(arg2, o0);
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg2 = ((api.N4.a) self).i;
                    iA2 = ((api.N4.F) arg2).a();
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.f7.q.e(o0);
                    block = 10; continue;
                case 9:
                    arg2 = o3;
                case 10:
                    o0 = ((api.N4.a) self).e;
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o0 = ((api.N4.H) o0).c();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o4 = o0;
                    block = 14; continue;
                case 13:
                    o4 = o3;
                case 14:
                    o0 = ((api.N4.a) self).e;
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.N4.H) o0).a();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o5 = o0;
                    block = 18; continue;
                case 17:
                    o5 = o3;
                case 18:
                    o6 = api.N4.a$s.$allocate();
                    ((api.N4.a$s) o6).$init(self);
                    o7 = api.P4.b.$allocate();
                    o0 = o7;
                    o3 = arg2;
                    ((api.P4.b) o0).$init(o1, o2, o3, o4, o5, o6);
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addItemDecoration(o7);
                    return;
            }
        }
    }

    /** G(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).c;
                    i0 = ((api.N4.W) o0).b();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.N4.a) self).c;
                    i0 = ((api.N4.W) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = new api.android.view.View[i2];
                    api.W4.o.j(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 3:
                    o0 = ((api.N4.a) self).c;
                    i0 = ((api.N4.W) o0).b();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = new api.android.view.View[i2];
                    api.W4.o.h(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 5:
                    o0 = ((api.N4.a) self).c;
                    i0 = ((api.N4.W) o0).a();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = new api.android.view.View[i2];
                    api.W4.o.f(arg1, o0, o3, i1, o3);
                case 7:
                    return;
            }
        }
    }

    /** H(Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)Le7/E; */
    public static Object H(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.N4.a$t.$allocate();
                    o1 = o7;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.N4.a$t) o1).$init(o2, o3, o4, o5, o6);
                    ((api.N4.k) o0).d(o7);
                    arg1 = api.e7.E.a;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** I(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1; */
    public static Object I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$u.$allocate();
        ((api.N4.a$u) o0).$init(arg1, arg2);
        return o0;
    }

    /** J(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$v.$allocate();
        ((api.N4.a$v) o0).$init(arg1, arg2);
        return o0;
    }

    /** K(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.N4.a$w.$allocate();
                    ((api.N4.a$w) o0).$init(arg2, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** L(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$x.$allocate();
        ((api.N4.a$x) o0).$init(arg1, arg2);
        return o0;
    }

    /** M(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2; */
    public static Object M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.N4.a$y.$allocate();
                    ((api.N4.a$y) o0).$init(arg2, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** N(Lkotlin/jvm/functions/Function1;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "setUpShadows";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N4.a) self).c;
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        return;
    }

    /** O(Ljava/util/List;)I */
    public static int O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.N4.a) self).P(arg1, o0);
                    block = 3; continue;
                case 2:
                    iA1 = -1;
                case 3:
                    return iA1;
            }
        }
    }

    /** P(Ljava/util/List;LN4/h;)I */
    public static int P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.h) arg2).d();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = ((api.N4.h) arg2).a();
                    iA2 = ((api.java.util.List) arg1).add(arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    i1 = api.f7.q.o(arg1);
                case 4:
                    return i1;
            }
        }
    }

    /** Q(Ljava/util/List;)I */
    public static int Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).g;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.N4.i) o0).n();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.N4.a) self).P(arg1, o0);
                    block = 4; continue;
                case 3:
                    iA1 = -1;
                case 4:
                    return iA1;
            }
        }
    }

    /** R(Lj3/a;)LQ4/a; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).g;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.N4.i) o0).p();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.N4.V) o0).b();
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.Q4.a.$allocate();
                    o2 = ((api.N4.a) self).b;
                    o3 = api.N4.a$z.$allocate();
                    ((api.N4.a$z) o3).$init(arg1);
                    ((api.Q4.a) o1).$init(o0, o2, o3);
                case 5:
                    return o1;
            }
        }
    }

    /** l(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.N4.a) self).s(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    o0 = "getBaseContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.N4.a) self).s(arg1);
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) o1).$init(o0);
                case 8:
                    return o1;
            }
        }
    }

    /** m(LC5/b;Lj3/a;)LO4/c; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.O4.f.b;
                    o1 = ((api.O4.f$a) o1).a();
                    o10 = ((api.O4.f) o1).a();
                    o1 = ((api.O4.f) o1).a();
                    o11 = api.N4.a$f.$allocate();
                    ((api.N4.a$f) o11).$init(o0);
                    o12 = api.O4.c.$allocate();
                    o13 = api.N4.a$b.$allocate();
                    ((api.N4.a$b) o13).$init(o0);
                    o14 = api.O4.g.$allocate();
                    o2 = ((api.N4.a) o0).i;
                    o5 = ((api.N4.F) o2).c();
                    o6 = ((api.N4.a) o0).j;
                    o7 = api.N4.a$c.$allocate();
                    ((api.N4.a$c) o7).$init(o0);
                    o2 = ((api.N4.a) o0).i;
                    i8 = ((api.N4.F) o2).f();
                    o2 = ((api.N4.a) o0).i;
                    i9 = ((api.N4.F) o2).d();
                    o4 = "Not in filtering";
                    o2 = o14;
                    o3 = o10;
                    ((api.O4.g) o2).$init(o3, o4, o5, o6, o7, i8, i9);
                    o15 = api.O4.g.$allocate();
                    o2 = ((api.N4.a) o0).i;
                    o2 = ((api.N4.e) o2).k();
                    o5 = ((api.N4.F$a) o2).a();
                    o2 = ((api.N4.a) o0).g;
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.N4.i) o2).k();
                case 2:
                    o6 = o2;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                    block = 2; continue;
                case 4:
                    o7 = api.N4.a$d.$allocate();
                    o2 = arg1;
                    o3 = arg2;
                    ((api.N4.a$d) o7).$init(o0, o11, o3, o2);
                    o2 = ((api.N4.a) o0).i;
                    o2 = ((api.N4.e) o2).k();
                    i8 = ((api.N4.F$a) o2).b();
                    o2 = ((api.N4.a) o0).i;
                    i9 = ((api.N4.F) o2).d();
                    o4 = "In filtering";
                    o2 = o15;
                    o3 = o1;
                    ((api.O4.g) o2).$init(o3, o4, o5, o6, o7, i8, i9);
                    o2 = new api.O4.g[] {(api.O4.g) o14, (api.O4.g) o15};
                    o2 = api.f7.q.p(o2);
                    o3 = api.N4.a$e.$allocate();
                    ((api.N4.a$e) o3).$init(o0, o10, o1);
                    ((api.O4.c) o12).$init(o13, o2, o3);
                    return o12;
            }
        }
    }

    /** n(LC5/b;)Lj3/a; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.a) self).g;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.N4.i) o0).p();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.N4.j) o0).e();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.j3.a.$allocate();
                    o4 = ((api.N4.V) o0).a();
                    o7 = api.N4.a$g.$allocate();
                    ((api.N4.a$g) o7).$init(arg1, o2);
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = o1;
                    ((api.j3.a) o3).$init(o4, i5, i6, o7, i8, o9);
                case 5:
                    return o1;
            }
        }
    }

    /** o()Lt7/a; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$h.$allocate();
        ((api.N4.a$h) o0).$init(self);
        return o0;
    }

    /** p(Lkotlin/jvm/functions/Function1;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N4.a) self).i;
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        return;
    }

    /** q(Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "setUpDividerHandler";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.N4.g.$allocate();
        ((api.N4.g) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.N4.a) self).e = o0;
        return;
    }

    /** r(Lkotlin/jvm/functions/Function1;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.N4.a) self).d = arg1;
        return;
    }

    /** s(Landroid/content/Context;)Landroidx/lifecycle/LifecycleOwner; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.fragment.app.FragmentActivity ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentActivity.class);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) o0).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragments();
                    o2 = "getFragments(...)";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    o0 = api.f7.q.y0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                case 2:
                    try {
                        i3 = (o0 instanceof api.androidx.navigation.fragment.NavHostFragment ? 1 : 0);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 3:
                    try {
                        arg1 = o0;
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.fragment.NavHostFragment.class);
                        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getChildFragmentManager();
                        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).getFragments();
                        api.kotlin.jvm.internal.p.f(arg1, o2);
                        arg1 = api.f7.q.y0(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getViewLifecycleOwner();
                        if (arg1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 6:
                    try {
                        o1 = arg1;
                        block = 14; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        o1 = o0;
                        block = 14; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.androidx.fragment.app.Fragment) o0).getViewLifecycleOwner();
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleOwner.class);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    block = 6; continue;
                case 12:
                    i0 = (arg1 instanceof api.androidx.appcompat.app.AppCompatActivity ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleOwner.class);
                case 14:
                    return o1;
            }
        }
    }

    /** t()Lt7/a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$i.$allocate();
        ((api.N4.a$i) o0).$init(self);
        return o0;
    }

    /** u(Landroidx/recyclerview/widget/RecyclerView;LN4/P;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.N4.a$j.$allocate();
        ((api.N4.a$j) o0).$init(arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView) arg1).setAccessibilityDelegateCompat(o0);
        return;
    }

    /** v(Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.N4.k.$allocate();
        o1 = ((api.N4.a) self).a;
        o1 = ((api.android.view.View) o1).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        ((api.N4.k) o0).$init(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.N4.a) self).f = o0;
        return;
    }

    /** w()LN4/Q; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C5.b.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.b) o0).$init(o2, i1, o2);
                    o1 = ((api.N4.a) self).n(o0);
                    o0 = ((api.N4.a) self).m(o0, o1);
                    ((api.O4.c) o0).f();
                    o3 = api.v3.d.a;
                    o4 = api.m3.N.class;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    o2 = ((api.v3.d) o3).f(o4, o2);
                    o2 = bridge.Runtime.cast(o2, api.m3.N.class);
                    o8 = ((api.m3.N) o2).a();
                    o2 = api.N4.P.$allocate();
                    o5 = ((api.N4.a) self).o();
                    o6 = ((api.N4.a) self).t();
                    o3 = ((api.N4.a) self).i;
                    i7 = ((api.N4.F) o3).a();
                    o3 = o2;
                    o4 = o0;
                    ((api.N4.P) o3).$init$2(o4, o5, o6, i7, o8);
                    o3 = ((api.N4.a) self).k(o2);
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager.class);
                    o5 = ((api.N4.a) self).i;
                    i5 = ((api.N4.F) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) o4).j(i5);
                    block = 4; continue;
                case 2:
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager.class);
                    o5 = ((api.N4.a) self).i;
                    i5 = ((api.N4.F) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) o4).h(i5);
                case 4:
                    o4 = ((api.N4.a) self).g;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = api.N4.a$k.$allocate();
                    ((api.N4.a$k) o5).$init(o0, o2);
                    ((api.N4.i) o4).j(o5);
                case 6:
                    o4 = api.N4.X.$allocate();
                    ((api.N4.X) o4).$init();
                    o5 = ((api.N4.a) self).a;
                    o5 = ((api.N4.a) self).l(o5);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a.class);
                    ((api.N4.a) self).E(o6, o1);
                    ((api.N4.a) self).D(o6, o0, o4);
                    o1 = ((api.N4.a) self).a;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setLayoutManager(o3);
                    o1 = ((api.N4.a) self).a;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setAdapter(o2);
                    o1 = ((api.N4.a) self).a;
                    ((api.N4.a) self).G(o1);
                    o1 = ((api.N4.a) self).a;
                    o3 = ((api.N4.P) o2).i();
                    ((api.N4.a) self).F(o1, o3);
                    o1 = ((api.N4.a) self).a;
                    ((api.N4.a) self).u(o1, o2);
                    o1 = ((api.N4.a) self).a;
                    o3 = ((api.N4.P) o2).i();
                    o6 = api.N4.a$l.$allocate();
                    ((api.N4.a$l) o6).$init(o4);
                    ((api.N4.a) self).H(o1, o3, o6, o5);
                    o1 = api.N4.Q.$allocate();
                    o3 = api.N4.a$m.$allocate();
                    ((api.N4.a$m) o3).$init(o0, o2);
                    ((api.N4.Q) o1).$init(o3);
                    return o1;
            }
        }
    }

    /** x(LN4/S;Lkotlin/jvm/functions/Function1;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "placeholderEntity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.N4.h.$allocate();
        ((api.N4.h) o0).$init(arg1);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
        ((api.N4.a) self).h = o0;
        return;
    }

    /** y(Landroid/widget/EditText;Lkotlin/jvm/functions/Function1;)V */
    public static void y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "searchView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "searchHandlerLambda";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.N4.i.$allocate();
        ((api.N4.i) o0).$init(arg1);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
        ((api.N4.a) self).g = o0;
        return;
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "searchInput";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "searchHandlerLambda";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.N4.a) self).y(arg1, arg2);
                    return;
            }
        }
    }
}
