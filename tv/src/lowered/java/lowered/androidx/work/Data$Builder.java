package lowered.androidx.work;

/** Data.java (androidx.work.Data$Builder) */
public final class Data$Builder {
    /** Ljava/util/Map; */
    public Object mValues;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.work.Data$Builder) self).mValues = o0;
        return;
    }

    /** build()Landroidx/work/Data; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.work.Data.$allocate();
        o1 = ((api.androidx.work.Data$Builder) self).mValues;
        ((api.androidx.work.Data) o0).$init(o1);
        api.androidx.work.Data.toByteArrayInternal(o0);
        return o0;
    }

    /** put(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/Data$Builder; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.work.Data$Builder) self).mValues;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.Map) arg2).put(arg1, o0);
                    block = 31; continue;
                case 2:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o1 = api.java.lang.Boolean.class;
                    if (o0 == o1) { block = 30; continue; }
                case 3:
                    o1 = api.java.lang.Byte.class;
                    if (o0 == o1) { block = 30; continue; }
                case 4:
                    o1 = api.java.lang.Integer.class;
                    if (o0 == o1) { block = 30; continue; }
                case 5:
                    o1 = api.java.lang.Long.class;
                    if (o0 == o1) { block = 30; continue; }
                case 6:
                    o1 = api.java.lang.Float.class;
                    if (o0 == o1) { block = 30; continue; }
                case 7:
                    o1 = api.java.lang.Double.class;
                    if (o0 == o1) { block = 30; continue; }
                case 8:
                    o1 = api.java.lang.String.class;
                    if (o0 == o1) { block = 30; continue; }
                case 9:
                    o1 = api.java.lang.Boolean[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 10:
                    o1 = api.java.lang.Byte[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 11:
                    o1 = api.java.lang.Integer[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 12:
                    o1 = api.java.lang.Long[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 13:
                    o1 = api.java.lang.Float[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 14:
                    o1 = api.java.lang.Double[].class;
                    if (o0 == o1) { block = 30; continue; }
                case 15:
                    o1 = api.java.lang.String[].class;
                    if (o0 != o1) { block = 17; continue; }
                case 16:
                    block = 30; continue;
                case 17:
                    o1 = boolean[].class;
                    if (o0 != o1) { block = 19; continue; }
                case 18:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, boolean[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveBooleanArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 19:
                    o1 = byte[].class;
                    if (o0 != o1) { block = 21; continue; }
                case 20:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveByteArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 21:
                    o1 = int[].class;
                    if (o0 != o1) { block = 23; continue; }
                case 22:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, int[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveIntArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 23:
                    o1 = long[].class;
                    if (o0 != o1) { block = 25; continue; }
                case 24:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, long[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveLongArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 25:
                    o1 = float[].class;
                    if (o0 != o1) { block = 27; continue; }
                case 26:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, float[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveFloatArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 27:
                    o1 = double[].class;
                    if (o0 != o1) { block = 29; continue; }
                case 28:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    arg2 = bridge.Runtime.cast(arg2, double[].class);
                    arg2 = api.androidx.work.Data.convertPrimitiveDoubleArray(arg2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 31; continue;
                case 29:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Key ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " has invalid type ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 30:
                    o0 = ((api.androidx.work.Data$Builder) self).mValues;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 31:
                    return self;
            }
        }
    }

    /** putAll(Landroidx/work/Data;)Landroidx/work/Data$Builder; */
    public static Object putAll(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.Data) arg1).mValues;
        ((api.androidx.work.Data$Builder) self).putAll(arg1);
        return self;
    }

    /** putAll(Ljava/util/Map;)Landroidx/work/Data$Builder; */
    public static Object putAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    ((api.androidx.work.Data$Builder) self).put(o1, o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** putBoolean(Ljava/lang/String;Z)Landroidx/work/Data$Builder; */
    public static Object putBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Boolean.valueOf(arg2);
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putBooleanArray(Ljava/lang/String;[Z)Landroidx/work/Data$Builder; */
    public static Object putBooleanArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveBooleanArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putByte(Ljava/lang/String;B)Landroidx/work/Data$Builder; */
    public static Object putByte(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Byte.valueOf(arg2);
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putByteArray(Ljava/lang/String;[B)Landroidx/work/Data$Builder; */
    public static Object putByteArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveByteArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putDouble(Ljava/lang/String;D)Landroidx/work/Data$Builder; */
    public static Object putDouble(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits2));
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putDoubleArray(Ljava/lang/String;[D)Landroidx/work/Data$Builder; */
    public static Object putDoubleArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveDoubleArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putFloat(Ljava/lang/String;F)Landroidx/work/Data$Builder; */
    public static Object putFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putFloatArray(Ljava/lang/String;[F)Landroidx/work/Data$Builder; */
    public static Object putFloatArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveFloatArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putInt(Ljava/lang/String;I)Landroidx/work/Data$Builder; */
    public static Object putInt(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Integer.valueOf(arg2);
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putIntArray(Ljava/lang/String;[I)Landroidx/work/Data$Builder; */
    public static Object putIntArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveIntArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putLong(Ljava/lang/String;J)Landroidx/work/Data$Builder; */
    public static Object putLong(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        oA2 = api.java.lang.Long.valueOf(arg2);
        ((api.java.util.Map) o0).put(arg1, oA2);
        return self;
    }

    /** putLongArray(Ljava/lang/String;[J)Landroidx/work/Data$Builder; */
    public static Object putLongArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        arg2 = api.androidx.work.Data.convertPrimitiveLongArray(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putString(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/Data$Builder; */
    public static Object putString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** putStringArray(Ljava/lang/String;[Ljava/lang/String;)Landroidx/work/Data$Builder; */
    public static Object putStringArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data$Builder) self).mValues;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }
}
