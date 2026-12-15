package lowered.androidx.profileinstaller;

/** ProfileTranscoder.java (androidx.profileinstaller.ProfileTranscoder) */
public final class ProfileTranscoder {
    public static final int HOT = 1;
    public static final int INLINE_CACHE_MEGAMORPHIC_ENCODING = 7;
    public static final int INLINE_CACHE_MISSING_TYPES_ENCODING = 6;
    /** [B */
    public static byte[] MAGIC_PROF;
    /** [B */
    public static byte[] MAGIC_PROFM;
    public static final int POST_STARTUP = 4;
    public static final int STARTUP = 2;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 4;
        o1 = new byte[i0];
        ((byte[]) o1)[0] = (byte) 112;
        ((byte[]) o1)[1] = (byte) 114;
        ((byte[]) o1)[2] = (byte) 111;
        ((byte[]) o1)[3] = (byte) 0;
        api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROF = o1;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 112;
        ((byte[]) o0)[1] = (byte) 114;
        ((byte[]) o0)[2] = (byte) 109;
        ((byte[]) o0)[3] = (byte) 0;
        api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROFM = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** computeMethodFlags(Landroidx/profileinstaller/DexProfileData;)I */
    public static int computeMethodFlags(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.profileinstaller.DexProfileData) arg1).methods;
                    arg1 = ((api.java.util.TreeMap) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i0 = i0 | i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** createCompressibleBody([Landroidx/profileinstaller/DexProfileData;[B)[B */
    public static Object createCompressibleBody(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o4).apkName;
                    o6 = ((api.androidx.profileinstaller.DexProfileData) o4).dexName;
                    o5 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o5, o6, arg2);
                    i5 = api.androidx.profileinstaller.Encoding.utf8Length(o5);
                    i5 = i5 + 16;
                    i6 = ((api.androidx.profileinstaller.DexProfileData) o4).classSetSize;
                    i6 = i6 * 2;
                    i5 = i5 + i6;
                    i6 = ((api.androidx.profileinstaller.DexProfileData) o4).hotMethodRegionSize;
                    i5 = i5 + i6;
                    i4 = ((api.androidx.profileinstaller.DexProfileData) o4).numMethodIds;
                    i4 = api.androidx.profileinstaller.ProfileTranscoder.getMethodBitmapStorageSize(i4);
                    i5 = i5 + i4;
                    i3 = i3 + i5;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init(i3);
                    o2 = api.androidx.profileinstaller.ProfileVersion.V009_O_MR1;
                    i2 = api.java.util.Arrays.$equals$4(arg2, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                case 5:
                    if (i1 >= i2) { block = 13; continue; }
                case 6:
                    o4 = ((Object[]) arg1)[i1];
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o4).apkName;
                    o6 = ((api.androidx.profileinstaller.DexProfileData) o4).dexName;
                    o5 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o5, o6, arg2);
                    api.androidx.profileinstaller.ProfileTranscoder.writeLineHeader(o0, o4, o5);
                    api.androidx.profileinstaller.ProfileTranscoder.writeLineData(o0, o4);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i1;
                case 8:
                    if (i4 >= i2) { block = 10; continue; }
                case 9:
                    o5 = ((Object[]) arg1)[i4];
                    o6 = ((api.androidx.profileinstaller.DexProfileData) o5).apkName;
                    o7 = ((api.androidx.profileinstaller.DexProfileData) o5).dexName;
                    o6 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o6, o7, arg2);
                    api.androidx.profileinstaller.ProfileTranscoder.writeLineHeader(o0, o5, o6);
                    i4 = i4 + 1;
                    block = 8; continue;
                case 10:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                case 11:
                    if (i1 >= iA1) { block = 13; continue; }
                case 12:
                    o2 = ((Object[]) arg1)[i1];
                    api.androidx.profileinstaller.ProfileTranscoder.writeLineData(o0, o2);
                    i1 = i1 + 1;
                    block = 11; continue;
                case 13:
                    iA0 = ((api.java.io.ByteArrayOutputStream) o0).size();
                    if (iA0 != i3) { block = 15; continue; }
                case 14:
                    arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    return arg1;
                case 15:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "The bytes saved do not match expectation. actual=";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = ((api.java.io.ByteArrayOutputStream) o0).size();
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg2 = " expected=";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(i3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createCompressibleClassSection([Landroidx/profileinstaller/DexProfileData;)Landroidx/profileinstaller/WritableFileSection; */
    public static Object createCompressibleClassSection(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    try {
                        i3 = java.lang.reflect.Array.getLength(arg1);
                        if (i1 >= i3) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = ((Object[]) arg1)[i1];
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i1);
                        i2 = i2 + 4;
                        i4 = ((api.androidx.profileinstaller.DexProfileData) o3).classSetSize;
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i4);
                        i4 = ((api.androidx.profileinstaller.DexProfileData) o3).classSetSize;
                        i4 = i4 * 2;
                        i2 = i2 + i4;
                        api.androidx.profileinstaller.ProfileTranscoder.writeClasses(o0, o3);
                        i1 = i1 + 1;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        if (i2 != i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.profileinstaller.WritableFileSection.$allocate();
                        o3 = api.androidx.profileinstaller.FileSectionType.CLASSES;
                        i4 = 1;
                        ((api.androidx.profileinstaller.WritableFileSection) o1).$init(o3, i2, arg1, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return o1;
                case 7:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Expected size ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = ", does not match actual size ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.lang.StringBuilder) o1).append(iA0);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** createCompressibleMethodsSection([Landroidx/profileinstaller/DexProfileData;)Landroidx/profileinstaller/WritableFileSection; */
    public static Object createCompressibleMethodsSection(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA0 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    try {
                        i3 = java.lang.reflect.Array.getLength(arg1);
                        if (i1 >= i3) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = ((Object[]) arg1)[i1];
                        i4 = api.androidx.profileinstaller.ProfileTranscoder.computeMethodFlags(o3);
                        o5 = api.androidx.profileinstaller.ProfileTranscoder.createMethodBitmapRegion(o3);
                        o3 = api.androidx.profileinstaller.ProfileTranscoder.createMethodsWithInlineCaches(o3);
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i1);
                        i6 = java.lang.reflect.Array.getLength(o5);
                        i6 = i6 + 2;
                        i7 = java.lang.reflect.Array.getLength(o3);
                        i6 = i6 + i7;
                        i2 = i2 + 6;
                        l7 = (long) i6;
                        api.androidx.profileinstaller.Encoding.writeUInt32(o0, l7);
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i4);
                        ((api.java.io.OutputStream) o0).write(o5);
                        ((api.java.io.OutputStream) o0).write(o3);
                        i2 = i2 + i6;
                        i1 = i1 + 1;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        if (i2 != i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.profileinstaller.WritableFileSection.$allocate();
                        o3 = api.androidx.profileinstaller.FileSectionType.METHODS;
                        i4 = 1;
                        ((api.androidx.profileinstaller.WritableFileSection) o1).$init(o3, i2, arg1, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return o1;
                case 7:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Expected size ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = ", does not match actual size ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.lang.StringBuilder) o1).append(iA0);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** createMethodBitmapRegion(Landroidx/profileinstaller/DexProfileData;)[B */
    public static Object createMethodBitmapRegion(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        api.androidx.profileinstaller.ProfileTranscoder.writeMethodBitmap(o0, arg1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** createMethodsWithInlineCaches(Landroidx/profileinstaller/DexProfileData;)[B */
    public static Object createMethodsWithInlineCaches(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        api.androidx.profileinstaller.ProfileTranscoder.writeMethodsWithInlineCaches(o0, arg1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** enforceSeparator(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object enforceSeparator(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "!";
                    i1 = ((api.java.lang.String) o0).$equals(arg2);
                    o2 = ":";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).replace(o2, o0);
                    return arg1;
                case 2:
                    iA1 = ((api.java.lang.String) o2).$equals(arg2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o2);
                case 4:
                    return arg1;
            }
        }
    }

    /** extractKey(Ljava/lang/String;)Ljava/lang/String; */
    public static Object extractKey(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "!";
                    i0 = ((api.java.lang.String) arg1).indexOf(o0);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    o0 = ":";
                    i0 = ((api.java.lang.String) arg1).indexOf(o0);
                case 2:
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** findByDexName([Landroidx/profileinstaller/DexProfileData;Ljava/lang/String;)Landroidx/profileinstaller/DexProfileData; */
    public static Object findByDexName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg2 = api.androidx.profileinstaller.ProfileTranscoder.extractKey(arg2);
                    i0 = 0;
                    o0 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i0];
                    o2 = ((api.androidx.profileinstaller.DexProfileData) o2).dexName;
                    i2 = ((api.java.lang.String) o2).$equals(arg2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** generateDexKey(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String; */
    public static Object generateDexKey(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.ProfileVersion.dexKeySeparator(arg3);
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.profileinstaller.ProfileTranscoder.enforceSeparator(arg2, o0);
                    return arg1;
                case 2:
                    o1 = "classes.dex";
                    i1 = ((api.java.lang.String) arg2).$equals(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o1 = "!";
                    i1 = ((api.java.lang.String) arg2).contains(o1);
                    if (i1 != 0) { block = 10; continue; }
                case 5:
                    o1 = ":";
                    i1 = ((api.java.lang.String) arg2).contains(o1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o0 = ".apk";
                    i0 = ((api.java.lang.String) arg2).endsWith(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return arg2;
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = api.androidx.profileinstaller.ProfileVersion.dexKeySeparator(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 10:
                    arg1 = api.androidx.profileinstaller.ProfileTranscoder.enforceSeparator(arg2, o0);
                    return arg1;
            }
        }
    }

    /** getMethodBitmapStorageSize(I)I */
    public static int getMethodBitmapStorageSize(int arg1) throws Throwable {
        arg1 = arg1 * 2;
        arg1 = api.androidx.profileinstaller.ProfileTranscoder.roundUpToByte(arg1);
        arg1 = arg1 / 8;
        return arg1;
    }

    /** methodFlagBitmapIndex(III)I */
    public static int methodFlagBitmapIndex(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 4;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg2 = arg2 + arg3;
                    return arg2;
                case 4:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    oA2 = "Unexpected flag: ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA0 = api.androidx.profileinstaller.Encoding.error(oA0);
                    throw (Throwable) oA0;
                case 5:
                    return arg2;
                case 6:
                    oA0 = "HOT methods are not stored in the bitmap";
                    oA0 = api.androidx.profileinstaller.Encoding.error(oA0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** readClasses(Ljava/io/InputStream;I)[I */
    public static Object readClasses(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new int[arg2];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= arg2) { block = 3; continue; }
                case 2:
                    i3 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i2 = i2 + i3;
                    ((int[]) o0)[i1] = i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** readFlagsFromBitmap(Ljava/util/BitSet;II)I */
    public static int readFlagsFromBitmap(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = api.androidx.profileinstaller.ProfileTranscoder.methodFlagBitmapIndex(i0, arg2, arg3);
                    i1 = ((api.java.util.BitSet) arg1).get(i1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 4;
                    arg2 = api.androidx.profileinstaller.ProfileTranscoder.methodFlagBitmapIndex(i1, arg2, arg3);
                    iA0 = ((api.java.util.BitSet) arg1).get(arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i0 | 4;
                case 5:
                    return i0;
            }
        }
    }

    /** readHeader(Ljava/io/InputStream;[B)[B */
    public static Object readHeader(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o0 = api.androidx.profileinstaller.Encoding.read(arg1, i0);
                    iA1 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.profileinstaller.ProfileVersion.V010_P;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    arg1 = api.androidx.profileinstaller.Encoding.read(arg1, iA1);
                    return arg1;
                case 2:
                    arg1 = "Invalid magic";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readHotMethodRegion(Ljava/io/InputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void readHotMethodRegion(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.InputStream) arg1).available();
                    i1 = ((api.androidx.profileinstaller.DexProfileData) arg2).hotMethodRegionSize;
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.io.InputStream) arg1).available();
                    if (i2 <= i0) { block = 5; continue; }
                case 2:
                    i2 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i1 = i1 + i2;
                    o2 = ((api.androidx.profileinstaller.DexProfileData) arg2).methods;
                    o3 = api.java.lang.Integer.valueOf(i1);
                    i4 = 1;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.TreeMap) o2).put(o3, o4);
                    i2 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                case 3:
                    if (i2 <= 0) { block = 1; continue; }
                case 4:
                    api.androidx.profileinstaller.ProfileTranscoder.skipInlineCache(arg1);
                    i2 = i2 + -1;
                    block = 3; continue;
                case 5:
                    iA0 = ((api.java.io.InputStream) arg1).available();
                    if (iA0 != i0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg1 = "Read too much data during profile line parse";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMeta(Ljava/io/InputStream;[B[B[Landroidx/profileinstaller/DexProfileData;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readMeta(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.ProfileVersion.METADATA_V001_N;
                    i0 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V015_S;
                    iA2 = api.java.util.Arrays.$equals$4(o0, arg3);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.profileinstaller.ProfileTranscoder.readMetadata001(arg1, arg2, arg4);
                    return arg1;
                case 3:
                    arg1 = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 4:
                    o0 = api.androidx.profileinstaller.ProfileVersion.METADATA_V002;
                    iA1 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.profileinstaller.ProfileTranscoder.readMetadataV002(arg1, arg3, arg4);
                    return arg1;
                case 6:
                    arg1 = "Unsupported meta version";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMetadata001(Ljava/io/InputStream;[B[Landroidx/profileinstaller/DexProfileData;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readMetadata001(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.ProfileVersion.METADATA_V001_N;
                    iA1 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 1:
                    iA1 = api.androidx.profileinstaller.Encoding.readUInt8(arg1);
                    l0 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    l2 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    i2 = (int) l2;
                    i0 = (int) l0;
                    o0 = api.androidx.profileinstaller.Encoding.readCompressed(arg1, i2, i0);
                    iA0 = ((api.java.io.InputStream) arg1).read();
                    if (iA0 > 0) { block = 10; continue; }
                case 2:
                    arg1 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) arg1).$init(o0);
                case 3:
                    try {
                        arg2 = api.androidx.profileinstaller.ProfileTranscoder.readMetadataForNBody(arg1, iA1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.io.InputStream) arg1).close();
                    return arg2;
                case 5:
                    arg2 = caughtError;
                case 6:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 9:
                    throw (Throwable) arg2;
                case 10:
                    arg1 = "Content found after the end of file";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = "Unsupported meta version";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMetadataForNBody(Ljava/io/InputStream;I[Landroidx/profileinstaller/DexProfileData;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readMetadataForNBody(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.InputStream) arg1).available();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = new api.androidx.profileinstaller.DexProfileData[i1];
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    if (arg2 != i0) { block = 11; continue; }
                case 3:
                    o0 = new api.java.lang.String[arg2];
                    o2 = new int[arg2];
                    i3 = i1;
                case 4:
                    if (i3 >= arg2) { block = 6; continue; }
                case 5:
                    i4 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i5 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    ((int[]) o2)[i3] = i5;
                    o4 = api.androidx.profileinstaller.Encoding.readString(arg1, i4);
                    ((Object[]) o0)[i3] = o4;
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    if (i1 >= arg2) { block = 10; continue; }
                case 7:
                    o3 = ((Object[]) arg3)[i1];
                    o4 = ((api.androidx.profileinstaller.DexProfileData) o3).dexName;
                    o5 = ((Object[]) o0)[i1];
                    i4 = ((api.java.lang.String) o4).$equals(o5);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    i4 = ((int[]) o2)[i1];
                    ((api.androidx.profileinstaller.DexProfileData) o3).classSetSize = i4;
                    o4 = api.androidx.profileinstaller.ProfileTranscoder.readClasses(arg1, i4);
                    ((api.androidx.profileinstaller.DexProfileData) o3).classes = o4;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 9:
                    arg1 = "Order of dexfiles in metadata did not match baseline";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 10:
                    return arg3;
                case 11:
                    arg1 = "Mismatched number of dex files found in metadata";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMetadataV002(Ljava/io/InputStream;[B[Landroidx/profileinstaller/DexProfileData;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readMetadataV002(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    l1 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    l3 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    i3 = (int) l3;
                    i1 = (int) l1;
                    o1 = api.androidx.profileinstaller.Encoding.readCompressed(arg1, i3, i1);
                    iA0 = ((api.java.io.InputStream) arg1).read();
                    if (iA0 > 0) { block = 9; continue; }
                case 1:
                    arg1 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) arg1).$init(o1);
                case 2:
                    try {
                        arg2 = api.androidx.profileinstaller.ProfileTranscoder.readMetadataV002Body(arg1, arg2, i0, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.java.io.InputStream) arg1).close();
                    return arg2;
                case 4:
                    arg2 = caughtError;
                case 5:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 8:
                    throw (Throwable) arg2;
                case 9:
                    arg1 = "Content found after the end of file";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMetadataV002Body(Ljava/io/InputStream;[BI[Landroidx/profileinstaller/DexProfileData;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readMetadataV002Body(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.InputStream) arg1).available();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = new api.androidx.profileinstaller.DexProfileData[i1];
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    if (arg3 != i0) { block = 10; continue; }
                case 3:
                    if (i1 >= arg3) { block = 9; continue; }
                case 4:
                    api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i0 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    o0 = api.androidx.profileinstaller.Encoding.readString(arg1, i0);
                    l2 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    i4 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    o5 = api.androidx.profileinstaller.ProfileTranscoder.findByDexName(arg4, o0);
                    if (o5 == null) { block = 8; continue; }
                case 5:
                    ((api.androidx.profileinstaller.DexProfileData) o5).mTypeIdCount = l2;
                    o0 = api.androidx.profileinstaller.ProfileTranscoder.readClasses(arg1, i4);
                    o2 = api.androidx.profileinstaller.ProfileVersion.V001_N;
                    i2 = api.java.util.Arrays.$equals$4(arg2, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.profileinstaller.DexProfileData) o5).classSetSize = i4;
                    ((api.androidx.profileinstaller.DexProfileData) o5).classes = o0;
                case 7:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Missing profile key: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 9:
                    return arg4;
                case 10:
                    arg1 = "Mismatched number of dex files found in metadata";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readMethodBitmap(Ljava/io/InputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void readMethodBitmap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.profileinstaller.DexProfileData) arg2).numMethodIds;
                    i0 = i0 * 2;
                    i0 = api.androidx.profileinstaller.Encoding.bitsToBytes(i0);
                    arg1 = api.androidx.profileinstaller.Encoding.read(arg1, i0);
                    arg1 = api.java.util.BitSet.valueOf(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.profileinstaller.DexProfileData) arg2).numMethodIds;
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    i2 = api.androidx.profileinstaller.ProfileTranscoder.readFlagsFromBitmap(arg1, i1, i2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.androidx.profileinstaller.DexProfileData) arg2).methods;
                    o4 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.TreeMap) o3).get(o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = api.java.lang.Integer.valueOf(i0);
                case 5:
                    o4 = ((api.androidx.profileinstaller.DexProfileData) arg2).methods;
                    o5 = api.java.lang.Integer.valueOf(i1);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i2 = i2 | i3;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.TreeMap) o4).put(o5, o2);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** readProfile(Ljava/io/InputStream;[BLjava/lang/String;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readProfile(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V010_P;
                    iA1 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 1:
                    iA1 = api.androidx.profileinstaller.Encoding.readUInt8(arg1);
                    l0 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    l2 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    i2 = (int) l2;
                    i0 = (int) l0;
                    o0 = api.androidx.profileinstaller.Encoding.readCompressed(arg1, i2, i0);
                    iA0 = ((api.java.io.InputStream) arg1).read();
                    if (iA0 > 0) { block = 10; continue; }
                case 2:
                    arg1 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) arg1).$init(o0);
                case 3:
                    try {
                        arg2 = api.androidx.profileinstaller.ProfileTranscoder.readUncompressedBody(arg1, arg3, iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.io.InputStream) arg1).close();
                    return arg2;
                case 5:
                    arg2 = caughtError;
                case 6:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 9:
                    throw (Throwable) arg2;
                case 10:
                    arg1 = "Content found after the end of file";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = "Unsupported version";
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readUncompressedBody(Ljava/io/InputStream;Ljava/lang/String;I)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readUncompressedBody(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l6 = 0L, l9 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg3;
                    i2 = ((api.java.io.InputStream) arg1).available();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o0 = new api.androidx.profileinstaller.DexProfileData[i3];
                    return o0;
                case 2:
                    o2 = new api.androidx.profileinstaller.DexProfileData[i1];
                    i4 = i3;
                case 3:
                    if (i4 >= i1) { block = 5; continue; }
                case 4:
                    i5 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i13 = api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    l6 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    l9 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    l11 = api.androidx.profileinstaller.Encoding.readUInt32(arg1);
                    o18 = api.androidx.profileinstaller.DexProfileData.$allocate();
                    o8 = api.androidx.profileinstaller.Encoding.readString(o0, i5);
                    i14 = (int) l6;
                    i15 = (int) l11;
                    o5 = new int[i13];
                    o17 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o17).$init();
                    l11 = 0L;
                    o6 = o18;
                    o7 = arg2;
                    o16 = o5;
                    ((api.androidx.profileinstaller.DexProfileData) o6).$init(o7, o8, l9, l11, i13, i14, i15, o16, o17);
                    ((Object[]) o2)[i4] = o18;
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    if (i3 >= i1) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) o2)[i3];
                    api.androidx.profileinstaller.ProfileTranscoder.readHotMethodRegion(o0, o4);
                    i5 = ((api.androidx.profileinstaller.DexProfileData) o4).classSetSize;
                    o5 = api.androidx.profileinstaller.ProfileTranscoder.readClasses(o0, i5);
                    ((api.androidx.profileinstaller.DexProfileData) o4).classes = o5;
                    api.androidx.profileinstaller.ProfileTranscoder.readMethodBitmap(o0, o4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    return o2;
            }
        }
    }

    /** roundUpToByte(I)I */
    public static int roundUpToByte(int arg1) throws Throwable {
        arg1 = arg1 + 7;
        arg1 = arg1 & -8;
        return arg1;
    }

    /** setMethodBitmapBit([BIILandroidx/profileinstaller/DexProfileData;)V */
    public static void setMethodBitmapBit(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0, iA3 = 0;
        iA3 = ((api.androidx.profileinstaller.DexProfileData) arg4).numMethodIds;
        arg2 = api.androidx.profileinstaller.ProfileTranscoder.methodFlagBitmapIndex(arg2, arg3, iA3);
        arg3 = arg2 / 8;
        iA3 = ((byte[]) arg1)[arg3];
        i0 = 1;
        arg2 = arg2 % 8;
        arg2 = i0 << arg2;
        arg2 = arg2 | iA3;
        arg2 = (byte) arg2;
        ((byte[]) arg1)[arg3] = (byte) arg2;
        return;
    }

    /** skipInlineCache(Ljava/io/InputStream;)V */
    public static void skipInlineCache(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i0 = api.androidx.profileinstaller.Encoding.readUInt8(arg1);
                    i1 = 6;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 7;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (i0 <= 0) { block = 9; continue; }
                case 5:
                    api.androidx.profileinstaller.Encoding.readUInt8(arg1);
                    i1 = api.androidx.profileinstaller.Encoding.readUInt8(arg1);
                case 6:
                    if (i1 <= 0) { block = 8; continue; }
                case 7:
                    api.androidx.profileinstaller.Encoding.readUInt16(arg1);
                    i1 = i1 + -1;
                    block = 6; continue;
                case 8:
                    i0 = i0 + -1;
                    block = 4; continue;
                case 9:
                    return;
            }
        }
    }

    /** transcodeAndWriteBody(Ljava/io/OutputStream;[B[Landroidx/profileinstaller/DexProfileData;)Z */
    public static int transcodeAndWriteBody(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V015_S;
                    i0 = api.java.util.Arrays.$equals$4(arg2, o0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.profileinstaller.ProfileTranscoder.writeProfileForS(arg1, arg3);
                    return i1;
                case 2:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V010_P;
                    i0 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    api.androidx.profileinstaller.ProfileTranscoder.writeProfileForP(arg1, arg3);
                    return i1;
                case 4:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V005_O;
                    i0 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    api.androidx.profileinstaller.ProfileTranscoder.writeProfileForO(arg1, arg3);
                    return i1;
                case 6:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V009_O_MR1;
                    i0 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    api.androidx.profileinstaller.ProfileTranscoder.writeProfileForO_MR1(arg1, arg3);
                    return i1;
                case 8:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V001_N;
                    iA1 = api.java.util.Arrays.$equals$4(arg2, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    api.androidx.profileinstaller.ProfileTranscoder.writeProfileForN(arg1, arg3);
                    return i1;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** writeClasses(Ljava/io/OutputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeClasses(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.profileinstaller.DexProfileData) arg2).classes;
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i3 = ((int[]) arg2)[i1];
                    i2 = i3 - i2;
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i2);
                    i1 = i1 + 1;
                    i2 = i3;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** writeDexFileSection([Landroidx/profileinstaller/DexProfileData;)Landroidx/profileinstaller/WritableFileSection; */
    public static Object writeDexFileSection(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i1);
                        i1 = 0;
                        o1 = null;
                        i2 = 2;
                        i3 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = java.lang.reflect.Array.getLength(arg1);
                        if (i3 >= i4) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((Object[]) arg1)[i3];
                        l5 = ((api.androidx.profileinstaller.DexProfileData) o4).dexChecksum;
                        api.androidx.profileinstaller.Encoding.writeUInt32(o0, l5);
                        l5 = ((api.androidx.profileinstaller.DexProfileData) o4).mTypeIdCount;
                        api.androidx.profileinstaller.Encoding.writeUInt32(o0, l5);
                        i5 = ((api.androidx.profileinstaller.DexProfileData) o4).numMethodIds;
                        l5 = (long) i5;
                        api.androidx.profileinstaller.Encoding.writeUInt32(o0, l5);
                        o5 = ((api.androidx.profileinstaller.DexProfileData) o4).apkName;
                        o4 = ((api.androidx.profileinstaller.DexProfileData) o4).dexName;
                        o6 = api.androidx.profileinstaller.ProfileVersion.V015_S;
                        o4 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o5, o4, o6);
                        i2 = i2 + 14;
                        i5 = api.androidx.profileinstaller.Encoding.utf8Length(o4);
                        api.androidx.profileinstaller.Encoding.writeUInt16(o0, i5);
                        i2 = i2 + i5;
                        api.androidx.profileinstaller.Encoding.writeString(o0, o4);
                        i3 = i3 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                        i3 = java.lang.reflect.Array.getLength(arg1);
                        if (i2 != i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o3 = api.androidx.profileinstaller.WritableFileSection.$allocate();
                        o4 = api.androidx.profileinstaller.FileSectionType.DEX_FILES;
                        ((api.androidx.profileinstaller.WritableFileSection) o3).$init(o4, i2, arg1, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return o3;
                case 8:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "Expected size ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = ", does not match actual size ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.lang.StringBuilder) o1).append(iA0);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeHeader(Ljava/io/OutputStream;[B)V */
    public static void writeHeader(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROF;
        ((api.java.io.OutputStream) arg1).write(o0);
        ((api.java.io.OutputStream) arg1).write(arg2);
        return;
    }

    /** writeLineData(Ljava/io/OutputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeLineData(Object arg1, Object arg2) throws Throwable {
        api.androidx.profileinstaller.ProfileTranscoder.writeMethodsWithInlineCaches(arg1, arg2);
        api.androidx.profileinstaller.ProfileTranscoder.writeClasses(arg1, arg2);
        api.androidx.profileinstaller.ProfileTranscoder.writeMethodBitmap(arg1, arg2);
        return;
    }

    /** writeLineHeader(Ljava/io/OutputStream;Landroidx/profileinstaller/DexProfileData;Ljava/lang/String;)V */
    public static void writeLineHeader(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        i0 = api.androidx.profileinstaller.Encoding.utf8Length(arg3);
        api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i0);
        i0 = ((api.androidx.profileinstaller.DexProfileData) arg2).classSetSize;
        api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i0);
        i0 = ((api.androidx.profileinstaller.DexProfileData) arg2).hotMethodRegionSize;
        l0 = (long) i0;
        api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l0);
        l0 = ((api.androidx.profileinstaller.DexProfileData) arg2).dexChecksum;
        api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l0);
        iA1 = ((api.androidx.profileinstaller.DexProfileData) arg2).numMethodIds;
        l0 = (long) iA1;
        api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l0);
        api.androidx.profileinstaller.Encoding.writeString(arg1, arg3);
        return;
    }

    /** writeMethodBitmap(Ljava/io/OutputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeMethodBitmap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.profileinstaller.DexProfileData) arg2).numMethodIds;
                    i0 = api.androidx.profileinstaller.ProfileTranscoder.getMethodBitmapStorageSize(i0);
                    o0 = new byte[i0];
                    o1 = ((api.androidx.profileinstaller.DexProfileData) arg2).methods;
                    o1 = ((api.java.util.TreeMap) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i4 = i2 & 2;
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i4 = 2;
                    api.androidx.profileinstaller.ProfileTranscoder.setMethodBitmapBit(o0, i4, i3, arg2);
                case 4:
                    i2 = i2 & 4;
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    i2 = 4;
                    api.androidx.profileinstaller.ProfileTranscoder.setMethodBitmapBit(o0, i2, i3, arg2);
                    block = 1; continue;
                case 6:
                    ((api.java.io.OutputStream) arg1).write(o0);
                    return;
            }
        }
    }

    /** writeMethodsWithInlineCaches(Ljava/io/OutputStream;Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeMethodsWithInlineCaches(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.profileinstaller.DexProfileData) arg2).methods;
                    arg2 = ((api.java.util.TreeMap) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = i2 & 1;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i1 = i3 - i1;
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i1);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i0);
                    i1 = i3;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** writeProfileForN(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileForN(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = ((api.androidx.profileinstaller.DexProfileData) o3).apkName;
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o3).dexName;
                    o6 = api.androidx.profileinstaller.ProfileVersion.V001_N;
                    o4 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o4, o5, o6);
                    i5 = api.androidx.profileinstaller.Encoding.utf8Length(o4);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i5);
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o3).methods;
                    i5 = ((api.java.util.TreeMap) o5).size();
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i5);
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o3).classes;
                    i5 = java.lang.reflect.Array.getLength(o5);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i5);
                    l5 = ((api.androidx.profileinstaller.DexProfileData) o3).dexChecksum;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l5);
                    api.androidx.profileinstaller.Encoding.writeString(arg1, o4);
                    o4 = ((api.androidx.profileinstaller.DexProfileData) o3).methods;
                    o4 = ((api.java.util.TreeMap) o4).keySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i5);
                    block = 3; continue;
                case 5:
                    o3 = ((api.androidx.profileinstaller.DexProfileData) o3).classes;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = i1;
                case 6:
                    if (i5 >= i4) { block = 8; continue; }
                case 7:
                    i6 = ((int[]) o3)[i5];
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i6);
                    i5 = i5 + 1;
                    block = 6; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** writeProfileForO(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileForO(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    api.androidx.profileinstaller.Encoding.writeUInt8(arg1, i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = ((api.androidx.profileinstaller.DexProfileData) o3).methods;
                    i4 = ((api.java.util.TreeMap) o4).size();
                    i4 = i4 * 4;
                    o5 = ((api.androidx.profileinstaller.DexProfileData) o3).apkName;
                    o6 = ((api.androidx.profileinstaller.DexProfileData) o3).dexName;
                    o7 = api.androidx.profileinstaller.ProfileVersion.V005_O;
                    o5 = api.androidx.profileinstaller.ProfileTranscoder.generateDexKey(o5, o6, o7);
                    i6 = api.androidx.profileinstaller.Encoding.utf8Length(o5);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i6);
                    o6 = ((api.androidx.profileinstaller.DexProfileData) o3).classes;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i6);
                    l6 = (long) i4;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    l6 = ((api.androidx.profileinstaller.DexProfileData) o3).dexChecksum;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    api.androidx.profileinstaller.Encoding.writeString(arg1, o5);
                    o4 = ((api.androidx.profileinstaller.DexProfileData) o3).methods;
                    o4 = ((api.java.util.TreeMap) o4).keySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i5);
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i1);
                    block = 3; continue;
                case 5:
                    o3 = ((api.androidx.profileinstaller.DexProfileData) o3).classes;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = i1;
                case 6:
                    if (i5 >= i4) { block = 8; continue; }
                case 7:
                    i6 = ((int[]) o3)[i5];
                    api.androidx.profileinstaller.Encoding.writeUInt16(arg1, i6);
                    i5 = i5 + 1;
                    block = 6; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** writeProfileForO_MR1(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileForO_MR1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.profileinstaller.ProfileVersion.V009_O_MR1;
        o0 = api.androidx.profileinstaller.ProfileTranscoder.createCompressibleBody(arg2, o0);
        iA1 = java.lang.reflect.Array.getLength(arg2);
        api.androidx.profileinstaller.Encoding.writeUInt8(arg1, iA1);
        api.androidx.profileinstaller.Encoding.writeCompressed(arg1, o0);
        return;
    }

    /** writeProfileForP(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileForP(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.profileinstaller.ProfileVersion.V010_P;
        o0 = api.androidx.profileinstaller.ProfileTranscoder.createCompressibleBody(arg2, o0);
        iA1 = java.lang.reflect.Array.getLength(arg2);
        api.androidx.profileinstaller.Encoding.writeUInt8(arg1, iA1);
        api.androidx.profileinstaller.Encoding.writeCompressed(arg1, o0);
        return;
    }

    /** writeProfileForS(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileForS(Object arg1, Object arg2) throws Throwable {
        api.androidx.profileinstaller.ProfileTranscoder.writeProfileSections(arg1, arg2);
        return;
    }

    /** writeProfileSections(Ljava/io/OutputStream;[Landroidx/profileinstaller/DexProfileData;)V */
    public static void writeProfileSections(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 3;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    o1 = api.androidx.profileinstaller.ProfileTranscoder.writeDexFileSection(arg2);
                    ((api.java.util.List) o0).add(o1);
                    o1 = api.androidx.profileinstaller.ProfileTranscoder.createCompressibleClassSection(arg2);
                    ((api.java.util.List) o0).add(o1);
                    arg2 = api.androidx.profileinstaller.ProfileTranscoder.createCompressibleMethodsSection(arg2);
                    ((api.java.util.List) o0).add(arg2);
                    arg2 = api.androidx.profileinstaller.ProfileVersion.V015_S;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    l3 = (long) iA1;
                    arg2 = api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROF;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    l5 = (long) iA1;
                    l3 = l3 + l5;
                    l5 = 4L;
                    l3 = l3 + l5;
                    iA1 = ((api.java.util.List) o0).size();
                    iA1 = iA1 * 16;
                    l5 = (long) iA1;
                    l3 = l3 + l5;
                    iA1 = ((api.java.util.List) o0).size();
                    l5 = (long) iA1;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l5);
                    iA1 = 0;
                    arg2 = null;
                    i1 = iA1;
                case 1:
                    i5 = ((api.java.util.List) o0).size();
                    if (i1 >= i5) { block = 7; continue; }
                case 2:
                    o5 = ((api.java.util.List) o0).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.androidx.profileinstaller.WritableFileSection.class);
                    o6 = ((api.androidx.profileinstaller.WritableFileSection) o5).mType;
                    l6 = ((api.androidx.profileinstaller.FileSectionType) o6).getValue();
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l3);
                    i6 = ((api.androidx.profileinstaller.WritableFileSection) o5).mNeedsCompression;
                    if (i6 == 0) { block = 5; continue; }
                case 3:
                    o5 = ((api.androidx.profileinstaller.WritableFileSection) o5).mContents;
                    i6 = java.lang.reflect.Array.getLength(o5);
                    l6 = (long) i6;
                    o5 = api.androidx.profileinstaller.Encoding.compress(o5);
                    ((api.java.util.List) o2).add(o5);
                    i8 = java.lang.reflect.Array.getLength(o5);
                    l8 = (long) i8;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l8);
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    i5 = java.lang.reflect.Array.getLength(o5);
                case 4:
                    l5 = (long) i5;
                    l3 = l3 + l5;
                    block = 6; continue;
                case 5:
                    o6 = ((api.androidx.profileinstaller.WritableFileSection) o5).mContents;
                    ((api.java.util.List) o2).add(o6);
                    o6 = ((api.androidx.profileinstaller.WritableFileSection) o5).mContents;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    l6 = (long) i6;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    l6 = 0L;
                    api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l6);
                    o5 = ((api.androidx.profileinstaller.WritableFileSection) o5).mContents;
                    i5 = java.lang.reflect.Array.getLength(o5);
                    block = 4; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    i0 = ((api.java.util.List) o2).size();
                    if (iA1 >= i0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.List) o2).get(iA1);
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    iA1 = iA1 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }
}
