package lowered.O4;

/** DataDeliveryBlock.kt (O4.a) */
public final class DataDeliveryBlock {
    /** LO4/a$a; */
    public static Object c;
    /** LC3/a; */
    public static Object d;
    /** Lj3/a; */
    public Object primaryUserEntities;
    /** Ljava/util/List; */
    public Object actualUserEntities;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.O4.DataDeliveryBlock$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O4.DataDeliveryBlock$a) o0).$init(o1);
        api.O4.DataDeliveryBlock.c = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.O4.DataDeliveryBlock.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.O4.DataDeliveryBlock.d = o0;
        return;
    }

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object getUserEntities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "getUserEntities";
        api.kotlin.jvm.internal.Intrinsics.g(getUserEntities, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.j3.CacheBox.$allocate();
        o2 = api.j3.CacheExpire$b.b;
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o5 = getUserEntities;
        ((api.j3.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.O4.DataDeliveryBlock) self).primaryUserEntities = o0;
        return;
    }

    /** a(LO4/a;Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.O4.DataDeliveryBlock) arg1).h(arg2);
        return arg1;
    }

    /** b(LO4/a;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.O4.DataDeliveryBlock) arg1).actualUserEntities;
        return arg1;
    }

    /** c()LC3/a; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.O4.DataDeliveryBlock.d;
        return o0;
    }

    /** d(LO4/a;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.O4.DataDeliveryBlock) arg1).j();
        return arg1;
    }

    /** e(LO4/a;)Lj3/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.O4.DataDeliveryBlock) arg1).primaryUserEntities;
        return arg1;
    }

    /** f(LO4/a;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.O4.DataDeliveryBlock) arg1).k();
        return arg1;
    }

    /** g(LO4/a;Ljava/util/List;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.O4.DataDeliveryBlock) arg1).actualUserEntities = arg2;
        return;
    }

    /** h(Ljava/util/List;)Ljava/util/List; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.N4.RecyclerEntities$S.class);
                    o2 = ((api.N4.RecyclerEntities$S) o1).getCopy();
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.t7.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.N4.RecyclerEntities$S.class);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** i(LO4/b;Z)Lt7/a; */
    public static Object i(Object self, Object strategy, int synchronizationAllowed) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(strategy, o0);
                    o0 = api.O4.DataDeliveryBlock$b.a;
                    iA1 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    strategy = api.O4.DataDeliveryBlock$e.$allocate();
                    ((api.O4.DataDeliveryBlock$e) strategy).$init(self, synchronizationAllowed);
                    block = 7; continue;
                case 4:
                    strategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) strategy).$init();
                    throw (Throwable) strategy;
                case 5:
                    strategy = api.O4.DataDeliveryBlock$d.$allocate();
                    ((api.O4.DataDeliveryBlock$d) strategy).$init(self, synchronizationAllowed);
                    block = 7; continue;
                case 6:
                    strategy = api.O4.DataDeliveryBlock$c.$allocate();
                    ((api.O4.DataDeliveryBlock$c) strategy).$init(self, synchronizationAllowed);
                case 7:
                    return strategy;
            }
        }
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O4.DataDeliveryBlock) self).primaryUserEntities;
                    o0 = ((api.j3.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.O4.DataDeliveryBlock) self).h(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O4.DataDeliveryBlock) self).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.O4.DataDeliveryBlock) self).actualUserEntities = o0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.O4.DataDeliveryBlock) self).primaryUserEntities;
        ((api.j3.CacheBox) o0).g();
        i0 = 0;
        o0 = null;
        ((api.O4.DataDeliveryBlock) self).actualUserEntities = o0;
        return;
    }
}
