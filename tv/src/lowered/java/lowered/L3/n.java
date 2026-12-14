package lowered.L3;

/** L3.n */
public final class n {
    /** LL3/n$c; */
    public static Object k;
    /** LF2/a; */
    public static Object l;
    /** LM3/c; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** LB6/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** LL3/n$e; */
    public Object e;
    /** LL3/n$c$a; */
    public Object f;
    public boolean g;
    /** LL3/n$d; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;
    /** LL3/b; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.L3.n$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L3.n$c) o0).$init(o1);
        api.L3.n.k = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.L3.n.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.L3.n.l = o0;
        return;
    }

    /** <init>(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L3.n.k;
                    o1 = api.L3.n$c.a(o0);
                    ((api.androidx.recyclerview.widget.ListAdapter) self).$init(o1);
                    ((api.L3.n) self).a = arg1;
                    ((api.L3.n) self).b = arg2;
                    ((api.L3.n) self).c = arg3;
                    ((api.L3.n) self).d = arg5;
                    arg2 = api.L3.n$e.$allocate();
                    ((api.L3.n$e) arg2).$init(self);
                    ((api.L3.n) self).e = arg2;
                    arg2 = api.L3.n$c.a(o0);
                    ((api.L3.n) self).f = arg2;
                    ((api.L3.n) self).g = arg4;
                    arg2 = api.L3.n$d.$allocate();
                    ((api.L3.n$d) arg2).$init(self);
                    ((api.L3.n) self).h = arg2;
                    arg2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg2).$init();
                    ((api.L3.n) self).i = arg2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.L3.b.$allocate();
                    ((api.L3.b) arg2).$init();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.L3.n) self).j = arg2;
                    arg1 = ((api.M3.c) arg1).e();
                    ((api.L3.n) self).submitList(arg1);
                    return;
            }
        }
    }

    /** <init>(LM3/c;LB6/a;LB6/a;ZLp2/K;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o0 = "recyclerDataManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "updateDividers";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "getViewHoldersToRebind";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "main";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o6 = api.L3.n$a.$allocate();
        ((api.L3.n$a) o6).$init(arg5);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        ((api.L3.n) o1).$init$2(o2, o3, o4, i5, o6);
        return;
    }

    /** a(LL3/n;)V */
    public static void a(Object arg1) throws Throwable {
        api.L3.n.p(arg1);
        return;
    }

    /** b(LL3/n;)LL3/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L3.n) arg1).j;
        return arg1;
    }

    /** c()LL3/n$c; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.L3.n.k;
        return o0;
    }

    /** d(LL3/n;)LM3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L3.n) arg1).a;
        return arg1;
    }

    /** p(LL3/n;)V */
    public static void p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.L3.n.l;
                case 1:
                    try {
                        o1 = ((api.L3.n) arg1).b;
                        ((api.B6.a) o1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "The error occurred while updating dividers";
                    ((api.F2.n) o0).error(o2, o1);
                case 4:
                    o0 = api.L3.n.l;
                case 5:
                    try {
                        ((api.L3.n) arg1).m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o1 = "The error occurred while rebinding view holders ";
                    ((api.F2.n) o0).error(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** e(Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.L3.n) self).j;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.n6.q.b1(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.L3.n) self).j;
                    ((api.java.util.List) arg1).add(i0, o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** f(LL3/v;LL3/p;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L3.v) arg1).b();
        ((api.y4.c) o0).b(arg2);
        arg2 = ((api.L3.p) arg2).c();
        o0 = ((api.L3.v) arg1).a();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = "itemView";
        api.kotlin.jvm.internal.p.e(arg1, o1);
        o1 = ((api.L3.n) self).h;
        ((api.B6.o) arg2).invoke(o0, arg1, o1);
        return;
    }

    /** g()LL3/n$d; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.n) self).h;
        return o0;
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    oA1 = api.n6.q.p0(o0, arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.L3.p.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.L3.n) self).n(oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L3.n) self).g;
        return i0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L3.p.class);
                    i3 = ((api.L3.p) o3).f();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o1).size();
                    return i0;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = ((api.L3.n) self).i;
        o1 = ((api.java.util.HashMap) o0).keySet();
        o0 = "<get-keys>(...)";
        api.kotlin.jvm.internal.p.e(o1, o0);
        o7 = api.L3.n$j.e;
        i8 = 31;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return o0;
    }

    /** k(LL3/v;I)V */
    public static void k(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = api.n6.q.p0(o0, arg2);
                    o0 = bridge.Runtime.cast(o0, api.L3.p.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.L3.n.l;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The recycler entity not found by position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.a) arg1).warn(oA2);
                    return;
                case 2:
                    ((api.L3.n) self).f(arg1, o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = api.L3.n$f.$allocate();
                    ((api.L3.n$f) o1).$init(o0, self, arg1);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA2, o1);
                    return;
            }
        }
    }

    /** l(Landroid/view/ViewGroup;I)LL3/v; */
    public static Object l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.L3.n) self).i;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.L3.v.$allocate();
                    ((api.L3.v) o0).$init(arg1, arg2);
                    return o0;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = ((api.L3.n) self).j();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Entity type not found by its ID ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA2 = ", current type IDs: ";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L3.n) self).c;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.U7.h.class);
                    o1 = api.L3.n$g.e;
                    o0 = api.U7.k.z(o0, o1);
                    o1 = api.L3.n$h.$allocate();
                    ((api.L3.n$h) o1).$init(self);
                    o0 = api.U7.k.p(o0, o1);
                    o1 = api.L3.n$i.e;
                    o0 = api.U7.k.p(o0, o1);
                    o0 = ((api.U7.h) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.L3.v.class);
                    o2 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o3 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.e(o2, o3);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                    o2 = api.n6.q.p0(o2, i3);
                    o2 = bridge.Runtime.cast(o2, api.L3.p.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.L3.v) o1).b();
                    o3 = ((api.y4.c) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.L3.p.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (o3 == o2) { block = 1; continue; }
                case 7:
                    o4 = ((api.L3.n) self).f;
                    i3 = ((api.L3.n$c$a) o4).a(o3, o2);
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    ((api.L3.n) self).f(o1, o2);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** n(LL3/p;)I */
    public static int n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.L3.n) self).i;
        iA1 = ((api.L3.p) arg1).e();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Map) o2).put(o1, arg1);
        return i0;
    }

    /** o(Ljava/util/List;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "entities";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.L3.m.$allocate();
        ((api.L3.m) o0).$init(self);
        ((api.L3.n) self).submitList(arg1, o0);
        return;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.v.class);
        ((api.L3.n) self).k(arg1, arg2);
        return;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.L3.n) self).l(arg1, arg2);
        return arg1;
    }

    /** onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V */
    public static void onCurrentListChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "previousList";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "currentList";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$onCurrentListChanged(arg1, arg2);
        return;
    }

    /** submitList(Ljava/util/List;)V */
    public static void submitList(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L3.n) self).e(arg1);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(arg1);
        return;
    }

    /** submitList(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void submitList$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L3.n) self).e(arg1);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(arg1, arg2);
        return;
    }
}
