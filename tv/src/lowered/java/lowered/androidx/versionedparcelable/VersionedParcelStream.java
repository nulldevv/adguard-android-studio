package lowered.androidx.versionedparcelable;

/** VersionedParcelStream.java (androidx.versionedparcelable.VersionedParcelStream) */
public final class VersionedParcelStream {
    public static final int TYPE_BOOLEAN = 5;
    public static final int TYPE_BOOLEAN_ARRAY = 6;
    public static final int TYPE_DOUBLE = 7;
    public static final int TYPE_DOUBLE_ARRAY = 8;
    public static final int TYPE_FLOAT = 13;
    public static final int TYPE_FLOAT_ARRAY = 14;
    public static final int TYPE_INT = 9;
    public static final int TYPE_INT_ARRAY = 10;
    public static final int TYPE_LONG = 11;
    public static final int TYPE_LONG_ARRAY = 12;
    public static final int TYPE_NULL = 0;
    public static final int TYPE_STRING = 3;
    public static final int TYPE_STRING_ARRAY = 4;
    public static final int TYPE_SUB_BUNDLE = 1;
    public static final int TYPE_SUB_PERSISTABLE_BUNDLE = 2;
    /** Ljava/nio/charset/Charset; */
    public static Object UTF_16;
    public int mCount;
    /** Ljava/io/DataInputStream; */
    public Object mCurrentInput;
    /** Ljava/io/DataOutputStream; */
    public Object mCurrentOutput;
    /** Landroidx/versionedparcelable/VersionedParcelStream$FieldBuffer; */
    public Object mFieldBuffer;
    public int mFieldId;
    public int mFieldSize;
    public boolean mIgnoreParcelables;
    /** Ljava/io/DataInputStream; */
    public Object mMasterInput;
    /** Ljava/io/DataOutputStream; */
    public Object mMasterOutput;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-16";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.androidx.versionedparcelable.VersionedParcelStream.UTF_16 = o0;
        return;
    }

    /** <init>(Ljava/io/InputStream;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o3 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o3).$init();
        o4 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o4).$init();
        o5 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o5).$init();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.androidx.versionedparcelable.VersionedParcelStream) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Ljava/io/InputStream;Ljava/io/OutputStream;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).$init(arg3, arg4, arg5);
                    iA3 = 0;
                    arg3 = null;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCount = iA3;
                    iA3 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldId = iA3;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldSize = iA3;
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg4 = api.java.io.DataInputStream.$allocate();
                    arg5 = api.androidx.versionedparcelable.VersionedParcelStream$1.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcelStream$1) arg5).$init(self, arg1);
                    ((api.java.io.DataInputStream) arg4).$init(arg5);
                    block = 3; continue;
                case 2:
                    arg4 = arg3;
                case 3:
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterInput = arg4;
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg3 = api.java.io.DataOutputStream.$allocate();
                    ((api.java.io.DataOutputStream) arg3).$init(arg2);
                case 5:
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterOutput = arg3;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput = arg4;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput = arg3;
                    return;
            }
        }
    }

    /** readObject(ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void readObject(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 0: block = 16; continue;
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 3; continue;
                        case 14: block = 2; continue;
                    }
                case 1:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown type ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(oA1);
                    throw (Throwable) arg2;
                case 2:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readFloatArray();
                    ((api.android.os.Bundle) arg3).putFloatArray(arg2, oA1);
                    block = 17; continue;
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.androidx.versionedparcelable.VersionedParcelStream) self).readFloat());
                    ((api.android.os.Bundle) arg3).putFloat(arg2, Float.intBitsToFloat(arg1));
                    block = 17; continue;
                case 4:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readLongArray();
                    ((api.android.os.BaseBundle) arg3).putLongArray(arg2, oA1);
                    block = 17; continue;
                case 5:
                    l0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readLong();
                    ((api.android.os.BaseBundle) arg3).putLong(arg2, l0);
                    block = 17; continue;
                case 6:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readIntArray();
                    ((api.android.os.BaseBundle) arg3).putIntArray(arg2, oA1);
                    block = 17; continue;
                case 7:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readInt();
                    ((api.android.os.BaseBundle) arg3).putInt(arg2, arg1);
                    block = 17; continue;
                case 8:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readDoubleArray();
                    ((api.android.os.BaseBundle) arg3).putDoubleArray(arg2, oA1);
                    block = 17; continue;
                case 9:
                    l0 = Double.doubleToRawLongBits(((api.androidx.versionedparcelable.VersionedParcelStream) self).readDouble());
                    ((api.android.os.BaseBundle) arg3).putDouble(arg2, Double.longBitsToDouble(l0));
                    block = 17; continue;
                case 10:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBooleanArray();
                    ((api.android.os.BaseBundle) arg3).putBooleanArray(arg2, oA1);
                    block = 17; continue;
                case 11:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readBoolean();
                    ((api.android.os.BaseBundle) arg3).putBoolean(arg2, arg1);
                    block = 17; continue;
                case 12:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = new api.java.lang.String[arg1];
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readArray(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String[].class);
                    ((api.android.os.BaseBundle) arg3).putStringArray(arg2, oA1);
                    block = 17; continue;
                case 13:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readString();
                    ((api.android.os.BaseBundle) arg3).putString(arg2, oA1);
                    block = 17; continue;
                case 14:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readBundle();
                    ((api.android.os.Bundle) arg3).putBundle(arg2, oA1);
                    block = 17; continue;
                case 15:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readBundle();
                    ((api.android.os.Bundle) arg3).putBundle(arg2, oA1);
                    block = 17; continue;
                case 16:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.os.Bundle) arg3).putParcelable(arg2, oA1);
                case 17:
                    return;
            }
        }
    }

    /** writeObject(Ljava/lang/Object;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(iA1);
                    block = 28; continue;
                case 2:
                    i0 = (arg1 instanceof api.android.os.Bundle ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeBundle(arg1);
                    block = 28; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 3;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeString(arg1);
                    block = 28; continue;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.String[] ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 4;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeArray(arg1);
                    block = 28; continue;
                case 8:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeBoolean(iA1);
                    block = 28; continue;
                case 10:
                    i0 = (arg1 instanceof boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = 6;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, boolean[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeBooleanArray(arg1);
                    block = 28; continue;
                case 12:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = 7;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeDouble(Double.longBitsToDouble(l0));
                    block = 28; continue;
                case 14:
                    i0 = (arg1 instanceof double[] ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i0 = 8;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, double[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeDoubleArray(arg1);
                    block = 28; continue;
                case 16:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = 9;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(iA1);
                    block = 28; continue;
                case 18:
                    i0 = (arg1 instanceof int[] ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    i0 = 10;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeIntArray(arg1);
                    block = 28; continue;
                case 20:
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    i0 = 11;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeLong(l0);
                    block = 28; continue;
                case 22:
                    i0 = (arg1 instanceof long[] ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    i0 = 12;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, long[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeLongArray(arg1);
                    block = 28; continue;
                case 24:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    i0 = 13;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeFloat(Float.intBitsToFloat(iA1));
                    block = 28; continue;
                case 26:
                    i0 = (arg1 instanceof float[] ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    i0 = 14;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeInt(i0);
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloatArray(arg1);
                case 28:
                    return;
                case 29:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** closeField()V */
    public static void closeField(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldBuffer;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) o0).mOutput;
                        i0 = ((api.java.io.ByteArrayOutputStream) o0).size();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldBuffer;
                        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) o0).flushField();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldBuffer = o0;
                    block = 7; continue;
                case 6:
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
                case 7:
                    return;
            }
        }
    }

    /** createSubParcel()Landroidx/versionedparcelable/VersionedParcel; */
    public static Object createSubParcel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.androidx.versionedparcelable.VersionedParcelStream.$allocate();
        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
        o2 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
        o3 = ((api.androidx.versionedparcelable.VersionedParcel) self).mReadCache;
        o4 = ((api.androidx.versionedparcelable.VersionedParcel) self).mWriteCache;
        o5 = ((api.androidx.versionedparcelable.VersionedParcel) self).mParcelizerCache;
        o0 = o6;
        ((api.androidx.versionedparcelable.VersionedParcelStream) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** isStream()Z */
    public static int isStream(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** readBoolean()Z */
    public static int readBoolean(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        i0 = ((api.java.io.DataInputStream) o0).readBoolean();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readBundle()Landroid/os/Bundle; */
    public static Object readBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readString();
                    i4 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).readInt();
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).readObject(i4, o3, o1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** readByteArray()[B */
    public static Object readByteArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        i0 = ((api.java.io.DataInputStream) o0).readInt();
                        if (i0 <= 0) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = new byte[i0];
                        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        ((api.java.io.DataInputStream) o1).readFully(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 5:
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readCharSequence()Ljava/lang/CharSequence; */
    public static Object readCharSequence(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** readDouble()D */
    public static double readDouble(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        l0 = Double.doubleToRawLongBits(((api.java.io.DataInputStream) o0).readDouble());
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Double.longBitsToDouble(l0);
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readField(I)Z */
    public static int readField(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldId;
                        if (i1 != arg1) { block = 3; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        arg1 = 1;
                        return arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.lang.String.valueOf$2(i1);
                        o2 = api.java.lang.String.valueOf$2(arg1);
                        i1 = ((api.java.lang.String) o1).compareTo(o2);
                        if (i1 <= 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        return i0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCount;
                        i2 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldSize;
                        if (i1 >= i2) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterInput;
                        i2 = i2 - i1;
                        l1 = (long) i2;
                        ((api.java.io.InputStream) o3).skip(l1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i1 = -1;
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldSize = i1;
                        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterInput;
                        i1 = ((api.java.io.DataInputStream) o1).readInt();
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCount = i0;
                        i2 = 65535;
                        i3 = i1 & i2;
                        if (i3 != i2) { block = 9; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterInput;
                        i3 = ((api.java.io.DataInputStream) o3).readInt();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i1 = i1 >> 16;
                        i1 = i1 & i2;
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldId = i1;
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldSize = i3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 0; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** readFloat()F */
    public static float readFloat(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        i0 = Float.floatToRawIntBits(((api.java.io.DataInputStream) o0).readFloat());
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readInt()I */
    public static int readInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        i0 = ((api.java.io.DataInputStream) o0).readInt();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readLong()J */
    public static long readLong(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        l0 = ((api.java.io.DataInputStream) o0).readLong();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return l0;
                case 2:
                    o0 = caughtError;
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readParcelable()Landroid/os/Parcelable; */
    public static Object readParcelable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** readString()Ljava/lang/String; */
    public static Object readString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        i0 = ((api.java.io.DataInputStream) o0).readInt();
                        if (i0 <= 0) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = new byte[i0];
                        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentInput;
                        ((api.java.io.DataInputStream) o1).readFully(o0);
                        o1 = api.java.lang.String.$allocate();
                        o2 = api.androidx.versionedparcelable.VersionedParcelStream.UTF_16;
                        ((api.java.lang.String) o1).$init(o0, o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 5:
                    o1 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readStrongBinder()Landroid/os/IBinder; */
    public static Object readStrongBinder(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** setOutputField(I)V */
    public static void setOutputField(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        ((api.androidx.versionedparcelable.VersionedParcelStream) self).closeField();
        o0 = api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer.$allocate();
        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mMasterOutput;
        ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) o0).$init(arg1, o1);
        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mFieldBuffer = o0;
        oA1 = ((api.androidx.versionedparcelable.VersionedParcelStream$FieldBuffer) o0).mDataStream;
        ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput = oA1;
        return;
    }

    /** setSerializationFlags(ZZ)V */
    public static void setSerializationFlags(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.versionedparcelable.VersionedParcelStream) self).mIgnoreParcelables = arg2;
                    return;
                case 2:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    oA2 = "Serialization of this object is not allowed";
                    ((api.java.lang.RuntimeException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeBoolean(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeBundle(Landroid/os/Bundle;)V */
    public static void writeBundle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.android.os.BaseBundle) arg1).keySet();
                        o1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i2 = ((api.java.util.Set) o0).size();
                        ((api.java.io.DataOutputStream) o1).writeInt(i2);
                        o0 = ((api.java.util.Set) o0).iterator();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeString(o1);
                        o1 = ((api.android.os.BaseBundle) arg1).get(o1);
                        ((api.androidx.versionedparcelable.VersionedParcelStream) self).writeObject(o1);
                        block = 2; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i0 = -1;
                        ((api.java.io.DataOutputStream) arg1).writeInt(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return;
                case 7:
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeByteArray([B)V */
    public static void writeByteArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.io.DataOutputStream) o0).writeInt(i1);
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.OutputStream) o0).write(arg1);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i0 = -1;
                        ((api.java.io.DataOutputStream) arg1).writeInt(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return;
                case 5:
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeByteArray([BII)V */
    public static void writeByteArray$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeInt(arg3);
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).write(arg1, arg2, arg3);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        arg2 = -1;
                        ((api.java.io.DataOutputStream) arg1).writeInt(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return;
                case 5:
                    oA2 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** writeCharSequence(Ljava/lang/CharSequence;)V */
    public static void writeCharSequence(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mIgnoreParcelables;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "CharSequence cannot be written to an OutputStream";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeDouble(D)V */
    public static void writeDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeDouble(Double.longBitsToDouble(bits1));
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** writeFloat(F)V */
    public static void writeFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeFloat(Float.intBitsToFloat(bits1));
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeInt(I)V */
    public static void writeInt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeInt(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeLong(J)V */
    public static void writeLong(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.DataOutputStream) o0).writeLong(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** writeParcelable(Landroid/os/Parcelable;)V */
    public static void writeParcelable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mIgnoreParcelables;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Parcelables cannot be written to an OutputStream";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeString(Ljava/lang/String;)V */
    public static void writeString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        o0 = api.androidx.versionedparcelable.VersionedParcelStream.UTF_16;
                        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.io.DataOutputStream) o0).writeInt(i1);
                        o0 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        ((api.java.io.OutputStream) o0).write(arg1);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mCurrentOutput;
                        i0 = -1;
                        ((api.java.io.DataOutputStream) arg1).writeInt(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return;
                case 5:
                    o0 = api.androidx.versionedparcelable.VersionedParcel$ParcelException.$allocate();
                    ((api.androidx.versionedparcelable.VersionedParcel$ParcelException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeStrongBinder(Landroid/os/IBinder;)V */
    public static void writeStrongBinder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mIgnoreParcelables;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Binders cannot be written to an OutputStream";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeStrongInterface(Landroid/os/IInterface;)V */
    public static void writeStrongInterface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcelStream) self).mIgnoreParcelables;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Binders cannot be written to an OutputStream";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
