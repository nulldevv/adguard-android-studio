package lowered.p7;

/** BitEncoding.java (p7.a) */
public final class BitEncoding {
    public static boolean a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "kotlin.jvm.serialization.use8to7";
                        o0 = api.java.lang.System.getProperty(o0);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "true";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    api.p7.BitEncoding.a = i0;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 14;
                    i2 = 12;
                    i3 = 10;
                    i4 = 8;
                    i5 = 6;
                    i6 = 3;
                    i7 = 1;
                    if (i0 == i7) { block = 8; continue; }
                case 1:
                    if (i0 == i6) { block = 8; continue; }
                case 2:
                    if (i0 == i5) { block = 8; continue; }
                case 3:
                    if (i0 == i4) { block = 8; continue; }
                case 4:
                    if (i0 == i3) { block = 8; continue; }
                case 5:
                    if (i0 == i2) { block = 8; continue; }
                case 6:
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    o8 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 9; continue;
                case 8:
                    o8 = "@NotNull method %s.%s must not return null";
                case 9:
                    i9 = 2;
                    if (i0 == i7) { block = 17; continue; }
                case 10:
                    if (i0 == i6) { block = 17; continue; }
                case 11:
                    if (i0 == i5) { block = 17; continue; }
                case 12:
                    if (i0 == i4) { block = 17; continue; }
                case 13:
                    if (i0 == i3) { block = 17; continue; }
                case 14:
                    if (i0 == i2) { block = 17; continue; }
                case 15:
                    if (i0 == i1) { block = 17; continue; }
                case 16:
                    i10 = i6;
                    block = 18; continue;
                case 17:
                    i10 = i9;
                case 18:
                    o10 = new api.java.lang.Object[i10];
                    o11 = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
                    i12 = 0;
                    o12 = null;
                    if (i0 == i7) { block = 26; continue; }
                case 19:
                    if (i0 == i6) { block = 26; continue; }
                case 20:
                    if (i0 == i5) { block = 26; continue; }
                case 21:
                    if (i0 == i4) { block = 26; continue; }
                case 22:
                    if (i0 == i3) { block = 26; continue; }
                case 23:
                    if (i0 == i2) { block = 26; continue; }
                case 24:
                    if (i0 == i1) { block = 26; continue; }
                case 25:
                    o13 = "data";
                    ((Object[]) o10)[i12] = o13;
                    block = 27; continue;
                case 26:
                    ((Object[]) o10)[i12] = o11;
                case 27:
                    o12 = "encodeBytes";
                    o13 = "encode8to7";
                    o14 = "splitBytesToStringArray";
                    o15 = "decodeBytes";
                    o16 = "dropMarker";
                    o17 = "combineStringArrayIntoBytes";
                    o18 = "decode7to8";
                    if (i0 == i7) { block = 41; continue; }
                case 28:
                    if (i0 == i6) { block = 40; continue; }
                case 29:
                    if (i0 == i5) { block = 39; continue; }
                case 30:
                    if (i0 == i4) { block = 38; continue; }
                case 31:
                    if (i0 == i3) { block = 37; continue; }
                case 32:
                    if (i0 == i2) { block = 36; continue; }
                case 33:
                    if (i0 == i1) { block = 35; continue; }
                case 34:
                    ((Object[]) o10)[i7] = o11;
                    block = 42; continue;
                case 35:
                    ((Object[]) o10)[i7] = o18;
                    block = 42; continue;
                case 36:
                    ((Object[]) o10)[i7] = o17;
                    block = 42; continue;
                case 37:
                    ((Object[]) o10)[i7] = o16;
                    block = 42; continue;
                case 38:
                    ((Object[]) o10)[i7] = o15;
                    block = 42; continue;
                case 39:
                    ((Object[]) o10)[i7] = o14;
                    block = 42; continue;
                case 40:
                    ((Object[]) o10)[i7] = o13;
                    block = 42; continue;
                case 41:
                    ((Object[]) o10)[i7] = o12;
                case 42:
                    switch (i0) {
                        case 1: block = 51; continue;
                        case 2: block = 50; continue;
                        case 3: block = 51; continue;
                        case 4: block = 49; continue;
                        case 5: block = 48; continue;
                        case 6: block = 51; continue;
                        case 7: block = 47; continue;
                        case 8: block = 51; continue;
                        case 9: block = 46; continue;
                        case 10: block = 51; continue;
                        case 11: block = 45; continue;
                        case 12: block = 51; continue;
                        case 13: block = 44; continue;
                        case 14: block = 51; continue;
                    }
                case 43:
                    ((Object[]) o10)[i9] = o12;
                    block = 51; continue;
                case 44:
                    ((Object[]) o10)[i9] = o18;
                    block = 51; continue;
                case 45:
                    ((Object[]) o10)[i9] = o17;
                    block = 51; continue;
                case 46:
                    ((Object[]) o10)[i9] = o16;
                    block = 51; continue;
                case 47:
                    ((Object[]) o10)[i9] = o15;
                    block = 51; continue;
                case 48:
                    ((Object[]) o10)[i9] = o14;
                    block = 51; continue;
                case 49:
                    o11 = "addModuloByte";
                    ((Object[]) o10)[i9] = o11;
                    block = 51; continue;
                case 50:
                    ((Object[]) o10)[i9] = o13;
                case 51:
                    o8 = api.java.lang.String.format(o8, o10);
                    if (i0 == i7) { block = 59; continue; }
                case 52:
                    if (i0 == i6) { block = 59; continue; }
                case 53:
                    if (i0 == i5) { block = 59; continue; }
                case 54:
                    if (i0 == i4) { block = 59; continue; }
                case 55:
                    if (i0 == i3) { block = 59; continue; }
                case 56:
                    if (i0 == i2) { block = 59; continue; }
                case 57:
                    if (i0 == i1) { block = 59; continue; }
                case 58:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o8);
                    block = 60; continue;
                case 59:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(o8);
                case 60:
                    throw (Throwable) o0;
            }
        }
    }

    /** b([BI)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.p7.BitEncoding.a(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    i2 = ((byte[]) arg1)[i1];
                    i2 = i2 + arg2;
                    i2 = i2 & 127;
                    i2 = (byte) i2;
                    ((byte[]) arg1)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** c([Ljava/lang/String;)[B */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 11;
                    api.p7.BitEncoding.a(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i2];
                    i4 = ((api.java.lang.String) o4).length();
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    o0 = new byte[i3];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                    i4 = i3;
                case 6:
                    if (i3 >= i2) { block = 11; continue; }
                case 7:
                    o5 = ((Object[]) arg1)[i3];
                    i6 = ((api.java.lang.String) o5).length();
                    i7 = i1;
                case 8:
                    if (i7 >= i6) { block = 10; continue; }
                case 9:
                    i8 = i4 + 1;
                    i9 = ((api.java.lang.String) o5).charAt(i7);
                    i9 = (byte) i9;
                    ((byte[]) o0)[i4] = (byte) i9;
                    i7 = i7 + 1;
                    i4 = i8;
                    block = 8; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** d([B)[B */
    public static Object d(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 13;
                    api.p7.BitEncoding.a(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 * 7;
                    i0 = i0 / 8;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 3:
                    if (i3 >= i0) { block = 8; continue; }
                case 4:
                    i6 = ((byte[]) arg1)[i4];
                    i6 = i6 & 255;
                    i6 = i6 >>> i5;
                    i7 = i4 + 1;
                    i8 = ((byte[]) arg1)[i7];
                    i9 = i5 + 1;
                    i10 = 1;
                    i11 = i10 << i9;
                    i11 = i11 - i10;
                    i8 = i8 & i11;
                    i10 = 7 - i5;
                    i8 = i8 << i10;
                    i6 = i6 + i8;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i3] = (byte) i6;
                    i6 = 6;
                    if (i5 != i6) { block = 6; continue; }
                case 5:
                    i4 = i4 + 2;
                    i5 = i2;
                    block = 7; continue;
                case 6:
                    i4 = i7;
                    i5 = i9;
                case 7:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** e([Ljava/lang/String;)[B */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.p7.BitEncoding.a(i0);
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= 0) { block = 10; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    i1 = ((api.java.lang.String) o1).isEmpty();
                    if (i1 != 0) { block = 10; continue; }
                case 4:
                    o1 = ((Object[]) arg1)[i0];
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    arg1 = api.p7.BitEncoding.f(arg1);
                    arg1 = api.p7.j.a(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    i0 = 8;
                    api.p7.BitEncoding.a(i0);
                case 7:
                    return arg1;
                case 8:
                    i1 = 65535;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    arg1 = api.p7.BitEncoding.f(arg1);
                case 10:
                    arg1 = api.p7.BitEncoding.c(arg1);
                    i0 = 127;
                    api.p7.BitEncoding.b(arg1, i0);
                    arg1 = api.p7.BitEncoding.d(arg1);
                    return arg1;
            }
        }
    }

    /** f([Ljava/lang/String;)[Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.p7.BitEncoding.a(i0);
                case 2:
                    arg1 = ((api.arrays.api_java_lang_String$1) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    i2 = 1;
                    o1 = ((api.java.lang.String) o1).substring(i2);
                    ((Object[]) arg1)[i0] = o1;
                    return arg1;
            }
        }
    }
}
