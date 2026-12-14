package lowered.o1;

/** o1.n */
public final class n {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.o1.n) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o1.n) self).e = arg1;
        ((api.o1.n) self).i = arg2;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    ((api.o1.n) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.o1.n) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lo1/n; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "processThroughOutboundProxy";
                    o0 = ((api.f3.a) arg1).g(o0);
                    o1 = "packageNames";
                    o2 = api.o1.n$a.e;
                    arg1 = ((api.f3.a) arg1).m(o1, o2);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.n6.q.j0(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.n6.q.m();
                case 4:
                    o1 = api.o1.n.$allocate();
                    ((api.o1.n) o1).$init(arg1, o0);
                    return o1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.n) self).e;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.n) self).i;
        return o0;
    }

    /** e(Ljava/util/List;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.o1.n) self).e = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.o1.n ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.o1.n) self).i;
                    arg1 = bridge.Runtime.cast(arg1, api.o1.n.class);
                    o3 = ((api.o1.n) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.o1.n) self).e;
                    arg1 = ((api.o1.n) arg1).e;
                    if (o1 != null) { block = 9; continue; }
                case 7:
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    if (o1 == null) { block = 20; continue; }
                case 10:
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    block = 20; continue;
                case 12:
                    i3 = ((api.java.util.Collection) o1).size();
                    i4 = ((api.java.util.Collection) arg1).size();
                    if (i3 == i4) { block = 14; continue; }
                case 13:
                    block = 20; continue;
                case 14:
                    o1 = api.n6.q.b1(o1);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    i4 = ((api.java.util.List) o1).contains(o3);
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    ((api.java.util.List) o1).remove(o3);
                    block = 15; continue;
                case 19:
                    return i0;
                case 20:
                    return i2;
            }
        }
    }

    /** f(Ljava/lang/Boolean;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.o1.n) self).i = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o1.n) self).e;
                    o0 = api.n6.q.d1(o0);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.o1.n) self).i;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.o1.n) self).e;
                    o1 = api.o1.n$b.e;
                    o2 = "packageNames";
                    ((api.f3.b) arg1).e(o2, o0, o1);
                    o0 = ((api.o1.n) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "processThroughOutboundProxy";
                    ((api.f3.b) arg1).l(o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.o1.n) self).e;
        o1 = ((api.o1.n) self).i;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "PersistentOutboundProxyPermissionBundle(packageNames=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", processThroughOutboundProxy=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
