package lowered.h;

/** CRLiteManager.kt (h.e$e$c) */
public final class CRLiteManager$e$c {
    /** LI2/g; */
    public Object e;
    /** Lh/e$e; */
    public Object i;

    /** <init>(LI2/g;Lh/e$e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.h.CRLiteManager$e$c) self).e = arg1;
        ((api.h.CRLiteManager$e$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.h.CRLiteManager$e$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h.CRLiteManager$e.b();
                    o1 = ((api.h.CRLiteManager$e$c) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internet state changed to ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", let\'s check if CRLite DB should be updated on application start up";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.h.CRLiteManager$e$c) self).e;
                    o0 = ((api.I2.ConnectivityStateChanged) o0).a();
                    o0 = ((api.I2.ConnectivityState$f) o0).a();
                    o1 = api.h.CRLiteManager$e$c$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 8; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.h.CRLiteManager$e$c) self).i;
                    o0 = api.h.CRLiteManager$e.d(o0);
                    o3 = "crlite";
                    i0 = ((api.P2.UpdateManager) o0).a(o3);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.h.CRLiteManager$e$c) self).i;
                    o1 = api.h.CRLiteManager$e.b();
                    o3 = "Cannot perform CRLite DB update since no UpdatableModules registered for \'crlite\' id";
                    ((api.F2.Logger) o1).debug(o3);
                    o1 = api.h.CRLiteManager$e.a(o0);
                    o0 = api.h.CRLiteManager$e.c(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.p2.Bus$a.b(o1, o0, i3, i2, o4);
                    return;
                case 6:
                    o0 = api.p2.CountDownLatch.$allocate();
                    ((api.p2.CountDownLatch) o0).$init(i1);
                    o1 = ((api.h.CRLiteManager$e$c) self).i;
                    o1 = api.h.CRLiteManager$e.d(o1);
                    o2 = api.h.CRLiteManager$e$c$a.$allocate();
                    o4 = ((api.h.CRLiteManager$e$c) self).i;
                    ((api.h.CRLiteManager$e$c$a) o2).$init(o4, o0);
                    ((api.P2.UpdateManager) o1).c(o3, o2);
                    ((api.p2.CountDownLatch) o0).a();
                case 7:
                    return;
                case 8:
                    o0 = ((api.h.CRLiteManager$e$c) self).e;
                    o1 = api.h.CRLiteManager$e.b();
                    o0 = ((api.I2.ConnectivityStateChanged) o0).a();
                    o0 = ((api.I2.ConnectivityState$f) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot perform CRLite DB update with connectivity state \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).debug(o0);
                    return;
            }
        }
    }
}
