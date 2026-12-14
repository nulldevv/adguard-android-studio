package lowered.androidx.versionedparcelable;

/** androidx.versionedparcelable.VersionedParcelParcel */
public final class VersionedParcelParcel {
    public static final boolean DEBUG = false;
    public static final String TAG = "VersionedParcelParcel";
    public int mCurrentField;
    public int mEnd;
    public int mFieldId;
    public int mNextRead;
    public int mOffset;
    /** Landroid/os/Parcel; */
    public Object mParcel;
    /** Landroid/util/SparseIntArray; */
    public Object mPositionLookup;
    public String mPrefix;

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0;
        i2 = ((api.android.os.Parcel) arg1).dataPosition();
        i3 = ((api.android.os.Parcel) arg1).dataSize();
        o5 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o5).$init();
        o6 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o6).$init();
        o7 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o7).$init();
        o4 = "";
        o0 = self;
        o1 = arg1;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) o0).$init(o1, i2, i3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Landroid/os/Parcel;IILjava/lang/String;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA5 = 0;
        ((api.androidx.versionedparcelable.VersionedParcel) self).$init(arg5, arg6, arg7);
        arg5 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) arg5).$init();
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mPositionLookup = arg5;
        iA5 = -1;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mCurrentField = iA5;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mFieldId = iA5;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel = arg1;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mOffset = arg2;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mEnd = arg3;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead = arg2;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mPrefix = arg4;
        return;
    }

    /** closeField()V */
    public static void closeField(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mCurrentField;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mPositionLookup;
                    i0 = ((api.android.util.SparseIntArray) o1).get(i0);
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i1 = ((api.android.os.Parcel) o1).dataPosition();
                    i2 = i1 - i0;
                    o3 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o3).setDataPosition(i0);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o0).writeInt(i2);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o0).setDataPosition(i1);
                case 2:
                    return;
            }
        }
    }

    /** createSubParcel()Landroidx/versionedparcelable/VersionedParcel; */
    public static Object createSubParcel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.androidx.versionedparcelable.VersionedParcelParcel.$allocate();
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i2 = ((api.android.os.Parcel) o1).dataPosition();
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead;
                    i3 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mOffset;
                    if (i0 != i3) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mEnd;
                case 2:
                    i3 = i0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o4 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mPrefix;
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = "  ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o0).$toString();
                    o5 = ((api.androidx.versionedparcelable.VersionedParcel) self).mReadCache;
                    o6 = ((api.androidx.versionedparcelable.VersionedParcel) self).mWriteCache;
                    o7 = ((api.androidx.versionedparcelable.VersionedParcel) self).mParcelizerCache;
                    o0 = o8;
                    ((api.androidx.versionedparcelable.VersionedParcelParcel) o0).$init(o1, i2, i3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** readBoolean()Z */
    public static int readBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i0 = ((api.android.os.Parcel) o0).readInt();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** readBundle()Landroid/os/Bundle; */
    public static Object readBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getClassLoader();
        o0 = ((api.android.os.Parcel) o0).readBundle(o1);
        return o0;
    }

    /** readByteArray()[B */
    public static Object readByteArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i0 = ((api.android.os.Parcel) o0).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = new byte[i0];
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o1).readByteArray(o0);
                    return o0;
            }
        }
    }

    /** readCharSequence()Ljava/lang/CharSequence; */
    public static Object readCharSequence(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
        o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
        return o0;
    }

    /** readDouble()D */
    public static double readDouble(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        l0 = Double.doubleToRawLongBits(((api.android.os.Parcel) o0).readDouble());
        return Double.longBitsToDouble(l0);
    }

    /** readField(I)Z */
    public static int readField(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mEnd;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 >= i1) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mFieldId;
                    if (i0 != arg1) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    o0 = api.java.lang.String.valueOf$2(i0);
                    o1 = api.java.lang.String.valueOf$2(arg1);
                    i0 = ((api.java.lang.String) o0).compareTo(o1);
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead;
                    ((api.android.os.Parcel) o0).setDataPosition(i1);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i0 = ((api.android.os.Parcel) o0).readInt();
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i1 = ((api.android.os.Parcel) o1).readInt();
                    ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mFieldId = i1;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead;
                    i1 = i1 + i0;
                    ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mNextRead = i1;
                    block = 0; continue;
                case 6:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mFieldId;
                    if (i0 != arg1) { block = 8; continue; }
                case 7:
                    i2 = i3;
                case 8:
                    return i2;
            }
        }
    }

    /** readFloat()F */
    public static float readFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        i0 = Float.floatToRawIntBits(((api.android.os.Parcel) o0).readFloat());
        return Float.intBitsToFloat(i0);
    }

    /** readInt()I */
    public static int readInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        i0 = ((api.android.os.Parcel) o0).readInt();
        return i0;
    }

    /** readLong()J */
    public static long readLong(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        l0 = ((api.android.os.Parcel) o0).readLong();
        return l0;
    }

    /** readParcelable()Landroid/os/Parcelable; */
    public static Object readParcelable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getClassLoader();
        o0 = ((api.android.os.Parcel) o0).readParcelable(o1);
        return o0;
    }

    /** readString()Ljava/lang/String; */
    public static Object readString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        o0 = ((api.android.os.Parcel) o0).readString();
        return o0;
    }

    /** readStrongBinder()Landroid/os/IBinder; */
    public static Object readStrongBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        o0 = ((api.android.os.Parcel) o0).readStrongBinder();
        return o0;
    }

    /** setOutputField(I)V */
    public static void setOutputField(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).closeField();
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mCurrentField = arg1;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mPositionLookup;
        o1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        i1 = ((api.android.os.Parcel) o1).dataPosition();
        ((api.android.util.SparseIntArray) o0).put(arg1, i1);
        i0 = 0;
        o0 = null;
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).writeInt(i0);
        ((api.androidx.versionedparcelable.VersionedParcelParcel) self).writeInt(arg1);
        return;
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeInt(arg1);
        return;
    }

    /** writeBundle(Landroid/os/Bundle;)V */
    public static void writeBundle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeBundle(arg1);
        return;
    }

    /** writeByteArray([B)V */
    public static void writeByteArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.android.os.Parcel) o0).writeInt(i1);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o0).writeByteArray(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i0 = -1;
                    ((api.android.os.Parcel) arg1).writeInt(i0);
                case 3:
                    return;
            }
        }
    }

    /** writeByteArray([BII)V */
    public static void writeByteArray$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.android.os.Parcel) o0).writeInt(i1);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    ((api.android.os.Parcel) o0).writeByteArray(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
                    arg2 = -1;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                case 3:
                    return;
            }
        }
    }

    /** writeCharSequence(Ljava/lang/CharSequence;)V */
    public static void writeCharSequence(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        i1 = 0;
        o1 = null;
        api.android.text.TextUtils.writeToParcel(arg1, o0, i1);
        return;
    }

    /** writeDouble(D)V */
    public static void writeDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeDouble(Double.longBitsToDouble(bits1));
        return;
    }

    /** writeFloat(F)V */
    public static void writeFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeFloat(Float.intBitsToFloat(bits1));
        return;
    }

    /** writeInt(I)V */
    public static void writeInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeInt(arg1);
        return;
    }

    /** writeLong(J)V */
    public static void writeLong(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeLong(arg1);
        return;
    }

    /** writeParcelable(Landroid/os/Parcelable;)V */
    public static void writeParcelable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        i1 = 0;
        o1 = null;
        ((api.android.os.Parcel) o0).writeParcelable(arg1, i1);
        return;
    }

    /** writeString(Ljava/lang/String;)V */
    public static void writeString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeString(arg1);
        return;
    }

    /** writeStrongBinder(Landroid/os/IBinder;)V */
    public static void writeStrongBinder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeStrongBinder(arg1);
        return;
    }

    /** writeStrongInterface(Landroid/os/IInterface;)V */
    public static void writeStrongInterface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.versionedparcelable.VersionedParcelParcel) self).mParcel;
        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
        return;
    }
}
