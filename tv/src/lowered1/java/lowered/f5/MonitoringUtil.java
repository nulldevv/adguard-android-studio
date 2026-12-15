package lowered.f5;

/** MonitoringUtil.java (f5.f) */
public final class MonitoringUtil {
    /** Li5/b$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f5.MonitoringUtil$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f5.MonitoringUtil$b) o0).$init(o1);
        api.f5.MonitoringUtil.a = o0;
        return;
    }

    /** a(LX4/v;)Li5/c; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i5.MonitoringKeysetInfo.a();
                    o1 = ((api.X4.PrimitiveSet) arg1).d();
                    ((api.i5.MonitoringKeysetInfo$b) o0).d(o1);
                    o1 = ((api.X4.PrimitiveSet) arg1).c();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.java.util.List) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.X4.PrimitiveSet$c.class);
                    o4 = ((api.X4.PrimitiveSet$c) o3).h();
                    o4 = api.f5.MonitoringUtil.c(o4);
                    i5 = ((api.X4.PrimitiveSet$c) o3).d();
                    o6 = ((api.X4.PrimitiveSet$c) o3).e();
                    o6 = api.f5.MonitoringUtil.b(o6);
                    o3 = ((api.X4.PrimitiveSet$c) o3).f();
                    o3 = ((api.java.lang.Enum) o3).name();
                    ((api.i5.MonitoringKeysetInfo$b) o0).a(o4, i5, o6, o3);
                    block = 3; continue;
                case 5:
                    o1 = ((api.X4.PrimitiveSet) arg1).e();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.X4.PrimitiveSet) arg1).e();
                    iA0 = ((api.X4.PrimitiveSet$c) arg1).d();
                    ((api.i5.MonitoringKeysetInfo$b) o0).e(iA0);
                case 7:
                    try {
                        arg1 = ((api.i5.MonitoringKeysetInfo$b) o0).b();
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type.googleapis.com/google.crypto.";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = 34;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    return arg1;
            }
        }
    }

    /** c(Lk5/F;)LX4/k; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f5.MonitoringUtil$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.X4.KeyStatus.d;
                    return arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Unknown key status";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.X4.KeyStatus.c;
                    return arg1;
                case 6:
                    arg1 = api.X4.KeyStatus.b;
                    return arg1;
            }
        }
    }
}
