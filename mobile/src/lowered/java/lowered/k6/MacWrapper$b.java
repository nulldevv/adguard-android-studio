package lowered.k6;

/** MacWrapper.java (k6.r$b) */
public final class MacWrapper$b {
    /** Lb6/v; */
    public Object a;
    /** Lm6/b$a; */
    public Object b;
    /** Lm6/b$a; */
    public Object c;

    /** <init>(Lb6/v;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.k6.MacWrapper$b) self).a = arg1;
                    i0 = ((api.b6.PrimitiveSet) arg1).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.j6.MutableMonitoringRegistry.b();
                    o0 = ((api.j6.MutableMonitoringRegistry) o0).a();
                    arg1 = api.j6.MonitoringUtil.a(arg1);
                    o1 = "compute";
                    o2 = "mac";
                    o1 = ((api.m6.MonitoringClient) o0).a(arg1, o2, o1);
                    ((api.k6.MacWrapper$b) self).b = o1;
                    o1 = "verify";
                    arg1 = ((api.m6.MonitoringClient) o0).a(arg1, o2, o1);
                    ((api.k6.MacWrapper$b) self).c = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.j6.MonitoringUtil.a;
                    ((api.k6.MacWrapper$b) self).b = arg1;
                    ((api.k6.MacWrapper$b) self).c = arg1;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Lb6/v;Lk6/r$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k6.MacWrapper$b) self).$init(arg1);
        return;
    }

    /** a([B[B)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 5;
                    if (i0 <= i1) { block = 15; continue; }
                case 1:
                    o0 = api.java.util.Arrays.copyOf$4(arg1, i1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.util.Arrays.copyOfRange(arg1, i1, i2);
                    o2 = ((api.k6.MacWrapper$b) self).a;
                    o0 = ((api.b6.PrimitiveSet) o2).f(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.b6.PrimitiveSet$c.class);
                    o3 = ((api.b6.PrimitiveSet$c) o2).f();
                    o4 = api.o6.OutputPrefixType.LEGACY;
                    i3 = ((api.java.lang.Object) o3).$equals(o4);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = api.k6.MacWrapper.d();
                    o3 = new byte[][] {(byte[]) arg2, (byte[]) o3};
                    o3 = api.q6.Bytes.a(o3);
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    try {
                        o4 = ((api.b6.PrimitiveSet$c) o2).g();
                        o4 = bridge.Runtime.cast(o4, api.b6.Mac.class);
                        ((api.b6.Mac) o4).a(o1, o3);
                        o4 = ((api.k6.MacWrapper$b) self).c;
                        i2 = ((api.b6.PrimitiveSet$c) o2).d();
                        i3 = java.lang.reflect.Array.getLength(o3);
                        l5 = (long) i3;
                        ((api.m6.MonitoringClient$a) o4).b(i2, l5);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return;
                case 8:
                    o2 = caughtError;
                    o3 = api.k6.MacWrapper.e();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "tag prefix matches a key, but cannot verify: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.logging.Logger) o3).info(o2);
                    block = 2; continue;
                case 9:
                    o0 = ((api.k6.MacWrapper$b) self).a;
                    o0 = ((api.b6.PrimitiveSet) o0).h();
                    o0 = ((api.java.util.List) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.b6.PrimitiveSet$c.class);
                case 12:
                    try {
                        o2 = ((api.b6.PrimitiveSet$c) o1).g();
                        o2 = bridge.Runtime.cast(o2, api.b6.Mac.class);
                        ((api.b6.Mac) o2).a(arg1, arg2);
                        o2 = ((api.k6.MacWrapper$b) self).c;
                        i1 = ((api.b6.PrimitiveSet$c) o1).d();
                        i3 = java.lang.reflect.Array.getLength(arg2);
                        l3 = (long) i3;
                        ((api.m6.MonitoringClient$a) o2).b(i1, l3);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    return;
                case 14:
                    arg1 = ((api.k6.MacWrapper$b) self).c;
                    ((api.m6.MonitoringClient$a) arg1).a();
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "invalid MAC";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 15:
                    arg1 = ((api.k6.MacWrapper$b) self).c;
                    ((api.m6.MonitoringClient$a) arg1).a();
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "tag too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)[B */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k6.MacWrapper$b) self).a;
                    o0 = ((api.b6.PrimitiveSet) o0).e();
                    o0 = ((api.b6.PrimitiveSet$c) o0).f();
                    o1 = api.o6.OutputPrefixType.LEGACY;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.k6.MacWrapper.d();
                    arg1 = new byte[][] {(byte[]) arg1, (byte[]) o0};
                    arg1 = api.q6.Bytes.a(arg1);
                case 2:
                    try {
                        o0 = ((api.k6.MacWrapper$b) self).a;
                        o0 = ((api.b6.PrimitiveSet) o0).e();
                        o0 = ((api.b6.PrimitiveSet$c) o0).b();
                        o1 = ((api.k6.MacWrapper$b) self).a;
                        o1 = ((api.b6.PrimitiveSet) o1).e();
                        o1 = ((api.b6.PrimitiveSet$c) o1).g();
                        o1 = bridge.Runtime.cast(o1, api.b6.Mac.class);
                        o1 = ((api.b6.Mac) o1).b(arg1);
                        o0 = new byte[][] {(byte[]) o0, (byte[]) o1};
                        o0 = api.q6.Bytes.a(o0);
                        o1 = ((api.k6.MacWrapper$b) self).b;
                        o2 = ((api.k6.MacWrapper$b) self).a;
                        o2 = ((api.b6.PrimitiveSet) o2).e();
                        i2 = ((api.b6.PrimitiveSet$c) o2).d();
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                        l3 = (long) iA1;
                        ((api.m6.MonitoringClient$a) o1).b(i2, l3);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    arg1 = caughtError;
                    o0 = ((api.k6.MacWrapper$b) self).b;
                    ((api.m6.MonitoringClient$a) o0).a();
                    throw (Throwable) arg1;
            }
        }
    }
}
