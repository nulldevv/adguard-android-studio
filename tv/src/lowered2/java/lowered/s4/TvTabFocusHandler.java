package lowered.s4;

/** TvTabFocusHandler.kt (s4.j) */
public final class TvTabFocusHandler {
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout; */
    public Object viewGroup;
    public boolean hasFocus;
    /** Landroid/view/View; */
    public Object selectedDestination;
    /** Ljava/util/ArrayList; */
    public Object destinationChangedListeners;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;)V */
    public static void initialize(Object self, Object viewGroup) throws Throwable {
        Object o0 = null;
        o0 = "viewGroup";
        api.kotlin.jvm.internal.Intrinsics.f(viewGroup, o0);
        ((api.java.lang.Object) self).$init();
        ((api.s4.TvTabFocusHandler) self).viewGroup = viewGroup;
        o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
        o0 = api.n6.q.o0(o0);
        o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
        ((api.s4.TvTabFocusHandler) self).selectedDestination = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.s4.TvTabFocusHandler) self).destinationChangedListeners = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout) viewGroup).setTabFocusHandler(self);
        ((api.s4.TvTabFocusHandler) self).f();
        return;
    }

    /** a(Ls4/j;Landroid/view/View;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        api.s4.TvTabFocusHandler.g(arg1, arg2, arg3);
        return;
    }

    /** g(Ls4/j;Landroid/view/View;Z)V */
    public static void g(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.s4.TvTabFocusHandler) arg1).hasFocus = arg3;
        ((api.s4.TvTabFocusHandler) arg1).setSelectedDestination(arg2);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function1;)V */
    public static void b(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = ((api.s4.TvTabFocusHandler) self).destinationChangedListeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** c()Z */
    public static int getHasFocus(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s4.TvTabFocusHandler) self).hasFocus;
        return i0;
    }

    /** d()Landroid/view/View; */
    public static Object getSelectedDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object getTabs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.TvTabFocusHandler) self).viewGroup;
        o0 = api.androidx.core.view.ViewGroupKt.getChildren(o0);
        o0 = api.U7.k.E(o0);
        return o0;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o1).setOnFocusChangeListener(o2);
                    o2 = api.s4.i.$allocate();
                    ((api.s4.i) o2).$init(self);
                    ((api.android.view.View) o1).setOnFocusChangeListener(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.s4.TvTabFocusHandler) self).setSelectedDestination(o0);
                case 5:
                    return;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    o1 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    o1 = api.n6.q.o0(o1);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.s4.TvTabFocusHandler) self).setSelectedDestination(o0);
                    o0 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).requestFocus();
                case 4:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** i(I)V */
    public static void i(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (index < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    i0 = ((api.java.util.List) o0).size();
                    if (index >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    oA1 = ((api.java.util.List) o0).get(index);
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    ((api.s4.TvTabFocusHandler) self).setSelectedDestination(oA1);
                    oA1 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) oA1).requestFocus();
                case 4:
                    return;
                case 5:
                    ((api.s4.TvTabFocusHandler) self).h();
                    return;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int destinationId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s4.TvTabFocusHandler) self).getTabs();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i2 = ((api.android.view.View) o2).getId();
                    if (i2 != destinationId) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.s4.TvTabFocusHandler) self).setSelectedDestination(o1);
                    oA1 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) oA1).requestFocus();
                case 9:
                    return;
            }
        }
    }

    /** k(Z)V */
    public static void setHasFocus(Object self, int arg1) throws Throwable {
        ((api.s4.TvTabFocusHandler) self).hasFocus = arg1;
        return;
    }

    /** l(Landroid/view/View;)V */
    public static void setSelectedDestination(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.view.View) arg1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    o2 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.view.View) o2).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 6; continue;
                case 5:
                    o2 = o0;
                case 6:
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 13; continue; }
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.android.view.View) arg1).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                case 9:
                    if (o0 == null) { block = 13; continue; }
                case 10:
                    o0 = ((api.s4.TvTabFocusHandler) self).destinationChangedListeners;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                    i2 = ((api.android.view.View) arg1).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    block = 11; continue;
                case 13:
                    o0 = ((api.s4.TvTabFocusHandler) self).selectedDestination;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setSelected(i1);
                case 16:
                    ((api.s4.TvTabFocusHandler) self).selectedDestination = arg1;
                    if (arg1 != null) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = 1;
                    ((api.android.view.View) arg1).setSelected(i0);
                case 19:
                    return;
            }
        }
    }
}
