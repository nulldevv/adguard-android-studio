package lowered.r2;

/** r2.e */
public final class e {
    /** Lr2/e$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    public String a;
    /** Ljava/util/List; */
    public Object b;
    /** Lp2/b; */
    public Object c;
    /** Lp2/b; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r2.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r2.e$a) o0).$init(o1);
        api.r2.e.e = o0;
        o0 = api.F2.q.a;
        o1 = api.r2.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.r2.e.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r2.e) self).a = arg1;
        ((api.r2.e) self).b = arg2;
        arg1 = api.p2.b.$allocate();
        arg2 = api.java.lang.Boolean.FALSE;
        ((api.p2.b) arg1).$init(arg2);
        ((api.r2.e) self).c = arg1;
        arg1 = api.p2.b.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.p2.b) arg1).$init(arg2);
        ((api.r2.e) self).d = arg1;
        return;
    }

    /** a(Lr2/e;)Lp2/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.r2.e) arg1).c;
        return arg1;
    }

    /** f(Lr2/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.r2.e$d.$allocate();
                    oA3 = api.r2.e.f;
                    ((api.r2.e$d) arg3).$init(oA3);
                case 2:
                    ((api.r2.e) arg1).e(arg2, arg3);
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.e) self).c;
                    o0 = ((api.p2.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.r2.e) self).a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\' already cancelled";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.r2.e.f(self, o0, o2, i1, o2);
                    return;
                case 2:
                    o0 = "Canceling manually";
                    api.r2.e.f(self, o0, o2, i1, o2);
                    o0 = ((api.r2.e) self).c;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.p2.b) o0).b(o3);
                    o0 = ((api.r2.e) self).d;
                    o0 = ((api.p2.b) o0).a();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Current operation exists: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.r2.e.f(self, o0, o2, i1, o2);
                    o0 = ((api.r2.e) self).d;
                    o0 = ((api.p2.b) o0).a();
                    i3 = (o0 instanceof api.r2.c ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.r2.c.class);
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o3 = "The current operation is Cancellable, trying to cancel it";
                    api.r2.e.f(self, o3, o2, i1, o2);
                    o0 = ((api.r2.c) o0).b();
                    ((api.B6.a) o0).invoke();
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.e) self).b;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Operations size: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", starting to process";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.r2.e.f(self, o0, o1, i2, o1);
                    o0 = ((api.r2.e) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.r2.h.class);
                    o3 = ((api.r2.e) self).c;
                    o3 = ((api.p2.b) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o3 = ((api.r2.e) self).d;
                    ((api.p2.b) o3).b(o4);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o6 = "Operation #";
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i5);
                    o7 = " is processing";
                    ((api.java.lang.StringBuilder) o3).append(o7);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.r2.e.f(self, o3, o1, i2, o1);
                    i3 = (o4 instanceof api.r2.a ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o4 = bridge.Runtime.cast(o4, api.r2.a.class);
                    o3 = api.r2.i.$allocate();
                    o7 = api.r2.e$b.$allocate();
                    ((api.r2.e$b) o7).$init(self);
                    ((api.r2.i) o3).$init(o7);
                    o3 = ((api.r2.a) o4).b(o3);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    ((api.java.lang.StringBuilder) o0).append(i5);
                    o3 = " finished negatively, cancelling";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.r2.e.f(self, o0, o1, i2, o1);
                    ((api.r2.e) self).b();
                    return;
                case 9:
                    o3 = api.r2.i.$allocate();
                    o6 = api.r2.e$c.$allocate();
                    ((api.r2.e$c) o6).$init(self);
                    ((api.r2.i) o3).$init(o6);
                    ((api.r2.h) o4).a(o3);
                case 10:
                    i3 = i5;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function2;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.r2.e) self).a;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Flow \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "\': ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function2) arg3).invoke(arg1, arg2);
        return;
    }

    /** e(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.r2.e) self).a;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Flow \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "\': ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.e) self).c;
                    o0 = ((api.p2.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.r2.e) self).a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\' cancelled, abort flow starting";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.r2.e.f(self, o0, o2, i1, o2);
                    return;
                case 2:
                    try {
                        o0 = "Starting";
                        api.r2.e.f(self, o0, o2, i1, o2);
                        ((api.r2.e) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.r2.e) self).a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow operation error occurred, cancel flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.r2.e$e.$allocate();
                    o4 = api.r2.e.f;
                    ((api.r2.e$e) o3).$init(o4);
                    ((api.r2.e) self).d(o1, o0, o3);
                    o0 = ((api.r2.e) self).d;
                    ((api.p2.b) o0).b(o2);
                case 5:
                    return;
            }
        }
    }
}
