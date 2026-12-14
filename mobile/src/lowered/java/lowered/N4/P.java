package lowered.N4;

/** N4.P */
public final class P {
    /** LN4/P$c; */
    public static Object k;
    /** LC3/a; */
    public static Object l;
    /** LO4/c; */
    public Object a;
    /** Lt7/a; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** LN4/P$e; */
    public Object e;
    /** LN4/P$c$a; */
    public Object f;
    public boolean g;
    /** LN4/P$d; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;
    /** LN4/b; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N4.P$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N4.P$c) o0).$init(o1);
        api.N4.P.k = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.N4.P.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.N4.P.l = o0;
        return;
    }

    /** <init>(LO4/c;Lt7/a;Lt7/a;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N4.P.k;
                    o1 = api.N4.P$c.a(o0);
                    ((api.androidx.recyclerview.widget.ListAdapter) self).$init(o1);
                    ((api.N4.P) self).a = arg1;
                    ((api.N4.P) self).b = arg2;
                    ((api.N4.P) self).c = arg3;
                    ((api.N4.P) self).d = arg5;
                    arg2 = api.N4.P$e.$allocate();
                    ((api.N4.P$e) arg2).$init(self);
                    ((api.N4.P) self).e = arg2;
                    arg2 = api.N4.P$c.a(o0);
                    ((api.N4.P) self).f = arg2;
                    ((api.N4.P) self).g = arg4;
                    arg2 = api.N4.P$d.$allocate();
                    ((api.N4.P$d) arg2).$init(self);
                    ((api.N4.P) self).h = arg2;
                    arg2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg2).$init();
                    ((api.N4.P) self).i = arg2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.N4.b.$allocate();
                    ((api.N4.b) arg2).$init();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.N4.P) self).j = arg2;
                    arg1 = ((api.O4.c) arg1).h();
                    ((api.N4.P) self).submitList(arg1);
                    return;
            }
        }
    }

    /** <init>(LO4/c;Lt7/a;Lt7/a;ZLm3/L;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o0 = "recyclerDataManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "updateDividers";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "getViewHoldersToRebind";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "main";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o6 = api.N4.P$a.$allocate();
        ((api.N4.P$a) o6).$init(arg5);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        ((api.N4.P) o1).$init(o2, o3, o4, i5, o6);
        return;
    }

    /** a(LN4/P;)V */
    public static void a(Object arg1) throws Throwable {
        api.N4.P.r(arg1);
        return;
    }

    /** b(LN4/P;)LN4/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.N4.P) arg1).j;
        return arg1;
    }

    /** c()LN4/P$c; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.N4.P.k;
        return o0;
    }

    /** d(LN4/P;)LO4/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N4.P) arg1).a;
        return arg1;
    }

    /** e(LN4/P;)Lkotlin/jvm/functions/Function1; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N4.P) arg1).d;
        return arg1;
    }

    /** r(LN4/P;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.N4.P.l;
                case 1:
                    try {
                        o1 = ((api.N4.P) arg1).b;
                        ((api.t7.a) o1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "The error occurred while updating dividers";
                    ((api.C3.n) o0).error(o2, o1);
                case 4:
                    o0 = api.N4.P.l;
                case 5:
                    try {
                        ((api.N4.P) arg1).o();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o1 = "The error occurred while rebinding view holders ";
                    ((api.C3.n) o0).error(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** f(Ljava/util/List;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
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
                    o0 = ((api.N4.P) self).j;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.f7.q.b1(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.N4.P) self).j;
                    ((api.java.util.List) arg1).add(i0, o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** g(LN4/e0;LN4/S;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N4.e0) arg1).c();
        ((api.C5.c) o0).b(arg2);
        arg2 = ((api.N4.S) arg2).e();
        o0 = ((api.N4.e0) arg1).b();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = "itemView";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        o1 = ((api.N4.P) self).h;
        ((api.t7.o) arg2).invoke(o0, arg1, o1);
        return;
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
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    oA1 = api.f7.q.o0(o0, arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.N4.S.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.N4.P) self).p(oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.N4.P.l;
        o1 = api.N4.P$f.$allocate();
        ((api.N4.P$f) o1).$init(arg1);
        ((api.C3.a) o0).o(o1);
        o0 = ((api.N4.P) self).e;
        ((api.android.widget.Filter) o0).filter(arg1);
        return;
    }

    /** i()LN4/P$d; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.P) self).h;
        return o0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N4.P) self).g;
        return i0;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.N4.S.class);
                    i3 = ((api.N4.S) o3).h();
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

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = ((api.N4.P) self).i;
        o1 = ((api.java.util.HashMap) o0).keySet();
        o0 = "<get-keys>(...)";
        api.kotlin.jvm.internal.p.f(o1, o0);
        o7 = api.N4.P$k.e;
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
        o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return o0;
    }

    /** m(LN4/e0;I)V */
    public static void m(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = api.f7.q.o0(o0, arg2);
                    o0 = bridge.Runtime.cast(o0, api.N4.S.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.N4.P.l;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The recycler entity not found by position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.a) arg1).warn(oA2);
                    return;
                case 2:
                    ((api.N4.P) self).g(arg1, o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = api.N4.P$g.$allocate();
                    ((api.N4.P$g) o1).$init(o0, self, arg1);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA2, o1);
                    return;
            }
        }
    }

    /** n(Landroid/view/ViewGroup;I)LN4/e0; */
    public static Object n(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.N4.P) self).i;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.N4.e0.$allocate();
                    ((api.N4.e0) o0).$init(arg1, arg2);
                    return o0;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = ((api.N4.P) self).l();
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

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.P) self).c;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.M8.h.class);
                    o1 = api.N4.P$h.e;
                    o0 = api.M8.k.z(o0, o1);
                    o1 = api.N4.P$i.$allocate();
                    ((api.N4.P$i) o1).$init(self);
                    o0 = api.M8.k.p(o0, o1);
                    o1 = api.N4.P$j.e;
                    o0 = api.M8.k.p(o0, o1);
                    o0 = ((api.M8.h) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N4.e0.class);
                    o2 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o3 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                    o2 = api.f7.q.o0(o2, i3);
                    o2 = bridge.Runtime.cast(o2, api.N4.S.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.N4.e0) o1).c();
                    o3 = ((api.C5.c) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.N4.S.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (o3 == o2) { block = 1; continue; }
                case 7:
                    o4 = ((api.N4.P) self).f;
                    i3 = ((api.N4.P$c$a) o4).a(o3, o2);
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    ((api.N4.P) self).g(o1, o2);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.e0.class);
        ((api.N4.P) self).m(arg1, arg2);
        return;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.N4.P) self).n(arg1, arg2);
        return arg1;
    }

    /** onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V */
    public static void onCurrentListChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "previousList";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "currentList";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$onCurrentListChanged(arg1, arg2);
        return;
    }

    /** p(LN4/S;)I */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.N4.P) self).i;
        iA1 = ((api.N4.S) arg1).g();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Map) o2).put(o1, arg1);
        return i0;
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "entities";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.N4.O.$allocate();
        ((api.N4.O) o0).$init(self);
        ((api.N4.P) self).submitList(arg1, o0);
        return;
    }

    /** submitList(Ljava/util/List;)V */
    public static void submitList(Object self, Object arg1) throws Throwable {
        arg1 = ((api.N4.P) self).f(arg1);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(arg1);
        return;
    }

    /** submitList(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void submitList$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N4.P) self).f(arg1);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(arg1, arg2);
        return;
    }
}
