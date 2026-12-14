package lowered.h;

/** h.e$g */
public final class e$g {
    /** Lh/e; */
    public Object e;

    /** <init>(Lh/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.h.e$g) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Le7/n; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y2.e.$allocate();
                    o1 = ((api.h.e$g) self).e;
                    o1 = api.h.e.O2(o1);
                    ((api.Y2.e) o0).$init(o1);
                    o1 = ((api.h.e$g) self).e;
                    o2 = api.com.adguard.corelibs.CoreLibs.performCRLiteDBUpdate(o0);
                    o0 = ((api.Y2.e) o0).b();
                    o0 = api.h.e.A5(o1, o2, o0);
                    o1 = ((api.h.e$g) self).e;
                    o2 = api.h.e.U0();
                    o3 = api.h.e.S2(o1, o0);
                    ((api.C3.n) o2).debug(o3);
                    i2 = (o0 instanceof api.h.e$b$b ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.e$b$b.class);
                    l2 = ((api.h.e$b$b) o2).a();
                    l4 = api.java.lang.System.currentTimeMillis();
                case 2:
                    l2 = l2 + l4;
                    block = 7; continue;
                case 3:
                    i2 = (o0 instanceof api.h.e$b$c ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.e$b$c.class);
                    l2 = ((api.h.e$b$c) o2).a();
                    l4 = api.java.lang.System.currentTimeMillis();
                    block = 2; continue;
                case 5:
                    i2 = (o0 instanceof api.h.e$b$a ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    l2 = api.h.e.e2(o1);
                    l4 = api.java.lang.System.currentTimeMillis();
                    block = 2; continue;
                case 7:
                    ((api.h.e) o1).C7(l2);
                    o1 = api.h.e$c$a.$allocate();
                    ((api.h.e$c$a) o1).$init(o0);
                    o0 = api.java.lang.Boolean.TRUE;
                    o0 = api.e7.t.a(o1, o0);
                    return o0;
                case 8:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h.e$g) self).invoke();
        return o0;
    }
}
