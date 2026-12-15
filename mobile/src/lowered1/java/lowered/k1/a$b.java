package lowered.k1;

/** FiltersUpdater.kt (k1.a$b) */
public final class a$b {
    public boolean forceFullUpdate;
    /** Lk1/a; */
    public Object h;

    /** <init>(Lk1/a;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.k1.a$b) self).h = arg1;
        arg1 = api.k1.a.h(arg1);
        ((api.M3.BaseUpdatableModule) self).$init(arg2, arg1);
        ((api.k1.a$b) self).forceFullUpdate = arg3;
        return;
    }

    /** <init>(Lk1/a;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.k1.a$b) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** O2(Lk1/a$b;)Z */
    public static int O2(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k1.a$b) arg1).S2();
        return iA0;
    }

    /** e2(Lk1/a$b;)Z */
    public static int e2(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k1.a$b) arg1).forceFullUpdate;
        return iA0;
    }

    /** S2()Z */
    public static int S2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.a$b) self).h;
                    o0 = api.k1.a.c(o0);
                    i0 = ((api.y.DnsFilteringManager) o0).d2();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.k1.a$b) self).h;
                    o0 = api.k1.a.c(o0);
                    i0 = ((api.y.DnsFilteringManager) o0).i3();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.k1.FiltersUpdater$b$a.$allocate();
        o1 = ((api.k1.a$b) self).h;
        ((api.k1.FiltersUpdater$b$a) o0).$init(self, o1);
        o1 = api.k1.FiltersUpdater$b$b.$allocate();
        o2 = ((api.k1.a$b) self).h;
        ((api.k1.FiltersUpdater$b$b) o1).$init(self, o2);
        i2 = 2;
        o2 = new api.t7.Functions$a[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        o0 = api.f7.q.p(o2);
        return o0;
    }
}
