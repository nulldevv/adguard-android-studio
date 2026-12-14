package lowered.b2;

/** b2.t$g */
public final class t$g {
    /** Lkotlin/jvm/internal/F; */
    public Object e;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/F;Ljava/util/concurrent/CountDownLatch;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.t$g) self).e = arg1;
        ((api.b2.t$g) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LP2/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.i.d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.i.d$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.b2.t$a$b.a;
                    block = 14; continue;
                case 5:
                    i0 = (arg1 instanceof api.i.d$b$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.b2.t$a$c.a;
                    block = 14; continue;
                case 7:
                    i0 = (arg1 instanceof api.i.d$b$a ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.i.d$b$a.class);
                    arg1 = ((api.i.d$b$a) arg1).a();
                    o0 = api.i.d$d$b.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.b2.t$a$a.a;
                    block = 14; continue;
                case 10:
                    o0 = api.i.d$d$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.b2.t$a$b.a;
                    block = 14; continue;
                case 12:
                    i0 = (arg1 instanceof api.i.d$d$c ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = api.b2.t$a$d.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.i.d$d$c.class);
                    arg1 = ((api.i.d$d$c) arg1).a();
                    ((api.b2.t$a$d) o0).$init(arg1);
                    arg1 = o0;
                case 14:
                    o0 = api.b2.t$a$c.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.b2.t$g) self).e;
                    ((api.kotlin.jvm.internal.F) o0).e = arg1;
                    arg1 = ((api.b2.t$g) self).i;
                    ((api.java.util.concurrent.CountDownLatch) arg1).countDown();
                case 16:
                    return;
                case 17:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P2.d.class);
        ((api.b2.t$g) self).a(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
