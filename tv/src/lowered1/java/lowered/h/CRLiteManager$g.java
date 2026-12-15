package lowered.h;

/** CRLiteManager.kt (h.e$g) */
public final class CRLiteManager$g {
    /** Lh/e; */
    public Object e;

    /** <init>(Lh/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.h.CRLiteManager$g) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h.CRLiteManager$g) self).invoke();
        return o0;
    }

    /** invoke()Lm6/n; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d2.CoreLibsHttpRequestHelper.$allocate();
                    o1 = ((api.h.CRLiteManager$g) self).e;
                    o1 = api.h.CRLiteManager.W1(o1);
                    ((api.d2.CoreLibsHttpRequestHelper) o0).$init(o1);
                    o1 = ((api.h.CRLiteManager$g) self).e;
                    o2 = api.com.adguard.corelibs.CoreLibs.performCRLiteDBUpdate(o0);
                    o0 = ((api.d2.CoreLibsHttpRequestHelper) o0).getException();
                    o0 = api.h.CRLiteManager.Y1(o1, o2, o0);
                    o1 = ((api.h.CRLiteManager$g) self).e;
                    o2 = api.h.CRLiteManager.S1();
                    o3 = api.h.CRLiteManager.X1(o1, o0);
                    ((api.F2.Logger) o2).debug(o3);
                    i2 = (o0 instanceof api.h.CRLiteManager$b$b ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.CRLiteManager$b$b.class);
                    l2 = ((api.h.CRLiteManager$b$b) o2).getMillis();
                    l4 = api.java.lang.System.currentTimeMillis();
                case 2:
                    l2 = l2 + l4;
                    block = 7; continue;
                case 3:
                    i2 = (o0 instanceof api.h.CRLiteManager$b$c ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.CRLiteManager$b$c.class);
                    l2 = ((api.h.CRLiteManager$b$c) o2).getMillis();
                    l4 = api.java.lang.System.currentTimeMillis();
                    block = 2; continue;
                case 5:
                    i2 = (o0 instanceof api.h.CRLiteManager$b$a ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    l2 = api.h.CRLiteManager.V1(o1);
                    l4 = api.java.lang.System.currentTimeMillis();
                    block = 2; continue;
                case 7:
                    ((api.h.CRLiteManager) o1).setCrLiteRecommendedUpdateTime(l2);
                    o1 = api.h.CRLiteManager$c$a.$allocate();
                    ((api.h.CRLiteManager$c$a) o1).$init(o0);
                    o0 = api.java.lang.Boolean.TRUE;
                    o0 = api.m6.Tuples$t.a(o1, o0);
                    return o0;
                case 8:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
