package lowered.u4;

/** DataConverter.kt (u4.b) */
public final class DataConverter {
    /** Lu4/b$a; */
    public static Object c;
    /** Ljava/util/List; */
    public Object convertSchemas;
    /** Lu4/c; */
    public Object defaultDataUnit;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u4.DataConverter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u4.DataConverter$a) o0).$init(o1);
        api.u4.DataConverter.c = o0;
        return;
    }

    /** <init>(Ljava/util/List;Lu4/c;)V */
    public static void initialize(Object self, Object convertSchemas, Object defaultDataUnit) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.Intrinsics.f(convertSchemas, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.Intrinsics.f(defaultDataUnit, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u4.DataConverter) self).convertSchemas = convertSchemas;
        ((api.u4.DataConverter) self).defaultDataUnit = defaultDataUnit;
        return;
    }

    /** b(Lu4/b;JIILjava/lang/Object;)Lt4/v; */
    public static Object b(Object arg1, long arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    iA5 = 2;
                    arg4 = arg4 & iA5;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    arg3 = iA5;
                case 3:
                    arg1 = ((api.u4.DataConverter) arg1).a(arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: convert";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(JI)Lt4/v; */
    public static Object a(Object self, long value, int digitsCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u4.DataConverter) self).convertSchemas;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.u4.ConvertSchema.class);
                    i2 = ((api.u4.ConvertSchema) o2).a(value);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.u4.ConvertSchema.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.t4.Tuple2.$allocate();
                    value = Double.doubleToRawLongBits(((api.u4.ConvertSchema) o1).c(value));
                    value = Double.doubleToRawLongBits(api.A2.DoubleExtensions.a(Double.longBitsToDouble(value), digitsCount));
                    oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(value));
                    oA2 = ((api.u4.ConvertSchema) o1).b();
                    ((api.t4.Tuple2) o0).$init(oA1, oA2);
                    block = 8; continue;
                case 7:
                    o0 = api.t4.Tuple2.$allocate();
                    value = Double.doubleToRawLongBits((double) value);
                    oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(value));
                    oA2 = ((api.u4.DataConverter) self).defaultDataUnit;
                    ((api.t4.Tuple2) o0).$init(oA1, oA2);
                case 8:
                    return o0;
            }
        }
    }
}
