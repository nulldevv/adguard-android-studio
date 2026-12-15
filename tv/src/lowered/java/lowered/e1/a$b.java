package lowered.e1;

/** FiltersUpdater.kt (e1.a$b) */
public final class a$b {
    public boolean forceFullUpdate;
    /** Le1/a; */
    public Object h;

    /** <init>(Le1/a;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.e1.a$b) self).h = arg1;
        arg1 = api.e1.a.h(arg1);
        ((api.P2.BaseUpdatableModule) self).$init(arg2, arg1);
        ((api.e1.a$b) self).forceFullUpdate = arg3;
        return;
    }

    /** <init>(Le1/a;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V */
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
                    ((api.e1.a$b) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** V1(Le1/a$b;)Z */
    public static int V1(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.e1.a$b) arg1).forceFullUpdate;
        return iA0;
    }

    /** W1(Le1/a$b;)Z */
    public static int W1(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.e1.a$b) arg1).X1();
        return iA0;
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.e1.FiltersUpdater$b$a.$allocate();
        o1 = ((api.e1.a$b) self).h;
        ((api.e1.FiltersUpdater$b$a) o0).$init(self, o1);
        o1 = api.e1.FiltersUpdater$b$b.$allocate();
        o2 = ((api.e1.a$b) self).h;
        ((api.e1.FiltersUpdater$b$b) o1).$init(self, o2);
        i2 = 2;
        o2 = new api.B6.Functions$a[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        o0 = api.n6.q.p(o2);
        return o0;
    }

    /** X1()Z */
    public static int X1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e1.a$b) self).h;
                    o0 = api.e1.a.c(o0);
                    i0 = ((api.w.DnsFilteringManager) o0).R();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.e1.a$b) self).h;
                    o0 = api.e1.a.c(o0);
                    i0 = ((api.w.DnsFilteringManager) o0).l0();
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
}
