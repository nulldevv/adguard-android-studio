package lowered.androidx.versionedparcelable;

/** VersionedParcel.java (androidx.versionedparcelable.VersionedParcel) */
public abstract class VersionedParcel {
    public static final int EX_BAD_PARCELABLE = -2;
    public static final int EX_ILLEGAL_ARGUMENT = -3;
    public static final int EX_ILLEGAL_STATE = -5;
    public static final int EX_NETWORK_MAIN_THREAD = -6;
    public static final int EX_NULL_POINTER = -4;
    public static final int EX_PARCELABLE = -9;
    public static final int EX_SECURITY = -1;
    public static final int EX_UNSUPPORTED_OPERATION = -7;
    public static final String TAG = "VersionedParcel";
    public static final int TYPE_BINDER = 5;
    public static final int TYPE_FLOAT = 8;
    public static final int TYPE_INTEGER = 7;
    public static final int TYPE_PARCELABLE = 2;
    public static final int TYPE_SERIALIZABLE = 3;
    public static final int TYPE_STRING = 4;
    public static final int TYPE_VERSIONED_PARCELABLE = 1;
    /** Landroidx/collection/ArrayMap; */
    public Object mParcelizerCache;
    /** Landroidx/collection/ArrayMap; */
    public Object mReadCache;
    /** Landroidx/collection/ArrayMap; */
    public Object mWriteCache;

    /** closeField()V */
    public abstract void closeField();

    /** createSubParcel()Landroidx/versionedparcelable/VersionedParcel; */
    public abstract Object createSubParcel();

    /** readBoolean()Z */
    public abstract boolean readBoolean$();

    /** readBundle()Landroid/os/Bundle; */
    public abstract Object readBundle$();

    /** readByteArray()[B */
    public abstract byte[] readByteArray$();

    /** readCharSequence()Ljava/lang/CharSequence; */
    public abstract Object readCharSequence$();

    /** readDouble()D */
    public abstract double readDouble$();

    /** readField(I)Z */
    public abstract boolean readField(int arg1);

    /** readFloat()F */
    public abstract float readFloat$();

    /** readInt()I */
    public abstract int readInt$();

    /** readLong()J */
    public abstract long readLong$();

    /** readParcelable()Landroid/os/Parcelable; */
    public abstract Object readParcelable$();

    /** readString()Ljava/lang/String; */
    public abstract String readString$();

    /** readStrongBinder()Landroid/os/IBinder; */
    public abstract Object readStrongBinder$();

    /** setOutputField(I)V */
    public abstract void setOutputField(int arg1);

    /** writeBoolean(Z)V */
    public abstract void writeBoolean$(boolean arg1);

    /** writeBundle(Landroid/os/Bundle;)V */
    public abstract void writeBundle$(Object arg1);

    /** writeByteArray([B)V */
    public abstract void writeByteArray$(byte[] arg1);

    /** writeByteArray([BII)V */
    public abstract void writeByteArray$$(byte[] arg1, int arg2, int arg3);

    /** writeCharSequence(Ljava/lang/CharSequence;)V */
    public abstract void writeCharSequence$(Object arg1);

    /** writeDouble(D)V */
    public abstract void writeDouble$(double arg1);

    /** writeFloat(F)V */
    public abstract void writeFloat$(float arg1);

    /** writeInt(I)V */
    public abstract void writeInt$(int arg1);

    /** writeLong(J)V */
    public abstract void writeLong$(long arg1);

    /** writeParcelable(Landroid/os/Parcelable;)V */
    public abstract void writeParcelable$(Object arg1);

    /** writeString(Ljava/lang/String;)V */
    public abstract void writeString$(String arg1);

    /** writeStrongBinder(Landroid/os/IBinder;)V */
    public abstract void writeStrongBinder$(Object arg1);

    /** writeStrongInterface(Landroid/os/IInterface;)V */
    public abstract void writeStrongInterface$(Object arg1);

