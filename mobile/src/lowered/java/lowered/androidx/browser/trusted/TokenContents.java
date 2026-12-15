package lowered.androidx.browser.trusted;

/** TokenContents.java (androidx.browser.trusted.TokenContents) */
public final class TokenContents {
    /** [B */
    public byte[] mContents;
    /** Ljava/util/List; */
    public Object mFingerprints;
    public String mPackageName;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.trusted.TokenContents) self).mContents = arg1;
        return;
    }

    /** <init>([BLjava/lang/String;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.browser.trusted.TokenContents) self).mContents = arg1;
                    ((api.androidx.browser.trusted.TokenContents) self).mPackageName = arg2;
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = ((api.java.util.List) arg3).size();
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    ((api.androidx.browser.trusted.TokenContents) self).mFingerprints = arg1;
                    arg1 = ((api.java.util.List) arg3).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    arg3 = ((api.androidx.browser.trusted.TokenContents) self).mFingerprints;
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    arg2 = api.java.util.Arrays.copyOf$4(arg2, i0);
                    ((api.java.util.List) arg3).add(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a([B[B)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.browser.trusted.TokenContents.compareByteArrays(arg1, arg2);
        return iA0;
    }

    /** compareByteArrays([B[B)I */
    public static int compareByteArrays(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA0 = -1;
                    return iA0;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    i1 = i0;
                case 7:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i2 = api.java.lang.Math.min(i2, i3);
                    if (i1 >= i2) { block = 11; continue; }
                case 8:
                    i2 = ((byte[]) arg1)[i1];
                    i3 = ((byte[]) arg2)[i1];
                    if (i2 == i3) { block = 10; continue; }
                case 9:
                    i2 = i2 - i3;
                    return i2;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    iA0 = iA0 - iA1;
                    return iA0;
                case 13:
                    return i0;
            }
        }
    }

    /** create(Ljava/lang/String;Ljava/util/List;)Landroidx/browser/trusted/TokenContents; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.browser.trusted.TokenContents.$allocate();
        o1 = api.androidx.browser.trusted.TokenContents.createToken(arg1, arg2);
        ((api.androidx.browser.trusted.TokenContents) o0).$init(o1, arg1, arg2);
        return o0;
    }

    /** createToken(Ljava/lang/String;Ljava/util/List;)[B */
    public static Object createToken(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.browser.trusted.b.$allocate();
                    ((api.androidx.browser.trusted.b) o0).$init();
                    api.java.util.Collections.sort(arg2, o0);
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    o1 = api.java.io.DataOutputStream.$allocate();
                    ((api.java.io.DataOutputStream) o1).$init(o0);
                    ((api.java.io.DataOutputStream) o1).writeUTF(arg1);
                    iA0 = ((api.java.util.List) arg2).size();
                    ((api.java.io.DataOutputStream) o1).writeInt(iA0);
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 1:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.io.DataOutputStream) o1).writeInt(i2);
                    ((api.java.io.OutputStream) o1).write(arg2);
                    block = 1; continue;
                case 3:
                    ((api.java.io.DataOutputStream) o1).flush();
                    arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    return arg1;
            }
        }
    }

    /** deserialize([B)Landroidx/browser/trusted/TokenContents; */
    public static Object deserialize(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.trusted.TokenContents.$allocate();
        ((api.androidx.browser.trusted.TokenContents) o0).$init(arg1);
        return o0;
    }

    /** parseIfNeeded()V */
    public static void parseIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TokenContents) self).mPackageName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.io.DataInputStream.$allocate();
                    o1 = api.java.io.ByteArrayInputStream.$allocate();
                    o2 = ((api.androidx.browser.trusted.TokenContents) self).mContents;
                    ((api.java.io.ByteArrayInputStream) o1).$init(o2);
                    ((api.java.io.DataInputStream) o0).$init(o1);
                    o1 = ((api.java.io.DataInputStream) o0).readUTF();
                    ((api.androidx.browser.trusted.TokenContents) self).mPackageName = o1;
                    i1 = ((api.java.io.DataInputStream) o0).readInt();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    ((api.androidx.browser.trusted.TokenContents) self).mFingerprints = o2;
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    i3 = ((api.java.io.DataInputStream) o0).readInt();
                    o4 = new byte[i3];
                    i5 = ((api.java.io.DataInputStream) o0).read(o4);
                    if (i5 != i3) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.browser.trusted.TokenContents) self).mFingerprints;
                    ((api.java.util.List) o3).add(o4);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Could not read fingerprint";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.browser.trusted.TokenContents.class;
                    if (o1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.browser.trusted.TokenContents.class);
                    o0 = ((api.androidx.browser.trusted.TokenContents) self).mContents;
                    arg1 = ((api.androidx.browser.trusted.TokenContents) arg1).mContents;
                    iA1 = api.java.util.Arrays.$equals$4(o0, arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getFingerprint(I)[B */
    public static Object getFingerprint(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.browser.trusted.TokenContents) self).parseIfNeeded();
                    o0 = ((api.androidx.browser.trusted.TokenContents) self).mFingerprints;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    o1 = ((api.androidx.browser.trusted.TokenContents) self).mFingerprints;
                    oA1 = ((api.java.util.List) o1).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, byte[].class);
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    oA1 = api.java.util.Arrays.copyOf$4(o0, arg1);
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getFingerprintCount()I */
    public static int getFingerprintCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.browser.trusted.TokenContents) self).parseIfNeeded();
                    o0 = ((api.androidx.browser.trusted.TokenContents) self).mFingerprints;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    return i0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** getPackageName()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.browser.trusted.TokenContents) self).parseIfNeeded();
                    o0 = ((api.androidx.browser.trusted.TokenContents) self).mPackageName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.browser.trusted.TokenContents) self).mContents;
        i0 = api.java.util.Arrays.$hashCode$4(o0);
        return i0;
    }

    /** serialize()[B */
    public static Object serialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.browser.trusted.TokenContents) self).mContents;
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$4(o0, i1);
        return o0;
    }
}
