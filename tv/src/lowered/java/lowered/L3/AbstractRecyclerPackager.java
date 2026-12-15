package lowered.L3;

/** AbstractRecyclerPackager.kt (L3.a) */
public abstract class AbstractRecyclerPackager {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;
    /** Lp2/e; */
    public Object bus;
    /** LL3/s; */
    public Object shadows;
    /** Lkotlin/jvm/functions/Function1; */
    public Object getEntities;
    /** LL3/f; */
    public Object dividerHandler;
    /** LL3/e; */
    public Object customSettingsHandler;
    /** Lkotlin/jvm/functions/Function1; */
    public Object beforeStockSaving;

    /** g(LL3/n;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public abstract Object g(Object adapter);

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lp2/e;)V */
    public static void initialize(Object self, Object recycler, Object bus) throws Throwable {
        Object o0 = null;
        o0 = "recycler";
        api.kotlin.jvm.internal.Intrinsics.f(recycler, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L3.AbstractRecyclerPackager) self).recycler = recycler;
        ((api.L3.AbstractRecyclerPackager) self).bus = bus;
        recycler = api.L3.Shadows.$allocate();
        ((api.L3.Shadows) recycler).$init();
        ((api.L3.AbstractRecyclerPackager) self).shadows = recycler;
        recycler = api.L3.CustomSettingsHandler$e.$allocate();
        ((api.L3.CustomSettingsHandler$e) recycler).$init();
        ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler = recycler;
        return;
    }

    /** a(LL3/a;)LL3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.L3.AbstractRecyclerPackager) arg1).customSettingsHandler;
        return arg1;
    }

    /** b(LL3/a;)LL3/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L3.AbstractRecyclerPackager) arg1).dividerHandler;
        return arg1;
    }

    /** c(LL3/a;)Lkotlin/jvm/functions/Function1; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.L3.AbstractRecyclerPackager) arg1).getEntities;
        return arg1;
    }

    /** d(LL3/a;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L3.AbstractRecyclerPackager) arg1).recycler;
        return arg1;
    }

    /** e(LL3/a;)LL3/g; */
    public static Object e(Object arg1) throws Throwable {
        int iA0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        iA0 = 0;
        arg1 = null;
        return arg1;
    }

    /** f(LL3/a;Ljava/util/List;)I */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.L3.AbstractRecyclerPackager) arg1).y(arg2);
        return iA0;
    }

    /** h(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager; */
    public static Object h(Object self, Object view) throws Throwable {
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
                    o0 = ((api.L3.AbstractRecyclerPackager) self).o(view);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    view = ((api.android.content.ContextWrapper) view).getBaseContext();
                    o0 = "getBaseContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(view, o0);
                    o0 = ((api.L3.AbstractRecyclerPackager) self).o(view);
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

    /** i(Ly4/b;Lm2/a;)LM3/c; */
    public static Object i(Object self, Object entitiesToTransformHolder, Object transformCacheBox) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i6 = 0, i8 = 0, i9 = 0;
        o0 = self;
        o1 = api.M3.SpaceIdFactory.b;
        o1 = ((api.M3.SpaceIdFactory$a) o1).a();
        o10 = ((api.M3.SpaceIdFactory) o1).a();
        o1 = ((api.M3.SpaceIdFactory) o1).a();
        o11 = api.L3.AbstractRecyclerPackager$e.$allocate();
        ((api.L3.AbstractRecyclerPackager$e) o11).$init(o0);
        o12 = api.M3.RecyclerDataManager.$allocate();
        o13 = api.L3.AbstractRecyclerPackager$a.$allocate();
        ((api.L3.AbstractRecyclerPackager$a) o13).$init(o0);
        o14 = api.M3.SpaceSettings.$allocate();
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        o5 = ((api.L3.CustomSettingsHandler$i) o2).c();
        o6 = ((api.L3.AbstractRecyclerPackager) o0).beforeStockSaving;
        o7 = api.L3.AbstractRecyclerPackager$b.$allocate();
        ((api.L3.AbstractRecyclerPackager$b) o7).$init(o0);
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        i8 = ((api.L3.CustomSettingsHandler$i) o2).f();
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        i9 = ((api.L3.CustomSettingsHandler$i) o2).d();
        o4 = "Not in filtering";
        o2 = o14;
        o3 = o10;
        ((api.M3.SpaceSettings) o2).$init(o3, o4, o5, o6, o7, i8, i9);
        o15 = api.M3.SpaceSettings.$allocate();
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        o2 = ((api.L3.CustomSettingsHandler$e) o2).h();
        o5 = ((api.L3.CustomSettingsHandler$a) o2).a();
        o7 = api.L3.AbstractRecyclerPackager$c.$allocate();
        o2 = entitiesToTransformHolder;
        o3 = transformCacheBox;
        ((api.L3.AbstractRecyclerPackager$c) o7).$init(o0, o11, o3, o2);
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        o2 = ((api.L3.CustomSettingsHandler$e) o2).h();
        i8 = ((api.L3.CustomSettingsHandler$a) o2).b();
        o2 = ((api.L3.AbstractRecyclerPackager) o0).customSettingsHandler;
        i9 = ((api.L3.CustomSettingsHandler$i) o2).d();
        o4 = "In filtering";
        i6 = 0;
        o6 = null;
        o2 = o15;
        o3 = o1;
        ((api.M3.SpaceSettings) o2).$init(o3, o4, o5, o6, o7, i8, i9);
        o2 = new api.M3.SpaceSettings[] {(api.M3.SpaceSettings) o14, (api.M3.SpaceSettings) o15};
        o2 = api.n6.q.p(o2);
        o3 = api.L3.AbstractRecyclerPackager$d.$allocate();
        ((api.L3.AbstractRecyclerPackager$d) o3).$init(o0, o10, o1);
        ((api.M3.RecyclerDataManager) o12).$init(o13, o2, o3);
        return o12;
    }

    /** j(Ly4/b;)Lm2/a; */
    public static Object j(Object self, Object entitiesToTransformHolder) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        entitiesToTransformHolder = null;
        return entitiesToTransformHolder;
    }

    /** k()LB6/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.L3.AbstractRecyclerPackager$f.$allocate();
        ((api.L3.AbstractRecyclerPackager$f) o0).$init(self);
        return o0;
    }

    /** l(Lkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        return;
    }

    /** m(Lkotlin/jvm/functions/Function1;)V */
    public static void m(Object self, Object setUpDividerHandler) throws Throwable {
        Object o0 = null;
        o0 = "setUpDividerHandler";
        api.kotlin.jvm.internal.Intrinsics.f(setUpDividerHandler, o0);
        o0 = api.L3.DividerHandlers$f.$allocate();
        ((api.L3.DividerHandlers$f) o0).$init();
        ((api.kotlin.jvm.functions.Function1) setUpDividerHandler).invoke(o0);
        ((api.L3.AbstractRecyclerPackager) self).dividerHandler = o0;
        return;
    }

    /** n(Lkotlin/jvm/functions/Function1;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.L3.AbstractRecyclerPackager) self).getEntities = arg1;
        return;
    }

    /** o(Landroid/content/Context;)Landroidx/lifecycle/LifecycleOwner; */
    public static Object o(Object self, Object arg1) throws Throwable {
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
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = api.n6.q.z0(o0);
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
                        api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                        arg1 = api.n6.q.z0(arg1);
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

    /** p()LB6/a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.L3.AbstractRecyclerPackager$g.$allocate();
        ((api.L3.AbstractRecyclerPackager$g) o0).$init(self);
        return o0;
    }

    /** q(Landroidx/recyclerview/widget/RecyclerView;LL3/n;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.L3.AbstractRecyclerPackager$h.$allocate();
        ((api.L3.AbstractRecyclerPackager$h) o0).$init(arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView) arg1).setAccessibilityDelegateCompat(o0);
        return;
    }

    /** r()LL3/o; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y4.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.y4.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).j(o0);
                    o0 = ((api.L3.AbstractRecyclerPackager) self).i(o0, o1);
                    ((api.M3.RecyclerDataManager) o0).c();
                    o3 = api.y2.d.a;
                    o4 = api.p2.Threading.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o2 = ((api.y2.d) o3).f(o4, o2);
                    o2 = bridge.Runtime.cast(o2, api.p2.Threading.class);
                    o8 = ((api.p2.Threading) o2).getMain();
                    o2 = api.L3.RecyclerAdapter.$allocate();
                    o5 = ((api.L3.AbstractRecyclerPackager) self).k();
                    o6 = ((api.L3.AbstractRecyclerPackager) self).p();
                    o3 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
                    i7 = ((api.L3.CustomSettingsHandler$i) o3).a();
                    o3 = o2;
                    o4 = o0;
                    ((api.L3.RecyclerAdapter) o3).$init(o4, o5, o6, i7, o8);
                    o3 = ((api.L3.AbstractRecyclerPackager) self).g(o2);
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager.class);
                    o5 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
                    i5 = ((api.L3.CustomSettingsHandler$i) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) o4).setImmediateScrollOnFocus(i5);
                    block = 4; continue;
                case 2:
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager.class);
                    o5 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
                    i5 = ((api.L3.CustomSettingsHandler$i) o5).b();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) o4).setImmediateScrollOnFocus(i5);
                case 4:
                    o4 = api.L3.SnackBehaviorManager.$allocate();
                    ((api.L3.SnackBehaviorManager) o4).$init();
                    o5 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    o5 = ((api.L3.AbstractRecyclerPackager) self).h(o5);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager.class);
                    ((api.L3.AbstractRecyclerPackager) self).t(o6, o1);
                    ((api.L3.AbstractRecyclerPackager) self).s(o6, o0, o4);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setLayoutManager(o3);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setAdapter(o2);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    ((api.L3.AbstractRecyclerPackager) self).v(o1);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    o3 = ((api.L3.RecyclerAdapter) o2).getAssistant();
                    ((api.L3.AbstractRecyclerPackager) self).u(o1, o3);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    ((api.L3.AbstractRecyclerPackager) self).q(o1, o2);
                    o1 = ((api.L3.AbstractRecyclerPackager) self).recycler;
                    o3 = ((api.L3.RecyclerAdapter) o2).getAssistant();
                    o6 = api.L3.AbstractRecyclerPackager$i.$allocate();
                    ((api.L3.AbstractRecyclerPackager$i) o6).$init(o4);
                    ((api.L3.AbstractRecyclerPackager) self).w(o1, o3, o6, o5);
                    o1 = api.L3.RecyclerAssistant.$allocate();
                    o3 = api.L3.AbstractRecyclerPackager$j.$allocate();
                    ((api.L3.AbstractRecyclerPackager$j) o3).$init(o0, o2);
                    ((api.L3.RecyclerAssistant) o1).$init(o3);
                    return o1;
            }
        }
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;LM3/c;LL3/t;)V */
    public static void s(Object self, Object layoutManager, Object recyclerDataManager, Object snackBehaviorManager) throws Throwable {
        Object o0 = null;
        o0 = api.L3.AbstractRecyclerPackager$k.$allocate();
        ((api.L3.AbstractRecyclerPackager$k) o0).$init(snackBehaviorManager);
        ((api.M3.RecyclerDataManager) recyclerDataManager).b(o0);
        recyclerDataManager = api.L3.AbstractRecyclerPackager$l.$allocate();
        ((api.L3.AbstractRecyclerPackager$l) recyclerDataManager).$init(snackBehaviorManager);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager) layoutManager).b(recyclerDataManager);
        return;
    }

    /** t(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;Lm2/a;)V */
    public static void t(Object self, Object layoutManager, Object cacheBox) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cacheBox == null) { block = 2; continue; }
                case 1:
                    ((api.L3.AbstractRecyclerPackager) self).z(cacheBox);
                case 2:
                    return;
            }
        }
    }

    /** u(Landroidx/recyclerview/widget/RecyclerView;LL3/n$d;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    o2 = api.L3.AbstractRecyclerPackager$o.$allocate();
                    ((api.L3.AbstractRecyclerPackager$o) o2).$init(arg2);
                    arg2 = ((api.L3.AbstractRecyclerPackager) self).dividerHandler;
                    o0 = api.L3.b.class;
                    i3 = 0;
                    o3 = null;
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.L3.DividerHandlers$j) arg2).d();
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    arg2 = ((api.y4.OptionalHolder) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    o4 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
                    i4 = ((api.L3.CustomSettingsHandler$i) o4).a();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.n6.q.I0(arg2, o0);
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg2 = ((api.L3.AbstractRecyclerPackager) self).customSettingsHandler;
                    iA2 = ((api.L3.CustomSettingsHandler$i) arg2).a();
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.n6.q.e(o0);
                    block = 10; continue;
                case 9:
                    arg2 = o3;
                case 10:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).dividerHandler;
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o0 = ((api.L3.DividerHandlers$j) o0).c();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o4 = o0;
                    block = 14; continue;
                case 13:
                    o4 = o3;
                case 14:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).dividerHandler;
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.L3.DividerHandlers$j) o0).a();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o5 = o0;
                    block = 18; continue;
                case 17:
                    o5 = o3;
                case 18:
                    o6 = api.L3.AbstractRecyclerPackager$p.$allocate();
                    ((api.L3.AbstractRecyclerPackager$p) o6).$init(self);
                    o7 = api.N3.StrategicDividerDecoration.$allocate();
                    o0 = o7;
                    o3 = arg2;
                    ((api.N3.StrategicDividerDecoration) o0).$init(o1, o2, o3, o4, o5, o6);
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addItemDecoration(o7);
                    return;
            }
        }
    }

    /** v(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.L3.Shadows) o0).b();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.L3.Shadows) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = new api.android.view.View[i2];
                    api.T3.ShadowExtensions$n.j(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 3:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.L3.Shadows) o0).b();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = new api.android.view.View[i2];
                    api.T3.ShadowExtensions$n.h(arg1, o0, o3, i1, o3);
                    block = 7; continue;
                case 5:
                    o0 = ((api.L3.AbstractRecyclerPackager) self).shadows;
                    i0 = ((api.L3.Shadows) o0).a();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = new api.android.view.View[i2];
                    api.T3.ShadowExtensions$n.f(arg1, o0, o3, i1, o3);
                case 7:
                    return;
            }
        }
    }

    /** w(Landroidx/recyclerview/widget/RecyclerView;LL3/n$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)Lm6/E; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** x(Lkotlin/jvm/functions/Function1;)V */
    public static void x(Object self, Object setUpShadows) throws Throwable {
        Object o0 = null;
        o0 = "setUpShadows";
        api.kotlin.jvm.internal.Intrinsics.f(setUpShadows, o0);
        o0 = ((api.L3.AbstractRecyclerPackager) self).shadows;
        ((api.kotlin.jvm.functions.Function1) setUpShadows).invoke(o0);
        return;
    }

    /** y(Ljava/util/List;)I */
    public static int y(Object self, Object entities) throws Throwable {
        int iA1 = 0;
        iA1 = -1;
        return iA1;
    }

    /** z(Lm2/a;)LO3/a; */
    public static Object z(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