    /** <init>(Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.versionedparcelable.VersionedParcel) self).mReadCache = arg1;
        ((api.androidx.versionedparcelable.VersionedParcel) self).mWriteCache = arg2;
        ((api.androidx.versionedparcelable.VersionedParcel) self).mParcelizerCache = arg3;
        return;
    }

    /** createException(ILjava/lang/String;)Ljava/lang/Exception; */
    public static Object createException(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case -9: block = 9; continue;
                        case -8: block = 1; continue;
                        case -7: block = 8; continue;
                        case -6: block = 7; continue;
                        case -5: block = 6; continue;
                        case -4: block = 5; continue;
                        case -3: block = 4; continue;
                        case -2: block = 3; continue;
                        case -1: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown exception code: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " msg ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(oA1);
                    return o0;
                case 2:
                    oA1 = api.java.lang.SecurityException.$allocate();
                    ((api.java.lang.SecurityException) oA1).$init(arg2);
                    return oA1;
                case 3:
                    oA1 = api.android.os.BadParcelableException.$allocate();
                    ((api.android.os.BadParcelableException) oA1).$init(arg2);
                    return oA1;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    return oA1;
                case 5:
                    oA1 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) oA1).$init(arg2);
                    return oA1;
                case 6:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    return oA1;
                case 7:
                    oA1 = api.android.os.NetworkOnMainThreadException.$allocate();
                    ((api.android.os.NetworkOnMainThreadException) oA1).$init();
                    return oA1;
                case 8:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(arg2);
                    return oA1;
                case 9:
                    oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readParcelable();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Exception.class);
                    return oA1;
            }
        }
    }

    /** findParcelClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object findParcelClass(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).mParcelizerCache;
                    o1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Class) arg1).getPackage();
                    o0 = ((api.java.lang.Package) o0).getName();
                    o1 = ((api.java.lang.Class) arg1).getSimpleName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "%s.%sParcelizer";
                    o0 = api.java.lang.String.format(o1, o0);
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.java.lang.Class) arg1).getClassLoader();
                    o0 = api.java.lang.Class.forName(o0, i1, o2);
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).mParcelizerCache;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getReadMethod(Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object getReadMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).mReadCache;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    api.java.lang.System.currentTimeMillis();
                    i0 = 1;
                    o1 = api.androidx.versionedparcelable.VersionedParcel.class;
                    o2 = ((api.java.lang.Class) o1).getClassLoader();
                    o0 = api.java.lang.Class.forName(arg1, i0, o2);
                    o2 = "read";
                    o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                    o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o1);
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).mReadCache;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getRootCause(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object getRootCause(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 2:
                    return arg1;
            }
        }
    }

    /** getType(Ljava/lang/Object;)I */
    public static int getType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 4;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.android.os.Parcelable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 2;
                    return iA1;
                case 4:
                    i0 = (arg1 instanceof api.androidx.versionedparcelable.VersionedParcelable ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i0 = (arg1 instanceof api.java.io.Serializable ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    return iA1;
                case 8:
                    i0 = (arg1 instanceof api.android.os.IBinder ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 5;
                    return iA1;
                case 10:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA1 = 7;
                    return iA1;
                case 12:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA1 = 8;
                    return iA1;
                case 14:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " cannot be VersionedParcelled";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getWriteMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object getWriteMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).mWriteCache;
                    o1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).findParcelClass(arg1);
                    api.java.lang.System.currentTimeMillis();
                    o1 = api.androidx.versionedparcelable.VersionedParcel.class;
                    o1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o1};
                    o2 = "write";
                    o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o1);
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).mWriteCache;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** readCollection(Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object readCollection(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    i1 = 0;
                    o1 = null;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    if (i0 == 0) { block = 21; continue; }
                case 3:
                    i2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = 1;
                    if (i2 == i1) { block = 19; continue; }
                case 6:
                    i1 = 2;
                    if (i2 == i1) { block = 17; continue; }
                case 7:
                    i1 = 3;
                    if (i2 == i1) { block = 15; continue; }
                case 8:
                    i1 = 4;
                    if (i2 == i1) { block = 13; continue; }
                case 9:
                    i1 = 5;
                    if (i2 == i1) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    if (i0 <= 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readStrongBinder();
                    ((api.java.util.Collection) arg1).add(o1);
                    i0 = i0 + -1;
                    block = 11; continue;
                case 13:
                    if (i0 <= 0) { block = 21; continue; }
                case 14:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    ((api.java.util.Collection) arg1).add(o1);
                    i0 = i0 + -1;
                    block = 13; continue;
                case 15:
                    if (i0 <= 0) { block = 21; continue; }
                case 16:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readSerializable();
                    ((api.java.util.Collection) arg1).add(o1);
                    i0 = i0 + -1;
                    block = 15; continue;
                case 17:
                    if (i0 <= 0) { block = 21; continue; }
                case 18:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readParcelable();
                    ((api.java.util.Collection) arg1).add(o1);
                    i0 = i0 + -1;
                    block = 17; continue;
                case 19:
                    if (i0 <= 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readVersionedParcelable();
                    ((api.java.util.Collection) arg1).add(o1);
                    i0 = i0 + -1;
                    block = 19; continue;
                case 21:
                    return arg1;
            }
        }
    }

    /** readException(ILjava/lang/String;)Ljava/lang/Exception; */
    public static Object readException(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).createException(arg1, arg2);
        return oA1;
    }

    /** readExceptionCode()I */
    public static int readExceptionCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
        return i0;
    }

    /** writeCollection(Ljava/util/Collection;)V */
    public static void writeCollection(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                    return;
                case 2:
                    i0 = ((api.java.util.Collection) arg1).size();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    if (i0 <= 0) { block = 26; continue; }
                case 3:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).getType(o0);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    switch (i0) {
                        case 1: block = 23; continue;
                        case 2: block = 20; continue;
                        case 3: block = 17; continue;
                        case 4: block = 14; continue;
                        case 5: block = 11; continue;
                        case 6: block = 4; continue;
                        case 7: block = 8; continue;
                        case 8: block = 5; continue;
                    }
                case 4:
                    block = 26; continue;
                case 5:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloat(Float.intBitsToFloat(i0));
                    block = 6; continue;
                case 8:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    block = 9; continue;
                case 11:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 12:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 13:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.os.IBinder.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeStrongBinder(o0);
                    block = 12; continue;
                case 14:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(o0);
                    block = 15; continue;
                case 17:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 18:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 19:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.io.Serializable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeSerializable(o0);
                    block = 18; continue;
                case 20:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 21:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 22:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeParcelable(o0);
                    block = 21; continue;
                case 23:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 24:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.versionedparcelable.VersionedParcelable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeVersionedParcelable(o0);
                    block = 24; continue;
                case 26:
                    return;
            }
        }
    }

    /** writeCollection(Ljava/util/Collection;I)V */
    public static void writeCollection$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeCollection(arg1);
        return;
    }

    /** writeSerializable(Ljava/io/Serializable;)V */
    public static void writeSerializable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(arg1);
                    return;
                case 2:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(o0);
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                case 3:
                    try {
                        o2 = api.java.io.ObjectOutputStream.$allocate();
                        ((api.java.io.ObjectOutputStream) o2).$init(o1);
                        ((api.java.io.ObjectOutputStream) o2).writeObject(arg1);
                        ((api.java.io.ObjectOutputStream) o2).close();
                        arg1 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                        ((api.androidx.versionedparcelable.VersionedParcel) self).writeByteArray(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    arg1 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "VersionedParcelable encountered IOException writing serializable object (name = ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(o0, arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** writeVersionedParcelableCreator(Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void writeVersionedParcelableCreator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).findParcelClass(o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(arg1);
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " does not have a Parcelizer";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** isStream()Z */
    public static int isStream(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** readArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object readArray(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    i1 = 0;
                    o1 = null;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i0);
                    if (i0 == 0) { block = 21; continue; }
                case 3:
                    i3 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = 1;
                    if (i3 == i1) { block = 19; continue; }
                case 6:
                    i1 = 2;
                    if (i3 == i1) { block = 17; continue; }
                case 7:
                    i1 = 3;
                    if (i3 == i1) { block = 15; continue; }
                case 8:
                    i1 = 4;
                    if (i3 == i1) { block = 13; continue; }
                case 9:
                    i1 = 5;
                    if (i3 == i1) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    if (i0 <= 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readStrongBinder();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i0 = i0 + -1;
                    block = 11; continue;
                case 13:
                    if (i0 <= 0) { block = 21; continue; }
                case 14:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i0 = i0 + -1;
                    block = 13; continue;
                case 15:
                    if (i0 <= 0) { block = 21; continue; }
                case 16:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readSerializable();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i0 = i0 + -1;
                    block = 15; continue;
                case 17:
                    if (i0 <= 0) { block = 21; continue; }
                case 18:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readParcelable();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i0 = i0 + -1;
                    block = 17; continue;
                case 19:
                    if (i0 <= 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readVersionedParcelable();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i0 = i0 + -1;
                    block = 19; continue;
                case 21:
                    arg1 = ((api.java.util.ArrayList) o2).toArray(arg1);
                    return arg1;
            }
        }
    }

    /** readArray([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object readArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readArray(arg1);
                    return arg1;
            }
        }
    }

    /** readBoolean(ZI)Z */
    public static int readBoolean(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBoolean();
                    return arg1;
            }
        }
    }

    /** readBooleanArray()[Z */
    public static Object readBooleanArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = new boolean[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 8; continue; }
                case 4:
                    i4 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i4 = 1;
                    block = 7; continue;
                case 6:
                    i4 = i2;
                case 7:
                    ((byte[]) o1)[i3] = (byte) i4;
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** readBooleanArray([ZI)[Z */
    public static Object readBooleanArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBooleanArray();
                    return arg1;
            }
        }
    }

    /** readBundle(Landroid/os/Bundle;I)Landroid/os/Bundle; */
    public static Object readBundle(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBundle();
                    return arg1;
            }
        }
    }

    /** readByte(BI)B */
    public static int readByte(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    arg1 = arg1 & 255;
                    arg1 = (byte) arg1;
                    return arg1;
            }
        }
    }

    /** readByteArray([BI)[B */
    public static Object readByteArray(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readByteArray();
                    return arg1;
            }
        }
    }

    /** readCharArray([CI)[C */
    public static Object readCharArray(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    oA2 = new char[iA1];
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 >= iA1) { block = 7; continue; }
                case 6:
                    i1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    i1 = (char) i1;
                    ((char[]) oA2)[i0] = (char) i1;
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return oA2;
            }
        }
    }

    /** readCharSequence(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence; */
    public static Object readCharSequence(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readCharSequence();
                    return arg1;
            }
        }
    }

    /** readDouble(DI)D */
    public static double readDouble(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(bits1);
                case 2:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.versionedparcelable.VersionedParcel) self).readDouble());
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** readDoubleArray()[D */
    public static Object readDoubleArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = new double[i0];
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    l3 = Double.doubleToRawLongBits(((api.androidx.versionedparcelable.VersionedParcel) self).readDouble());
                    ((double[]) o1)[i2] = Double.longBitsToDouble(l3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** readDoubleArray([DI)[D */
    public static Object readDoubleArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readDoubleArray();
                    return arg1;
            }
        }
    }

    /** readException(Ljava/lang/Exception;I)Ljava/lang/Exception; */
    public static Object readException$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readExceptionCode();
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readException(arg2, arg1);
                case 4:
                    return arg1;
            }
        }
    }

    /** readFloat(FI)F */
    public static float readFloat(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(bits1);
                case 2:
                    bits1 = Float.floatToRawIntBits(((api.androidx.versionedparcelable.VersionedParcel) self).readFloat());
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** readFloatArray()[F */
    public static Object readFloatArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = new float[i0];
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    i3 = Float.floatToRawIntBits(((api.androidx.versionedparcelable.VersionedParcel) self).readFloat());
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** readFloatArray([FI)[F */
    public static Object readFloatArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readFloatArray();
                    return arg1;
            }
        }
    }

    /** readFromParcel(Ljava/lang/String;Landroidx/versionedparcelable/VersionedParcel;)Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object readFromParcel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).getReadMethod(arg1);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        i0 = 0;
                        o0 = null;
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(o0, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.versionedparcelable.VersionedParcelable.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 6; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    arg1 = caughtError;
                    block = 11; continue;
                case 6:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered ClassNotFoundException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 7:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered NoSuchMethodException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg2 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    iA2 = (arg2 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 10:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered InvocationTargetException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered IllegalAccessException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** readInt(II)I */
    public static int readInt(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    return arg1;
            }
        }
    }

    /** readIntArray()[I */
    public static Object readIntArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = new int[i0];
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    ((int[]) o1)[i2] = i3;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** readIntArray([II)[I */
    public static Object readIntArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readIntArray();
                    return arg1;
            }
        }
    }

    /** readList(Ljava/util/List;I)Ljava/util/List; */
    public static Object readList(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readCollection(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
            }
        }
    }

    /** readLong(JI)J */
    public static long readLong(Object self, long arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readLong();
                    return arg1;
            }
        }
    }

    /** readLongArray()[J */
    public static Object readLongArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = new long[i0];
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    l3 = ((api.androidx.versionedparcelable.VersionedParcel) self).readLong();
                    ((long[]) o1)[i2] = l3;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** readLongArray([JI)[J */
    public static Object readLongArray$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readLongArray();
                    return arg1;
            }
        }
    }

    /** readMap(Ljava/util/Map;I)Ljava/util/Map; */
    public static Object readMap(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    oA2 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) oA2).$init();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return oA2;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).readCollection(o0);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).readCollection(o1);
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= iA1) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o4 = ((api.java.util.List) o1).get(i2);
                    ((api.java.util.Map) oA2).put(o3, o4);
                    i2 = i2 + 1;
                    block = 7; continue;
                case 9:
                    return oA2;
            }
        }
    }

    /** readParcelable(Landroid/os/Parcelable;I)Landroid/os/Parcelable; */
    public static Object readParcelable(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readParcelable();
                    return arg1;
            }
        }
    }

    /** readSerializable()Ljava/io/Serializable; */
    public static Object readSerializable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ")";
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readByteArray();
                    o3 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o3).$init(o2);
                case 3:
                    try {
                        o2 = api.androidx.versionedparcelable.VersionedParcel$1.$allocate();
                        ((api.androidx.versionedparcelable.VersionedParcel$1) o2).$init(self, o3);
                        o2 = ((api.java.io.ObjectInputStream) o2).readObject();
                        o2 = bridge.Runtime.cast(o2, api.java.io.Serializable.class);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o2;
                case 5:
                    o2 = caughtError;
                    block = 7; continue;
                case 6:
                    o2 = caughtError;
                    block = 8; continue;
                case 7:
                    o3 = api.java.lang.RuntimeException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.RuntimeException) o3).$init(o0, o2);
                    throw (Throwable) o3;
                case 8:
                    o3 = api.java.lang.RuntimeException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "VersionedParcelable encountered IOException reading a Serializable object (name = ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.RuntimeException) o3).$init(o0, o2);
                    throw (Throwable) o3;
            }
        }
    }

    /** readSet(Ljava/util/Set;I)Ljava/util/Set; */
    public static Object readSet(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) arg1).$init();
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readCollection(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    return arg1;
            }
        }
    }

    /** readSize(Landroid/util/Size;I)Landroid/util/Size; */
    public static Object readSize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBoolean();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    o0 = api.android.util.Size.$allocate();
                    ((api.android.util.Size) o0).$init(iA1, arg2);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** readSizeF(Landroid/util/SizeF;I)Landroid/util/SizeF; */
    public static Object readSizeF(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBoolean();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.versionedparcelable.VersionedParcel) self).readFloat());
                    arg2 = Float.floatToRawIntBits(((api.androidx.versionedparcelable.VersionedParcel) self).readFloat());
                    o0 = api.android.util.SizeF.$allocate();
                    ((api.android.util.SizeF) o0).$init(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg2));
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** readSparseBooleanArray(Landroid/util/SparseBooleanArray;I)Landroid/util/SparseBooleanArray; */
    public static Object readSparseBooleanArray(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    oA2 = api.android.util.SparseBooleanArray.$allocate();
                    ((api.android.util.SparseBooleanArray) oA2).$init(iA1);
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 >= iA1) { block = 7; continue; }
                case 6:
                    i1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readInt();
                    i2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readBoolean();
                    ((api.android.util.SparseBooleanArray) oA2).put(i1, i2);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return oA2;
            }
        }
    }

    /** readString(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object readString(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    return arg1;
            }
        }
    }

    /** readStrongBinder(Landroid/os/IBinder;I)Landroid/os/IBinder; */
    public static Object readStrongBinder(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readStrongBinder();
                    return arg1;
            }
        }
    }

    /** readVersionedParcelable()Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object readVersionedParcelable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readString();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.androidx.versionedparcelable.VersionedParcel) self).createSubParcel();
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).readFromParcel(o0, o1);
                    return o0;
            }
        }
    }

    /** readVersionedParcelable(Landroidx/versionedparcelable/VersionedParcelable;I)Landroidx/versionedparcelable/VersionedParcelable; */
    public static Object readVersionedParcelable$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.versionedparcelable.VersionedParcel) self).readField(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.versionedparcelable.VersionedParcel) self).readVersionedParcelable();
                    return arg1;
            }
        }
    }

    /** setSerializationFlags(ZZ)V */
    public static void setSerializationFlags(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** writeArray([Ljava/lang/Object;)V */
    public static void writeArray(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    if (i0 <= 0) { block = 19; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) arg1)[i1];
                    i2 = ((api.androidx.versionedparcelable.VersionedParcel) self).getType(o2);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i2);
                    i3 = 1;
                    if (i2 == i3) { block = 17; continue; }
                case 4:
                    i3 = 2;
                    if (i2 == i3) { block = 15; continue; }
                case 5:
                    i3 = 3;
                    if (i2 == i3) { block = 13; continue; }
                case 6:
                    i3 = 4;
                    if (i2 == i3) { block = 11; continue; }
                case 7:
                    i3 = 5;
                    if (i2 == i3) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    if (i1 >= i0) { block = 19; continue; }
                case 10:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.android.os.IBinder.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeStrongBinder(o2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    if (i1 >= i0) { block = 19; continue; }
                case 12:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(o2);
                    i1 = i1 + 1;
                    block = 11; continue;
                case 13:
                    if (i1 >= i0) { block = 19; continue; }
                case 14:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.java.io.Serializable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeSerializable(o2);
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    if (i1 >= i0) { block = 19; continue; }
                case 16:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.android.os.Parcelable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeParcelable(o2);
                    i1 = i1 + 1;
                    block = 15; continue;
                case 17:
                    if (i1 >= i0) { block = 19; continue; }
                case 18:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.androidx.versionedparcelable.VersionedParcelable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeVersionedParcelable(o2);
                    i1 = i1 + 1;
                    block = 17; continue;
                case 19:
                    return;
            }
        }
    }

    /** writeArray([Ljava/lang/Object;I)V */
    public static void writeArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeArray(arg1);
        return;
    }

    /** writeBoolean(ZI)V */
    public static void writeBoolean(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeBoolean(arg1);
        return;
    }

    /** writeBooleanArray([Z)V */
    public static void writeBooleanArray(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    i2 = ((byte[]) arg1)[i1];
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeBooleanArray([ZI)V */
    public static void writeBooleanArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeBooleanArray(arg1);
        return;
    }

    /** writeBundle(Landroid/os/Bundle;I)V */
    public static void writeBundle(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeBundle(arg1);
        return;
    }

    /** writeByte(BI)V */
    public static void writeByte(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg1);
        return;
    }

    /** writeByteArray([BI)V */
    public static void writeByteArray(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeByteArray(arg1);
        return;
    }

    /** writeByteArray([BIII)V */
    public static void writeByteArray$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg4);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeByteArray(arg1, arg2, arg3);
        return;
    }

    /** writeCharArray([CI)V */
    public static void writeCharArray(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg2);
                    i0 = 0;
                    o0 = null;
                case 2:
                    if (i0 >= arg2) { block = 5; continue; }
                case 3:
                    i1 = ((char[]) arg1)[i0];
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i1);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeCharSequence(Ljava/lang/CharSequence;I)V */
    public static void writeCharSequence(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeCharSequence(arg1);
        return;
    }

    /** writeDouble(DI)V */
    public static void writeDouble(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeDouble(Double.longBitsToDouble(bits1));
        return;
    }

    /** writeDoubleArray([D)V */
    public static void writeDoubleArray(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    l2 = Double.doubleToRawLongBits(((double[]) arg1)[i1]);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeDouble(Double.longBitsToDouble(l2));
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeDoubleArray([DI)V */
    public static void writeDoubleArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeDoubleArray(arg1);
        return;
    }

    /** writeException(Ljava/lang/Exception;I)V */
    public static void writeException(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeNoException();
                    return;
                case 2:
                    arg2 = (arg1 instanceof api.android.os.Parcelable ? 1 : 0);
                    i0 = -9;
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    oA2 = ((api.java.lang.Object) arg1).$getClass();
                    oA2 = ((api.java.lang.Class) oA2).getClassLoader();
                    o1 = api.android.os.Parcelable.class;
                    o1 = ((api.java.lang.Class) o1).getClassLoader();
                    if (oA2 != o1) { block = 5; continue; }
                case 4:
                    arg2 = i0;
                    block = 20; continue;
                case 5:
                    arg2 = (arg1 instanceof api.java.lang.SecurityException ? 1 : 0);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = -1;
                    block = 20; continue;
                case 7:
                    arg2 = (arg1 instanceof api.android.os.BadParcelableException ? 1 : 0);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    arg2 = -2;
                    block = 20; continue;
                case 9:
                    arg2 = (arg1 instanceof api.java.lang.IllegalArgumentException ? 1 : 0);
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    arg2 = -3;
                    block = 20; continue;
                case 11:
                    arg2 = (arg1 instanceof api.java.lang.NullPointerException ? 1 : 0);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    arg2 = -4;
                    block = 20; continue;
                case 13:
                    arg2 = (arg1 instanceof api.java.lang.IllegalStateException ? 1 : 0);
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    arg2 = -5;
                    block = 20; continue;
                case 15:
                    arg2 = (arg1 instanceof api.android.os.NetworkOnMainThreadException ? 1 : 0);
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg2 = -6;
                    block = 20; continue;
                case 17:
                    arg2 = (arg1 instanceof api.java.lang.UnsupportedOperationException ? 1 : 0);
                    if (arg2 == 0) { block = 19; continue; }
                case 18:
                    arg2 = -7;
                    block = 20; continue;
                case 19:
                    arg2 = 0;
                    oA2 = null;
                case 20:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg2);
                    if (arg2 != 0) { block = 24; continue; }
                case 21:
                    arg2 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (arg2 == 0) { block = 23; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 23:
                    oA2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA2).$init$2(arg1);
                    throw (Throwable) oA2;
                case 24:
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(o1);
                    if (arg2 == i0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Parcelable.class);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeParcelable(arg1);
                case 27:
                    return;
            }
        }
    }

    /** writeFloat(FI)V */
    public static void writeFloat(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloat(Float.intBitsToFloat(bits1));
        return;
    }

    /** writeFloatArray([F)V */
    public static void writeFloatArray(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloat(Float.intBitsToFloat(i2));
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeFloatArray([FI)V */
    public static void writeFloatArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloatArray(arg1);
        return;
    }

    /** writeInt(II)V */
    public static void writeInt(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg1);
        return;
    }

    /** writeIntArray([I)V */
    public static void writeIntArray(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    i2 = ((int[]) arg1)[i1];
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeIntArray([II)V */
    public static void writeIntArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeIntArray(arg1);
        return;
    }

    /** writeList(Ljava/util/List;I)V */
    public static void writeList(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeCollection(arg1, arg2);
        return;
    }

    /** writeLong(JI)V */
    public static void writeLong(Object self, long arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeLong(arg1);
        return;
    }

    /** writeLongArray([J)V */
    public static void writeLongArray(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 5; continue; }
                case 3:
                    l2 = ((long[]) arg1)[i1];
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeLong(l2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeLongArray([JI)V */
    public static void writeLongArray$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeLongArray(arg1);
        return;
    }

    /** writeMap(Ljava/util/Map;I)V */
    public static void writeMap(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                    return;
                case 2:
                    arg2 = ((api.java.util.Map) arg1).size();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg2);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    ((api.java.util.List) oA2).add(o2);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.List) o0).add(o1);
                    block = 5; continue;
                case 7:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeCollection(oA2);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeCollection(o0);
                    return;
            }
        }
    }

    /** writeNoException()V */
    public static void writeNoException(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i0);
        return;
    }

    /** writeParcelable(Landroid/os/Parcelable;I)V */
    public static void writeParcelable(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeParcelable(arg1);
        return;
    }

    /** writeSerializable(Ljava/io/Serializable;I)V */
    public static void writeSerializable$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeSerializable(arg1);
        return;
    }

    /** writeSet(Ljava/util/Set;I)V */
    public static void writeSet(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeCollection(arg1, arg2);
        return;
    }

    /** writeSize(Landroid/util/Size;I)V */
    public static void writeSize(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeBoolean(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.android.util.Size) arg1).getWidth();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg2);
                    iA1 = ((api.android.util.Size) arg1).getHeight();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                case 5:
                    return;
            }
        }
    }

    /** writeSizeF(Landroid/util/SizeF;I)V */
    public static void writeSizeF(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeBoolean(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = Float.floatToRawIntBits(((api.android.util.SizeF) arg1).getWidth());
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloat(Float.intBitsToFloat(arg2));
                    iA1 = Float.floatToRawIntBits(((api.android.util.SizeF) arg1).getHeight());
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeFloat(Float.intBitsToFloat(iA1));
                case 5:
                    return;
            }
        }
    }

    /** writeSparseBooleanArray(Landroid/util/SparseBooleanArray;I)V */
    public static void writeSparseBooleanArray(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(iA1);
                    return;
                case 2:
                    arg2 = ((api.android.util.SparseBooleanArray) arg1).size();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(arg2);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg2) { block = 5; continue; }
                case 4:
                    i1 = ((api.android.util.SparseBooleanArray) arg1).keyAt(i0);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeInt(i1);
                    i1 = ((api.android.util.SparseBooleanArray) arg1).valueAt(i0);
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeBoolean(i1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** writeString(Ljava/lang/String;I)V */
    public static void writeString(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(arg1);
        return;
    }

    /** writeStrongBinder(Landroid/os/IBinder;I)V */
    public static void writeStrongBinder(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeStrongBinder(arg1);
        return;
    }

    /** writeStrongInterface(Landroid/os/IInterface;I)V */
    public static void writeStrongInterface(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeStrongInterface(arg1);
        return;
    }

    /** writeToParcel(Landroidx/versionedparcelable/VersionedParcelable;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void writeToParcel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).getWriteMethod(o0);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                        iA2 = 0;
                        arg2 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(arg2, arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 6; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    arg1 = caughtError;
                    block = 11; continue;
                case 6:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered ClassNotFoundException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 7:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered NoSuchMethodException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg2 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    iA2 = (arg2 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 10:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered InvocationTargetException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "VersionedParcel encountered IllegalAccessException";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** writeVersionedParcelable(Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void writeVersionedParcelable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeString(arg1);
                    return;
                case 2:
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeVersionedParcelableCreator(arg1);
                    o0 = ((api.androidx.versionedparcelable.VersionedParcel) self).createSubParcel();
                    ((api.androidx.versionedparcelable.VersionedParcel) self).writeToParcel(arg1, o0);
                    ((api.androidx.versionedparcelable.VersionedParcel) o0).closeField();
                    return;
            }
        }
    }

    /** writeVersionedParcelable(Landroidx/versionedparcelable/VersionedParcelable;I)V */
    public static void writeVersionedParcelable$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcel) self).setOutputField(arg2);
        ((api.androidx.versionedparcelable.VersionedParcel) self).writeVersionedParcelable(arg1);
        return;
    }
}
