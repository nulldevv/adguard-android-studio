package lowered.androidx.work;

/** Data.java (androidx.work.Data) */
public final class Data {
    /** Landroidx/work/Data; */
    public static Object EMPTY;
    public static final int MAX_DATA_BYTES = 10240;
    public static String TAG;
    /** Ljava/util/Map; */
    public Object mValues;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "Data";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.Data.TAG = o0;
        o0 = api.androidx.work.Data$Builder.$allocate();
        ((api.androidx.work.Data$Builder) o0).$init();
        o0 = ((api.androidx.work.Data$Builder) o0).build();
        api.androidx.work.Data.EMPTY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Landroidx/work/Data;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        arg1 = ((api.androidx.work.Data) arg1).mValues;
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.androidx.work.Data) self).mValues = o0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.androidx.work.Data) self).mValues = o0;
        return;
    }

    /** convertPrimitiveBooleanArray([Z)[Ljava/lang/Boolean; */
    public static Object convertPrimitiveBooleanArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Boolean[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i1];
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertPrimitiveByteArray([B)[Ljava/lang/Byte; */
    public static Object convertPrimitiveByteArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Byte[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i1];
                    o2 = api.java.lang.Byte.valueOf(i2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertPrimitiveDoubleArray([D)[Ljava/lang/Double; */
    public static Object convertPrimitiveDoubleArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Double[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) arg1)[i1]);
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertPrimitiveFloatArray([F)[Ljava/lang/Float; */
    public static Object convertPrimitiveFloatArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Float[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertPrimitiveIntArray([I)[Ljava/lang/Integer; */
    public static Object convertPrimitiveIntArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Integer[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertPrimitiveLongArray([J)[Ljava/lang/Long; */
    public static Object convertPrimitiveLongArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Long[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    l2 = ((long[]) arg1)[i1];
                    o2 = api.java.lang.Long.valueOf(l2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Byte;)[B */
    public static Object convertToPrimitiveArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new byte[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i2 = ((api.java.lang.Byte) o2).byteValue();
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Double;)[D */
    public static Object convertToPrimitiveArray$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new double[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    ((double[]) o0)[i1] = Double.longBitsToDouble(l2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Float;)[F */
    public static Object convertToPrimitiveArray$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new float[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Integer;)[I */
    public static Object convertToPrimitiveArray$4(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new int[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((int[]) o0)[i1] = i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Long;)[J */
    public static Object convertToPrimitiveArray$5(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new long[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    l2 = ((api.java.lang.Long) o2).longValue();
                    ((long[]) o0)[i1] = l2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** convertToPrimitiveArray([Ljava/lang/Boolean;)[Z */
    public static Object convertToPrimitiveArray$6(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new boolean[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** fromByteArray([B)Landroidx/work/Data; */
    public static Object fromByteArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error in Data#fromByteArray: ";
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 10240;
                    if (i1 > i2) { block = 35; continue; }
                case 1:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o2).$init(arg1);
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    try {
                        o3 = api.java.io.ObjectInputStream.$allocate();
                        ((api.java.io.ObjectInputStream) o3).$init(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 3:
                    try {
                        iA0 = ((api.java.io.ObjectInputStream) o3).readInt();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        if (iA0 <= 0) { block = 10; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.io.ObjectInputStream) o3).readUTF();
                        o5 = ((api.java.io.ObjectInputStream) o3).readObject();
                        ((api.java.util.Map) o1).put(o4, o5);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    iA0 = iA0 + -1;
                    block = 4; continue;
                case 7:
                    arg1 = caughtError;
                    block = 27; continue;
                case 8:
                    arg1 = caughtError;
                    block = 20; continue;
                case 9:
                    arg1 = caughtError;
                    block = 20; continue;
                case 10:
                    try {
                        ((api.java.io.ObjectInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = caughtError;
                    o3 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, arg1);
                case 13:
                    try {
                        ((api.java.io.ByteArrayInputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 26; continue;
                case 15:
                    arg1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                    block = 26; continue;
                case 16:
                    o1 = caughtError;
                    o3 = arg1;
                    arg1 = o1;
                    block = 27; continue;
                case 17:
                    o3 = caughtError;
                case 18:
                    o6 = o3;
                    o3 = arg1;
                    arg1 = o6;
                    block = 20; continue;
                case 19:
                    o3 = caughtError;
                    block = 18; continue;
                case 20:
                    try {
                        o4 = api.androidx.work.Data.TAG;
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o4, o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    if (o3 == null) { block = 25; continue; }
                case 22:
                    try {
                        ((api.java.io.ObjectInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 25; continue;
                case 24:
                    arg1 = caughtError;
                    o3 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, arg1);
                case 25:
                    try {
                        ((api.java.io.ByteArrayInputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 26:
                    arg1 = api.androidx.work.Data.$allocate();
                    ((api.androidx.work.Data) arg1).$init(o1);
                    return arg1;
                case 27:
                    if (o3 == null) { block = 31; continue; }
                case 28:
                    try {
                        ((api.java.io.ObjectInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 31; continue;
                case 30:
                    o1 = caughtError;
                    o3 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, o1);
                case 31:
                    try {
                        ((api.java.io.ByteArrayInputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 32:
                    block = 34; continue;
                case 33:
                    o1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, o1);
                case 34:
                    throw (Throwable) arg1;
                case 35:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Data cannot occupy more than 10240 bytes when serialized";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toByteArrayInternal(Landroidx/work/Data;)[B */
    public static Object toByteArrayInternal(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error in Data#toByteArray: ";
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = api.java.io.ObjectOutputStream.$allocate();
                        ((api.java.io.ObjectOutputStream) o3).$init(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.androidx.work.Data) arg1).size();
                        ((api.java.io.ObjectOutputStream) o3).writeInt(i2);
                        arg1 = ((api.androidx.work.Data) arg1).mValues;
                        arg1 = ((api.java.util.Map) arg1).entrySet();
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o2).getKey();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        ((api.java.io.ObjectOutputStream) o3).writeUTF(o4);
                        o2 = ((api.java.util.Map$Entry) o2).getValue();
                        ((api.java.io.ObjectOutputStream) o3).writeObject(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 3; continue;
                case 6:
                    arg1 = caughtError;
                    o2 = o3;
                    block = 28; continue;
                case 7:
                    arg1 = caughtError;
                    o2 = o3;
                    block = 19; continue;
                case 8:
                    try {
                        ((api.java.io.ObjectOutputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                case 11:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                case 14:
                    iA0 = ((api.java.io.ByteArrayOutputStream) o1).size();
                    i0 = 10240;
                    if (iA0 > i0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                    return arg1;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Data cannot occupy more than 10240 bytes when serialized";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = caughtError;
                    block = 28; continue;
                case 18:
                    arg1 = caughtError;
                case 19:
                    try {
                        o3 = api.androidx.work.Data.TAG;
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, arg1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 20:
                    if (o2 == null) { block = 24; continue; }
                case 21:
                    try {
                        ((api.java.io.ObjectOutputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    block = 24; continue;
                case 23:
                    o2 = caughtError;
                    o3 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, o2);
                case 24:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    o1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, o1);
                case 27:
                    return arg1;
                case 28:
                    if (o2 == null) { block = 32; continue; }
                case 29:
                    try {
                        ((api.java.io.ObjectOutputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 30:
                    block = 32; continue;
                case 31:
                    o2 = caughtError;
                    o3 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o0, o2);
                case 32:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    block = 35; continue;
                case 34:
                    o1 = caughtError;
                    o2 = api.androidx.work.Data.TAG;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, o1);
                case 35:
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.androidx.work.Data.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.work.Data.class);
                    o2 = ((api.androidx.work.Data) self).mValues;
                    o2 = ((api.java.util.Map) o2).keySet();
                    o3 = ((api.androidx.work.Data) arg1).mValues;
                    o3 = ((api.java.util.Map) o3).keySet();
                    i3 = ((api.java.util.Set) o2).$equals(o3);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o2 = ((api.java.util.Set) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.androidx.work.Data) self).mValues;
                    o4 = ((api.java.util.Map) o4).get(o3);
                    o5 = ((api.androidx.work.Data) arg1).mValues;
                    o3 = ((api.java.util.Map) o5).get(o3);
                    if (o4 == null) { block = 18; continue; }
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    block = 18; continue;
                case 12:
                    i5 = (o4 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i5 == 0) { block = 15; continue; }
                case 13:
                    i5 = (o3 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Object[].class);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    i3 = api.java.util.Arrays.deepEquals(o4, o3);
                    block = 16; continue;
                case 15:
                    i3 = ((api.java.lang.Object) o4).$equals(o3);
                case 16:
                    if (i3 != 0) { block = 8; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    if (o4 != o3) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    return i1;
                case 21:
                    return i0;
                case 22:
                    return i1;
            }
        }
    }

    /** getBoolean(Ljava/lang/String;Z)Z */
    public static int getBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
                case 2:
                    return arg2;
            }
        }
    }

    /** getBooleanArray(Ljava/lang/String;)[Z */
    public static Object getBooleanArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getByte(Ljava/lang/String;B)B */
    public static int getByte(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Byte.class);
                    iA1 = ((api.java.lang.Byte) arg1).byteValue();
                    return iA1;
                case 2:
                    return arg2;
            }
        }
    }

    /** getByteArray(Ljava/lang/String;)[B */
    public static Object getByteArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Byte[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Byte[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray$2(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getDouble(Ljava/lang/String;D)D */
    public static double getDouble(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    return Double.longBitsToDouble(lA1);
                case 2:
                    return Double.longBitsToDouble(bits2);
            }
        }
    }

    /** getDoubleArray(Ljava/lang/String;)[D */
    public static Object getDoubleArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Double[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray$3(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getFloat(Ljava/lang/String;F)F */
    public static float getFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    return Float.intBitsToFloat(iA1);
                case 2:
                    return Float.intBitsToFloat(bits2);
            }
        }
    }

    /** getFloatArray(Ljava/lang/String;)[F */
    public static Object getFloatArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Float[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray$4(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getInt(Ljava/lang/String;I)I */
    public static int getInt(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    return iA1;
                case 2:
                    return arg2;
            }
        }
    }

    /** getIntArray(Ljava/lang/String;)[I */
    public static Object getIntArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Integer[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray$5(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getKeyValueMap()Ljava/util/Map; */
    public static Object getKeyValueMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Data) self).mValues;
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** getLong(Ljava/lang/String;J)J */
    public static long getLong(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg1).longValue();
                    return lA1;
                case 2:
                    return arg2;
            }
        }
    }

    /** getLongArray(Ljava/lang/String;)[J */
    public static Object getLongArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.Long[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long[].class);
                    arg1 = api.androidx.work.Data.convertToPrimitiveArray$6(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getStringArray(Ljava/lang/String;)[Ljava/lang/String; */
    public static Object getStringArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    i0 = (arg1 instanceof api.java.lang.String[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasKeyWithValueOfType(Ljava/lang/String;Ljava/lang/Class;)Z */
    public static int hasKeyWithValueOfType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.Data) self).mValues;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    iA1 = ((api.java.lang.Class) arg2).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.Data) self).mValues;
        i0 = ((api.java.util.Map) o0).$hashCode();
        i0 = i0 * 31;
        return i0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.Data) self).mValues;
        i0 = ((api.java.util.Map) o0).size();
        return i0;
    }

    /** toByteArray()[B */
    public static Object toByteArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.Data.toByteArrayInternal(self);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "Data {";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.androidx.work.Data) self).mValues;
                    i1 = ((api.java.util.Map) o1).isEmpty();
                    if (i1 != 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.androidx.work.Data) self).mValues;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o3 = " : ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.androidx.work.Data) self).mValues;
                    o2 = ((api.java.util.Map) o3).get(o2);
                    i3 = (o2 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Object[].class);
                    o2 = api.java.util.Arrays.$toString$2(o2);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 6; continue;
                case 5:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                case 6:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 2; continue;
                case 7:
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
