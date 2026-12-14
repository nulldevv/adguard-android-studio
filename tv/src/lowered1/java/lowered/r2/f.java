package lowered.r2;

/** r2.f */
public final class f {
    /** Lr2/f$c; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r2.f$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r2.f$c) o0).$init(o1);
        api.r2.f.e = o0;
        o0 = api.F2.q.a;
        o1 = api.r2.f.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.r2.f.f = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.r2.f) self).a = arg1;
        ((api.r2.f) self).b = arg2;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.r2.f) self).c = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.r2.f) self).d = arg1;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.r2.f$a.$allocate();
        o1 = "flow-keeper-flow-messages";
        o1 = ((api.p2.M) arg1).b(o1);
        ((api.r2.f$a) o0).$init(o1);
        o1 = api.r2.f$b.$allocate();
        o2 = "flow-keeper";
        arg1 = ((api.p2.M) arg1).b(o2);
        ((api.r2.f$b) o1).$init(arg1);
        ((api.r2.f) self).$init(o0, o1);
        return;
    }

    /** a(Lr2/f;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.r2.f) arg1).n();
        return;
    }

    /** b(Lr2/f;Lr2/g;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.r2.f) arg1).o(arg2);
        return;
    }

    /** h(Lr2/f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.r2.f$d.$allocate();
                    oA3 = api.r2.f.f;
                    ((api.r2.f$d) arg3).$init(oA3);
                case 2:
                    ((api.r2.f) arg1).g(arg2, arg3);
                    return;
            }
        }
    }

    /** j(Lr2/f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.r2.f$e.$allocate();
                    oA3 = api.r2.f.f;
                    ((api.r2.f$e) arg3).$init(oA3);
                case 2:
                    ((api.r2.f) arg1).i(arg2, arg3);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/util/List;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "flowName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Cancelling of current flows and enqueueing of the \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        o1 = "\' flow";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.r2.f.h(self, o0, o1, i2, o1);
        o0 = api.r2.e.$allocate();
        ((api.r2.e) o0).$init(arg1, arg2);
        arg1 = api.r2.b.$allocate();
        ((api.r2.b) arg1).$init(o0);
        ((api.r2.f) self).k(arg1);
        return;
    }

    /** d(Ljava/lang/String;[Lr2/h;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "flowName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.n6.i.f(arg2);
        ((api.r2.f) self).c(arg1, arg2);
        return;
    }

    /** e(Ljava/lang/String;Ljava/util/List;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "flowName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Enqueueing of the \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        o1 = "\' flow";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.r2.f.h(self, o0, o1, i2, o1);
        o0 = api.r2.e.$allocate();
        ((api.r2.e) o0).$init(arg1, arg2);
        arg1 = api.r2.d.$allocate();
        ((api.r2.d) arg1).$init(o0);
        ((api.r2.f) self).k(arg1);
        return;
    }

    /** f(Ljava/lang/String;[Lr2/h;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "flowName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.n6.i.f(arg2);
        ((api.r2.f) self).e(arg1, arg2);
        return;
    }

    /** g(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Flow keeper: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        return;
    }

    /** i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Actor: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        return;
    }

    /** k(Lr2/g;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.r2.f) self).a;
        o1 = api.r2.f$f.$allocate();
        ((api.r2.f$f) o1).$init(self, arg1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** l(Lr2/b;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.r2.f) self).d;
                        i1 = ((api.java.util.List) o1).size();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Flows size on cancelling and enqueueing: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        api.r2.f.j(self, o2, o4, i3, o4);
                        i2 = 1;
                        if (i1 < i2) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.r2.f) self).d;
                        arg1 = ((api.r2.b) arg1).b();
                        ((api.java.util.List) o1).add(i2, arg1);
                        arg1 = ((api.r2.f) self).d;
                        arg1 = api.n6.q.U0(arg1, i3);
                        arg1 = api.n6.q.b1(arg1);
                        ((api.r2.f) self).d = arg1;
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = api.n6.q.o0(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.r2.e.class);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.r2.e) arg1).b();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.r2.k.b;
                        ((api.r2.f) self).k(arg1);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(Lr2/d;)I */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.r2.f) self).d;
                        arg1 = ((api.r2.d) arg1).b();
                        ((api.java.util.List) o1).add(arg1);
                        arg1 = ((api.r2.f) self).d;
                        iA1 = ((api.java.util.List) arg1).size();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Flows size on enqueueing: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(iA1);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        api.r2.f.j(self, o1, o3, i2, o3);
                        i1 = 1;
                        if (iA1 < i1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.r2.k.b;
                        ((api.r2.f) self).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Starting to process some flows";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.r2.f.h(self, o0, o1, i2, o1);
                case 1:
                    o0 = ((api.r2.f) self).c;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o3 = ((api.r2.f) self).d;
                        o3 = api.n6.q.o0(o3);
                        o3 = bridge.Runtime.cast(o3, api.r2.e.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    if (o3 == null) { block = 11; continue; }
                case 4:
                    ((api.r2.e) o3).g();
                    o0 = ((api.r2.f) self).c;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o4 = ((api.r2.f) self).d;
                        o4 = api.n6.q.o0(o4);
                        i3 = api.kotlin.jvm.internal.p.a(o4, o3);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.r2.f) self).d;
                        i4 = 0;
                        o4 = null;
                        ((api.java.util.List) o3).remove(i4);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o3 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    block = 1; continue;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 11:
                    o0 = "No more flows, finishing";
                    api.r2.f.h(self, o0, o1, i2, o1);
                    return;
                case 12:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** o(Lr2/g;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.g) arg1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Message \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.r2.f.j(self, o0, o1, i2, o1);
                    i0 = (arg1 instanceof api.r2.d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.r2.d.class);
                    ((api.r2.f) self).m(arg1);
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.r2.b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.r2.b.class);
                    ((api.r2.f) self).l(arg1);
                    block = 6; continue;
                case 4:
                    iA1 = (arg1 instanceof api.r2.k ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.r2.f) self).b;
                    o0 = api.r2.f$g.$allocate();
                    ((api.r2.f$g) o0).$init(self);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                case 6:
                    return;
            }
        }
    }
}
