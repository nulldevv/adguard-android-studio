package lowered.K3;

/** K3.c */
public final class c {
    /** LK3/c$a; */
    public static Object f;
    /** LK3/g; */
    public Object a;
    /** LK3/g; */
    public Object b;
    /** LK3/g; */
    public Object c;
    public int d;
    /** Ljava/util/List; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K3.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K3.c$a) o0).$init(o1);
        api.K3.c.f = o0;
        return;
    }

    /** <init>(LK3/g;LK3/g;LK3/g;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.K3.c) self).a = arg1;
                    ((api.K3.c) self).b = arg2;
                    ((api.K3.c) self).c = arg3;
                    ((api.K3.c) self).d = arg4;
                    arg4 = 3;
                    oA4 = new api.K3.g[arg4];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) oA4)[i0] = arg1;
                    iA1 = 1;
                    ((Object[]) oA4)[iA1] = arg2;
                    iA1 = 2;
                    ((Object[]) oA4)[iA1] = arg3;
                    arg1 = api.f7.q.r(oA4);
                    ((api.K3.c) self).e = arg1;
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(arg1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.K3.g.class);
                    arg3 = ((api.K3.g) arg3).d();
                    ((api.java.util.Collection) arg2).add(arg3);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.K3.c) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 8; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.K3.g.class);
                    oA4 = ((api.K3.g) arg3).c();
                    o0 = ((api.K3.g) arg3).a();
                    arg4 = ((api.java.util.Set) oA4).contains(o0);
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    arg1 = ((api.K3.g) arg3).d();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "defaultVariant must be one of variants for ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg1 = api.f7.q.c0(arg2);
                    iA1 = ((api.java.util.List) arg1).size();
                    iA2 = ((api.java.util.List) arg2).size();
                    if (iA1 != iA2) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Experiment names must be unique";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)LK3/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.K3.c) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.K3.g.class);
                    o2 = ((api.K3.g) o2).d();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.K3.g.class);
                    return o1;
            }
        }
    }

    /** b(I)LK3/g; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 7; continue;
                case 4:
                    oA1 = ((api.K3.c) self).c;
                    block = 7; continue;
                case 5:
                    oA1 = ((api.K3.c) self).b;
                    block = 7; continue;
                case 6:
                    oA1 = ((api.K3.c) self).a;
                case 7:
                    return oA1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K3.c) self).e;
        return o0;
    }

    /** d(Ljava/lang/String;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "experimentName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.K3.c) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K3.g) o0).d();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 15; continue;
                case 5:
                    o0 = ((api.K3.c) self).b;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.K3.g) o0).d();
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 2;
                    block = 15; continue;
                case 10:
                    o0 = ((api.K3.c) self).c;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.K3.g) o0).d();
                case 12:
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = 3;
                    block = 15; continue;
                case 14:
                    iA1 = -1;
                case 15:
                    return iA1;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K3.c) self).d;
        return i0;
    }
}
