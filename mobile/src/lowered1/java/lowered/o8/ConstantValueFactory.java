package lowered.o8;

/** ConstantValueFactory.kt (o8.h) */
public final class ConstantValueFactory {
    /** Lo8/h; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o8.ConstantValueFactory.$allocate();
        ((api.o8.ConstantValueFactory) o0).$init();
        api.o8.ConstantValueFactory.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(Lo8/h;Ljava/lang/Object;LJ7/H;ILjava/lang/Object;)Lo8/g; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.o8.ConstantValueFactory) arg1).c(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Ljava/util/List;LA8/G;)Lo8/b; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.o8.w.$allocate();
        ((api.o8.w) o0).$init(arg1, arg2);
        return o0;
    }

    /** b(Ljava/util/List;LJ7/H;LG7/i;)Lo8/b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.f7.q.Z0(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o1 = api.o8.ConstantValueFactory.d(self, o1, o3, i2, o3);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg1 = api.o8.w.$allocate();
                    arg2 = ((api.J7.ModuleDescriptor) arg2).o();
                    arg2 = ((api.G7.KotlinBuiltIns) arg2).O(arg3);
                    arg3 = "getPrimitiveArrayKotlinType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    ((api.o8.w) arg1).$init(o0, arg2);
                    block = 7; continue;
                case 6:
                    arg1 = api.o8.b.$allocate();
                    arg2 = api.o8.ConstantValueFactory$a.$allocate();
                    ((api.o8.ConstantValueFactory$a) arg2).$init(arg3);
                    ((api.o8.b) arg1).$init(o0, arg2);
                case 7:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Object;LJ7/H;)Lo8/g; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.o8.d.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).byteValue();
                    ((api.o8.d) arg2).$init(iA1);
                    block = 37; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.o8.u.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).shortValue();
                    ((api.o8.u) arg2).$init(iA1);
                    block = 37; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = api.o8.m.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.o8.m) arg2).$init(iA1);
                    block = 37; continue;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = api.o8.r.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    ((api.o8.r) arg2).$init(l0);
                    block = 37; continue;
                case 8:
                    i0 = (arg1 instanceof api.java.lang.Character ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg2 = api.o8.e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    iA1 = ((api.java.lang.Character) arg1).charValue();
                    ((api.o8.e) arg2).$init(iA1);
                    block = 37; continue;
                case 10:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg2 = api.o8.l.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    ((api.o8.l) arg2).$init(Float.intBitsToFloat(iA1));
                    block = 37; continue;
                case 12:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg2 = api.o8.i.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    ((api.o8.i) arg2).$init(Double.longBitsToDouble(l0));
                    block = 37; continue;
                case 14:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg2 = api.o8.c.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.o8.c) arg2).$init(iA1);
                    block = 37; continue;
                case 16:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg2 = api.o8.v.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.o8.v) arg2).$init(arg1);
                    block = 37; continue;
                case 18:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = api.f7.i.s0(arg1);
                    o0 = api.G7.PrimitiveType.BYTE;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 20:
                    i0 = (arg1 instanceof short[] ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = bridge.Runtime.cast(arg1, short[].class);
                    arg1 = api.f7.i.z0(arg1);
                    o0 = api.G7.PrimitiveType.SHORT;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 22:
                    i0 = (arg1 instanceof int[] ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
                    arg1 = api.f7.i.w0(arg1);
                    o0 = api.G7.PrimitiveType.INT;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 24:
                    i0 = (arg1 instanceof long[] ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg1 = bridge.Runtime.cast(arg1, long[].class);
                    arg1 = api.f7.i.x0(arg1);
                    o0 = api.G7.PrimitiveType.LONG;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 26:
                    i0 = (arg1 instanceof char[] ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = bridge.Runtime.cast(arg1, char[].class);
                    arg1 = api.f7.i.t0(arg1);
                    o0 = api.G7.PrimitiveType.CHAR;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 28:
                    i0 = (arg1 instanceof float[] ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    arg1 = api.f7.i.v0(arg1);
                    o0 = api.G7.PrimitiveType.FLOAT;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 30:
                    i0 = (arg1 instanceof double[] ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    arg1 = bridge.Runtime.cast(arg1, double[].class);
                    arg1 = api.f7.i.u0(arg1);
                    o0 = api.G7.PrimitiveType.DOUBLE;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 32:
                    i0 = (arg1 instanceof boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    arg1 = bridge.Runtime.cast(arg1, boolean[].class);
                    arg1 = api.f7.i.A0(arg1);
                    o0 = api.G7.PrimitiveType.BOOLEAN;
                    arg2 = ((api.o8.ConstantValueFactory) self).b(arg1, arg2, o0);
                    block = 37; continue;
                case 34:
                    if (arg1 != null) { block = 36; continue; }
                case 35:
                    arg2 = api.o8.s.$allocate();
                    ((api.o8.s) arg2).$init();
                    block = 37; continue;
                case 36:
                    iA2 = 0;
                    arg2 = null;
                case 37:
                    return arg2;
            }
        }
    }
}
