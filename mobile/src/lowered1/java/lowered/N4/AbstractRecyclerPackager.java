package lowered.N4;

/** AbstractRecyclerPackager.kt (N4.a) */
public abstract class AbstractRecyclerPackager {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;
    /** Lm3/e; */
    public Object bus;
    /** LN4/W; */
    public Object shadows;
    /** Lkotlin/jvm/functions/Function1; */
    public Object getEntities;
    /** LN4/g; */
    public Object dividerHandler;
    /** LN4/k; */
    public Object swipeHandlersGroup;
    /** LN4/i; */
    public Object searchHandler;
    /** LN4/h; */
    public Object placeholder;
    /** LN4/e; */
    public Object customSettingsHandler;
    /** Lkotlin/jvm/functions/Function1; */
    public Object beforeStockSaving;

    /** k(LN4/P;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public abstract Object k(Object adapter);

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lm3/e;)V */
    public static void initialize(Object self, Object recycler, Object bus) throws Throwable {
        Object o0 = null;
        o0 = "recycler";
        api.kotlin.jvm.internal.Intrinsics.g(recycler, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N4.AbstractRecyclerPackager) self).recycler = recycler;
        ((api.N4.AbstractRecyclerPackager) self).bus = bus;
        recycler = api.N4.Shadows.$allocate();
        ((api.N4.Shadows) recycler).$init();
        ((api.N4.AbstractRecyclerPackager) self).shadows = recycler;
        recycler = api.N4.CustomSettingsHandler$e.$allocate();
        ((api.N4.CustomSettingsHandler$e) recycler).$init();
        ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler = recycler;
        return;
    }

    /** a(LN4/a;)LN4/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).customSettingsHandler;
        return arg1;
    }

    /** b(LN4/a;)LN4/g; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).dividerHandler;
        return arg1;
    }

    /** c(LN4/a;)Lkotlin/jvm/functions/Function1; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).getEntities;
        return arg1;
    }

    /** d(LN4/a;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).recycler;
        return arg1;
    }

    /** e(LN4/a;)LN4/i; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).searchHandler;
        return arg1;
    }

    /** f(LN4/a;LN4/f;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/b; */
    public static Object f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).A(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** g(LN4/a;LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j; */
    public static Object g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).B(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** h(LN4/a;LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k; */
    public static Object h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.N4.AbstractRecyclerPackager) arg1).C(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** i(LN4/a;Ljava/util/List;)I */
    public static int i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N4.AbstractRecyclerPackager) arg1).O(arg2);
        return iA0;
    }

    /** j(LN4/a;Ljava/util/List;)I */
    public static int j(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N4.AbstractRecyclerPackager) arg1).Q(arg2);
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
                    o0 = ((api.N4.SwipeHandlers$f) arg1).getCustomSwipeStrategy();
                    o1 = api.N4.AbstractRecyclerPackager$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.N4.SwipeHandlers$f) arg1).getAction();
                    o0 = ((api.N4.AbstractRecyclerPackager) self).J(arg3, o0);
                    o1 = ((api.N4.SwipeHandlers$f) arg1).getUndo();
                    o1 = ((api.N4.AbstractRecyclerPackager) self).K(arg3, o1);
                    o2 = ((api.N4.SwipeHandlers$f) arg1).getSwipeIf();
                    arg3 = ((api.N4.AbstractRecyclerPackager) self).I(arg3, o2);
                case 3:
                    o6 = arg3;
                    o4 = o0;
                    o5 = o1;
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = ((api.N4.SwipeHandlers$f) arg1).getAction();
                    o0 = ((api.N4.AbstractRecyclerPackager) self).L(arg3, o0);
                    o1 = ((api.N4.SwipeHandlers$f) arg1).getUndo();
                    o1 = ((api.N4.AbstractRecyclerPackager) self).M(arg3, o1);
                    o2 = ((api.N4.SwipeHandlers$f) arg1).getSwipeIf();
                    arg3 = ((api.N4.AbstractRecyclerPackager) self).I(arg3, o2);
                    block = 3; continue;
                case 6:
                    o2 = arg1;
                    o3 = arg2;
                    o7 = arg4;
                    arg1 = ((api.N4.SwipeHandlers$f) o2).k(o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** B(LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j; */
    public static Object B(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.N4.SwipeHandlers$l) arg1).p();
        o3 = ((api.N4.AbstractRecyclerPackager) self).J(arg3, o0);
        o0 = ((api.N4.SwipeHandlers$l) arg1).r();
        o4 = ((api.N4.AbstractRecyclerPackager) self).K(arg3, o0);
        o0 = ((api.N4.SwipeHandlers$l) arg1).q();
        o5 = ((api.N4.AbstractRecyclerPackager) self).I(arg3, o0);
        o1 = arg1;
        o2 = arg2;
        o6 = arg4;
        arg1 = ((api.N4.SwipeHandlers$l) o1).o(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** C(LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k; */
    public static Object C(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.N4.SwipeHandlers$m) arg1).p();
        o3 = ((api.N4.AbstractRecyclerPackager) self).L(arg3, o0);
        o0 = ((api.N4.SwipeHandlers$m) arg1).r();
        o4 = ((api.N4.AbstractRecyclerPackager) self).M(arg3, o0);
        o0 = ((api.N4.SwipeHandlers$m) arg1).q();
        o5 = ((api.N4.AbstractRecyclerPackager) self).I(arg3, o0);
        o1 = arg1;
        o2 = arg2;
        o6 = arg4;
        arg1 = ((api.N4.SwipeHandlers$m) o1).o(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;LO4/c;LN4/X;)V */
    public static void D(Object self, Object layoutManager, Object recyclerDataManager, Object snackBehaviorManager) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$n.$allocate();
        ((api.N4.AbstractRecyclerPackager$n) o0).$init(snackBehaviorManager);
        ((api.O4.RecyclerDataManager) recyclerDataManager).e(o0);
        recyclerDataManager = api.N4.AbstractRecyclerPackager$o.$allocate();
        ((api.N4.AbstractRecyclerPackager$o) recyclerDataManager).$init(snackBehaviorManager);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager) layoutManager).b(recyclerDataManager);
        return;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;Lj3/a;)V */
    public static void E(Object self, Object layoutManager, Object cacheBox) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cacheBox == null) { block = 4; continue; }
                case 1:
                    cacheBox = ((api.N4.AbstractRecyclerPackager) self).R(cacheBox);
                    if (cacheBox != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.N4.AbstractRecyclerPackager$p.$allocate();
                    ((api.N4.AbstractRecyclerPackager$p) o0).$init(cacheBox);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager) layoutManager).a(o0);
                    o0 = api.N4.AbstractRecyclerPackager$q.$allocate();
                    ((api.N4.AbstractRecyclerPackager$q) o0).$init(cacheBox);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager) layoutManager).b(o0);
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
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o2 = api.N4.AbstractRecyclerPackager$r.$allocate();
                    ((api.N4.AbstractRecyclerPackager$r) o2).$init(arg2);
                    arg2 = ((api.N4.AbstractRecyclerPackager) self).dividerHandler;
                    o0 = api.N4.b.class;
                    i3 = 0;
                    o3 = null;
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.N4.DividerHandlers$H) arg2).d();
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    arg2 = ((api.C5.OptionalHolder) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    o4 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
                    i4 = ((api.N4.CustomSettingsHandler$F) o4).a();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.f7.q.I0(arg2, o0);
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg2 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
                    iA2 = ((api.N4.CustomSettingsHandler$F) arg2).a();
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.f7.q.e(o0);
                    block = 10; continue;
                case 9:
                    arg2 = o3;
                case 10:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).dividerHandler;
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o0 = ((api.N4.DividerHandlers$H) o0).c();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o4 = o0;
                    block = 14; continue;
                case 13:
                    o4 = o3;
                case 14:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).dividerHandler;
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.N4.DividerHandlers$H) o0).a();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o5 = o0;
                    block = 18; continue;
                case 17:
                    o5 = o3;
                case 18:
                    o6 = api.N4.AbstractRecyclerPackager$s.$allocate();
                    ((api.N4.AbstractRecyclerPackager$s) o6).$init(self);
                    o7 = api.P4.StrategicDividerDecoration.$allocate();
                    o0 = o7;
                    o3 = arg2;
                    ((api.P4.StrategicDividerDecoration) o0).$init(o1, o2, o3, o4, o5, o6);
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
                    o0 = ((api.N4.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.N4.Shadows) o0).b();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.N4.Shadows) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = new api.android.view.View[i2];
                    api.W4.ShadowExtensions$o.j(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 3:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.N4.Shadows) o0).b();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = new api.android.view.View[i2];
                    api.W4.ShadowExtensions$o.h(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 5:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.N4.Shadows) o0).a();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = new api.android.view.View[i2];
                    api.W4.ShadowExtensions$o.f(arg1, o0, o3, i1, o3);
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
                    o0 = ((api.N4.AbstractRecyclerPackager) self).swipeHandlersGroup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.N4.AbstractRecyclerPackager$t.$allocate();
                    o1 = o7;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.N4.AbstractRecyclerPackager$t) o1).$init(o2, o3, o4, o5, o6);
                    ((api.N4.SwipeHandlerGroups$k) o0).d(o7);
                    arg1 = api.e7.Unit.a;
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
    public static Object I(Object self, Object assistant, Object swipeIf) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$u.$allocate();
        ((api.N4.AbstractRecyclerPackager$u) o0).$init(assistant, swipeIf);
        return o0;
    }

    /** J(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1; */
    public static Object J(Object self, Object assistant, Object action) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$v.$allocate();
        ((api.N4.AbstractRecyclerPackager$v) o0).$init(assistant, action);
        return o0;
    }

    /** K(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2; */
    public static Object K(Object self, Object assistant, Object undo) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (undo == null) { block = 2; continue; }
                case 1:
                    o0 = api.N4.AbstractRecyclerPackager$w.$allocate();
                    ((api.N4.AbstractRecyclerPackager$w) o0).$init(undo, assistant);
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
    public static Object L(Object self, Object assistant, Object action) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$x.$allocate();
        ((api.N4.AbstractRecyclerPackager$x) o0).$init(assistant, action);
        return o0;
    }

    /** M(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2; */
    public static Object M(Object self, Object assistant, Object undo) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (undo == null) { block = 2; continue; }
                case 1:
                    o0 = api.N4.AbstractRecyclerPackager$y.$allocate();
                    ((api.N4.AbstractRecyclerPackager$y) o0).$init(undo, assistant);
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
    public static void N(Object self, Object setUpShadows) throws Throwable {
        Object o0 = null;
        o0 = "setUpShadows";
        api.kotlin.jvm.internal.Intrinsics.g(setUpShadows, o0);
        o0 = ((api.N4.AbstractRecyclerPackager) self).shadows;
        ((api.kotlin.jvm.functions.Function1) setUpShadows).invoke(o0);
        return;
    }

    /** O(Ljava/util/List;)I */
    public static int O(Object self, Object entities) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).placeholder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.N4.AbstractRecyclerPackager) self).P(entities, o0);
                    block = 3; continue;
                case 2:
                    iA1 = -1;
                case 3:
                    return iA1;
            }
        }
    }

    /** P(Ljava/util/List;LN4/h;)I */
    public static int P(Object self, Object entities, Object handler) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.PlaceholderHandler$h) handler).d();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(entities);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    handler = ((api.N4.PlaceholderHandler$h) handler).a();
                    iA2 = ((api.java.util.List) entities).add(handler);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    i1 = api.f7.q.o(entities);
                case 4:
                    return i1;
            }
        }
    }

    /** Q(Ljava/util/List;)I */
    public static int Q(Object self, Object entities) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).searchHandler;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.N4.SearchHandlers$i) o0).n();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.N4.AbstractRecyclerPackager) self).P(entities, o0);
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
                    o0 = ((api.N4.AbstractRecyclerPackager) self).searchHandler;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.N4.SearchHandlers$i) o0).p();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.N4.SearchTransformHandlers$V) o0).b();
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.Q4.EventsBundle.$allocate();
                    o2 = ((api.N4.AbstractRecyclerPackager) self).bus;
                    o3 = api.N4.AbstractRecyclerPackager$z.$allocate();
                    ((api.N4.AbstractRecyclerPackager$z) o3).$init(arg1);
                    ((api.Q4.EventsBundle) o1).$init(o0, o2, o3);
                case 5:
                    return o1;
            }
        }
    }

    /** l(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager; */
    public static Object l(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    view = ((api.android.view.View) view).getContext();
                    i0 = (view instanceof api.android.content.ContextWrapper ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    view = bridge.Runtime.cast(view, api.android.content.ContextWrapper.class);
                    block = 3; continue;
                case 2:
                    view = o1;
                case 3:
                    if (view == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).s(view);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    view = ((api.android.content.ContextWrapper) view).getBaseContext();
                    o0 = "getBaseContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.N4.AbstractRecyclerPackager) self).s(view);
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
    public static Object m(Object self, Object entitiesToTransformHolder, Object transformCacheBox) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.O4.SpaceIdFactory.b;
                    o1 = ((api.O4.SpaceIdFactory$a) o1).a();
                    o10 = ((api.O4.SpaceIdFactory) o1).a();
                    o1 = ((api.O4.SpaceIdFactory) o1).a();
                    o11 = api.N4.AbstractRecyclerPackager$f.$allocate();
                    ((api.N4.AbstractRecyclerPackager$f) o11).$init(o0);
                    o12 = api.O4.RecyclerDataManager.$allocate();
                    o13 = api.N4.AbstractRecyclerPackager$b.$allocate();
                    ((api.N4.AbstractRecyclerPackager$b) o13).$init(o0);
                    o14 = api.O4.SpaceSettings.$allocate();
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    o5 = ((api.N4.CustomSettingsHandler$F) o2).c();
                    o6 = ((api.N4.AbstractRecyclerPackager) o0).beforeStockSaving;
                    o7 = api.N4.AbstractRecyclerPackager$c.$allocate();
                    ((api.N4.AbstractRecyclerPackager$c) o7).$init(o0);
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    i8 = ((api.N4.CustomSettingsHandler$F) o2).f();
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    i9 = ((api.N4.CustomSettingsHandler$F) o2).d();
                    o4 = "Not in filtering";
                    o2 = o14;
                    o3 = o10;
                    ((api.O4.SpaceSettings) o2).$init(o3, o4, o5, o6, o7, i8, i9);
                    o15 = api.O4.SpaceSettings.$allocate();
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    o2 = ((api.N4.CustomSettingsHandler$e) o2).k();
                    o5 = ((api.N4.CustomSettingsHandler$a) o2).a();
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).searchHandler;
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.N4.SearchHandlers$i) o2).k();
                case 2:
                    o6 = o2;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                    block = 2; continue;
                case 4:
                    o7 = api.N4.AbstractRecyclerPackager$d.$allocate();
                    o2 = entitiesToTransformHolder;
                    o3 = transformCacheBox;
                    ((api.N4.AbstractRecyclerPackager$d) o7).$init(o0, o11, o3, o2);
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    o2 = ((api.N4.CustomSettingsHandler$e) o2).k();
                    i8 = ((api.N4.CustomSettingsHandler$a) o2).b();
                    o2 = ((api.N4.AbstractRecyclerPackager) o0).customSettingsHandler;
                    i9 = ((api.N4.CustomSettingsHandler$F) o2).d();
                    o4 = "In filtering";
                    o2 = o15;
                    o3 = o1;
                    ((api.O4.SpaceSettings) o2).$init(o3, o4, o5, o6, o7, i8, i9);
                    o2 = new api.O4.SpaceSettings[] {(api.O4.SpaceSettings) o14, (api.O4.SpaceSettings) o15};
                    o2 = api.f7.q.p(o2);
                    o3 = api.N4.AbstractRecyclerPackager$e.$allocate();
                    ((api.N4.AbstractRecyclerPackager$e) o3).$init(o0, o10, o1);
                    ((api.O4.RecyclerDataManager) o12).$init(o13, o2, o3);
                    return o12;
            }
        }
    }

    /** n(LC5/b;)Lj3/a; */
    public static Object n(Object self, Object entitiesToTransformHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.AbstractRecyclerPackager) self).searchHandler;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.N4.SearchHandlers$i) o0).p();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.N4.SearchTransformHandlers$j) o0).e();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.j3.CacheBox.$allocate();
                    o4 = ((api.N4.SearchTransformHandlers$V) o0).a();
                    o7 = api.N4.AbstractRecyclerPackager$g.$allocate();
                    ((api.N4.AbstractRecyclerPackager$g) o7).$init(entitiesToTransformHolder, o2);
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = o1;
                    ((api.j3.CacheBox) o3).$init(o4, i5, i6, o7, i8, o9);
                case 5:
                    return o1;
            }
        }
    }

    /** o()Lt7/a; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$h.$allocate();
        ((api.N4.AbstractRecyclerPackager$h) o0).$init(self);
        return o0;
    }

    /** p(Lkotlin/jvm/functions/Function1;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        return;
    }

    /** q(Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object setUpDividerHandler) throws Throwable {
        Object o0 = null;
        o0 = "setUpDividerHandler";
        api.kotlin.jvm.internal.Intrinsics.g(setUpDividerHandler, o0);
        o0 = api.N4.DividerHandlers$g.$allocate();
        ((api.N4.DividerHandlers$g) o0).$init();
        ((api.kotlin.jvm.functions.Function1) setUpDividerHandler).invoke(o0);
        ((api.N4.AbstractRecyclerPackager) self).dividerHandler = o0;
        return;
    }

    /** r(Lkotlin/jvm/functions/Function1;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.N4.AbstractRecyclerPackager) self).getEntities = arg1;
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
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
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
                        api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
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
        o0 = api.N4.AbstractRecyclerPackager$i.$allocate();
        ((api.N4.AbstractRecyclerPackager$i) o0).$init(self);
        return o0;
    }

    /** u(Landroidx/recyclerview/widget/RecyclerView;LN4/P;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.N4.AbstractRecyclerPackager$j.$allocate();
        ((api.N4.AbstractRecyclerPackager$j) o0).$init(arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView) arg1).setAccessibilityDelegateCompat(o0);
        return;
    }

    /** v(Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.N4.SwipeHandlerGroups$k.$allocate();
        o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
        o1 = ((api.android.view.View) o1).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.N4.SwipeHandlerGroups$k) o0).$init(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.N4.AbstractRecyclerPackager) self).swipeHandlersGroup = o0;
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
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).n(o0);
                    o0 = ((api.N4.AbstractRecyclerPackager) self).m(o0, o1);
                    ((api.O4.RecyclerDataManager) o0).f();
                    o3 = api.v3.d.a;
                    o4 = api.m3.Threading.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o2 = ((api.v3.d) o3).f(o4, o2);
                    o2 = bridge.Runtime.cast(o2, api.m3.Threading.class);
                    o8 = ((api.m3.Threading) o2).getMain();
                    o2 = api.N4.RecyclerAdapter.$allocate();
                    o5 = ((api.N4.AbstractRecyclerPackager) self).o();
                    o6 = ((api.N4.AbstractRecyclerPackager) self).t();
                    o3 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
                    i7 = ((api.N4.CustomSettingsHandler$F) o3).a();
                    o3 = o2;
                    o4 = o0;
                    ((api.N4.RecyclerAdapter) o3).$init$2(o4, o5, o6, i7, o8);
                    o3 = ((api.N4.AbstractRecyclerPackager) self).k(o2);
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager.class);
                    o5 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
                    i5 = ((api.N4.CustomSettingsHandler$F) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) o4).setImmediateScrollOnFocus(i5);
                    block = 4; continue;
                case 2:
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager.class);
                    o5 = ((api.N4.AbstractRecyclerPackager) self).customSettingsHandler;
                    i5 = ((api.N4.CustomSettingsHandler$F) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) o4).setImmediateScrollOnFocus(i5);
                case 4:
                    o4 = ((api.N4.AbstractRecyclerPackager) self).searchHandler;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = api.N4.AbstractRecyclerPackager$k.$allocate();
                    ((api.N4.AbstractRecyclerPackager$k) o5).$init(o0, o2);
                    ((api.N4.SearchHandlers$i) o4).j(o5);
                case 6:
                    o4 = api.N4.SnackBehaviorManager.$allocate();
                    ((api.N4.SnackBehaviorManager) o4).$init();
                    o5 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    o5 = ((api.N4.AbstractRecyclerPackager) self).l(o5);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager.class);
                    ((api.N4.AbstractRecyclerPackager) self).E(o6, o1);
                    ((api.N4.AbstractRecyclerPackager) self).D(o6, o0, o4);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setLayoutManager(o3);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setAdapter(o2);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    ((api.N4.AbstractRecyclerPackager) self).G(o1);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    o3 = ((api.N4.RecyclerAdapter) o2).getAssistant();
                    ((api.N4.AbstractRecyclerPackager) self).F(o1, o3);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    ((api.N4.AbstractRecyclerPackager) self).u(o1, o2);
                    o1 = ((api.N4.AbstractRecyclerPackager) self).recycler;
                    o3 = ((api.N4.RecyclerAdapter) o2).getAssistant();
                    o6 = api.N4.AbstractRecyclerPackager$l.$allocate();
                    ((api.N4.AbstractRecyclerPackager$l) o6).$init(o4);
                    ((api.N4.AbstractRecyclerPackager) self).H(o1, o3, o6, o5);
                    o1 = api.N4.RecyclerAssistant.$allocate();
                    o3 = api.N4.AbstractRecyclerPackager$m.$allocate();
                    ((api.N4.AbstractRecyclerPackager$m) o3).$init(o0, o2);
                    ((api.N4.RecyclerAssistant) o1).$init(o3);
                    return o1;
            }
        }
    }

    /** x(LN4/S;Lkotlin/jvm/functions/Function1;)V */
    public static void x(Object self, Object placeholderEntity, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "placeholderEntity";
        api.kotlin.jvm.internal.Intrinsics.g(placeholderEntity, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.N4.PlaceholderHandler$h.$allocate();
        ((api.N4.PlaceholderHandler$h) o0).$init(placeholderEntity);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
        ((api.N4.AbstractRecyclerPackager) self).placeholder = o0;
        return;
    }

    /** y(Landroid/widget/EditText;Lkotlin/jvm/functions/Function1;)V */
    public static void y(Object self, Object searchView, Object searchHandlerLambda) throws Throwable {
        Object o0 = null;
        o0 = "searchView";
        api.kotlin.jvm.internal.Intrinsics.g(searchView, o0);
        o0 = "searchHandlerLambda";
        api.kotlin.jvm.internal.Intrinsics.g(searchHandlerLambda, o0);
        o0 = api.N4.SearchHandlers$i.$allocate();
        ((api.N4.SearchHandlers$i) o0).$init(searchView);
        ((api.kotlin.jvm.functions.Function1) searchHandlerLambda).invoke(o0);
        ((api.N4.AbstractRecyclerPackager) self).searchHandler = o0;
        return;
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V */
    public static void z(Object self, Object searchInput, Object searchHandlerLambda) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "searchInput";
                    api.kotlin.jvm.internal.Intrinsics.g(searchInput, o0);
                    o0 = "searchHandlerLambda";
                    api.kotlin.jvm.internal.Intrinsics.g(searchHandlerLambda, o0);
                    searchInput = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) searchInput).getEditTextView();
                    if (searchInput != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.N4.AbstractRecyclerPackager) self).y(searchInput, searchHandlerLambda);
                    return;
            }
        }
    }
}
