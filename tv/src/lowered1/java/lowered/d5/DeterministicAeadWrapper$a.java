package lowered.d5;

/** DeterministicAeadWrapper.java (d5.c$a) */
public final class DeterministicAeadWrapper$a {
    /** LX4/v; */
    public Object a;
    /** Li5/b$a; */
    public Object b;
    /** Li5/b$a; */
    public Object c;

    /** <init>(LX4/v;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.d5.DeterministicAeadWrapper$a) self).a = arg1;
                    i0 = ((api.X4.PrimitiveSet) arg1).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.f5.MutableMonitoringRegistry.b();
                    o0 = ((api.f5.MutableMonitoringRegistry) o0).a();
                    arg1 = api.f5.MonitoringUtil.a(arg1);
                    o1 = "encrypt";
                    o2 = "daead";
                    o1 = ((api.i5.MonitoringClient) o0).a(arg1, o2, o1);
                    ((api.d5.DeterministicAeadWrapper$a) self).b = o1;
                    o1 = "decrypt";
                    arg1 = ((api.i5.MonitoringClient) o0).a(arg1, o2, o1);
                    ((api.d5.DeterministicAeadWrapper$a) self).c = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.f5.MonitoringUtil.a;
                    ((api.d5.DeterministicAeadWrapper$a) self).b = arg1;
                    ((api.d5.DeterministicAeadWrapper$a) self).c = arg1;
                case 3:
                    return;
            }
        }
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.d5.DeterministicAeadWrapper$a) self).a;
                        o0 = ((api.X4.PrimitiveSet) o0).e();
                        o0 = ((api.X4.PrimitiveSet$c) o0).b();
                        o1 = ((api.d5.DeterministicAeadWrapper$a) self).a;
                        o1 = ((api.X4.PrimitiveSet) o1).e();
                        o1 = ((api.X4.PrimitiveSet$c) o1).g();
                        o1 = bridge.Runtime.cast(o1, api.X4.DeterministicAead.class);
                        arg2 = ((api.X4.DeterministicAead) o1).a(arg1, arg2);
                        arg2 = new byte[][] {(byte[]) o0, (byte[]) arg2};
                        arg2 = api.m5.Bytes.a(arg2);
                        o0 = ((api.d5.DeterministicAeadWrapper$a) self).b;
                        o1 = ((api.d5.DeterministicAeadWrapper$a) self).a;
                        o1 = ((api.X4.PrimitiveSet) o1).e();
                        i1 = ((api.X4.PrimitiveSet$c) o1).d();
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                        l2 = (long) iA1;
                        ((api.i5.MonitoringClient$a) o0).b(i1, l2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg2;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.d5.DeterministicAeadWrapper$a) self).b;
                    ((api.i5.MonitoringClient$a) arg2).a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l4 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 5;
                    if (i0 <= i1) { block = 7; continue; }
                case 1:
                    o0 = api.java.util.Arrays.copyOf$5(arg1, i1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.util.Arrays.copyOfRange(arg1, i1, i2);
                    o2 = ((api.d5.DeterministicAeadWrapper$a) self).a;
                    o0 = ((api.X4.PrimitiveSet) o2).f(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.X4.PrimitiveSet$c.class);
                case 4:
                    try {
                        o3 = ((api.X4.PrimitiveSet$c) o2).g();
                        o3 = bridge.Runtime.cast(o3, api.X4.DeterministicAead.class);
                        o3 = ((api.X4.DeterministicAead) o3).b(o1, arg2);
                        o4 = ((api.d5.DeterministicAeadWrapper$a) self).c;
                        i2 = ((api.X4.PrimitiveSet$c) o2).d();
                        i5 = java.lang.reflect.Array.getLength(o1);
                        l5 = (long) i5;
                        ((api.i5.MonitoringClient$a) o4).b(i2, l5);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o3;
                case 6:
                    o2 = caughtError;
                    o3 = api.d5.DeterministicAeadWrapper.d();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "ciphertext prefix matches a key, but cannot decrypt: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.logging.Logger) o3).info(o2);
                    block = 2; continue;
                case 7:
                    o0 = ((api.d5.DeterministicAeadWrapper$a) self).a;
                    o0 = ((api.X4.PrimitiveSet) o0).h();
                    o0 = ((api.java.util.List) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.X4.PrimitiveSet$c.class);
                case 10:
                    try {
                        o2 = ((api.X4.PrimitiveSet$c) o1).g();
                        o2 = bridge.Runtime.cast(o2, api.X4.DeterministicAead.class);
                        o2 = ((api.X4.DeterministicAead) o2).b(arg1, arg2);
                        o3 = ((api.d5.DeterministicAeadWrapper$a) self).c;
                        i1 = ((api.X4.PrimitiveSet$c) o1).d();
                        i4 = java.lang.reflect.Array.getLength(arg1);
                        l4 = (long) i4;
                        ((api.i5.MonitoringClient$a) o3).b(i1, l4);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    return o2;
                case 12:
                    arg1 = ((api.d5.DeterministicAeadWrapper$a) self).c;
                    ((api.i5.MonitoringClient$a) arg1).a();
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "decryption failed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
