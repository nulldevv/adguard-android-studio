package lowered.z5;

/** Mode.java (z5.b) */
public final class Mode {
    /** [Lz5/b; */
    public static Object[] $VALUES;
    /** Lz5/b; */
    public static Object ALPHANUMERIC;
    /** Lz5/b; */
    public static Object BYTE;
    /** Lz5/b; */
    public static Object ECI;
    /** Lz5/b; */
    public static Object FNC1_FIRST_POSITION;
    /** Lz5/b; */
    public static Object FNC1_SECOND_POSITION;
    /** Lz5/b; */
    public static Object HANZI;
    /** Lz5/b; */
    public static Object KANJI;
    /** Lz5/b; */
    public static Object NUMERIC;
    /** Lz5/b; */
    public static Object STRUCTURED_APPEND;
    /** Lz5/b; */
    public static Object TERMINATOR;
    public int bits;
    /** [I */
    public int[] characterCountBitsForVersions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        o0 = api.z5.Mode.$allocate();
        i1 = 0;
        o1 = null;
        o2 = new int[] {i1, i1, i1};
        o3 = "TERMINATOR";
        ((api.z5.Mode) o0).$init(o3, i1, o2, i1);
        api.z5.Mode.TERMINATOR = o0;
        o2 = api.z5.Mode.$allocate();
        i3 = 14;
        i4 = 10;
        i5 = 12;
        o3 = new int[] {i4, i5, i3};
        o6 = "NUMERIC";
        i7 = 1;
        ((api.z5.Mode) o2).$init(o6, i7, o3, i7);
        api.z5.Mode.NUMERIC = o2;
        o3 = api.z5.Mode.$allocate();
        i6 = 9;
        i7 = 11;
        i8 = 13;
        o7 = new int[] {i6, i7, i8};
        o9 = "ALPHANUMERIC";
        i10 = 2;
        ((api.z5.Mode) o3).$init(o9, i10, o7, i10);
        api.z5.Mode.ALPHANUMERIC = o3;
        o7 = api.z5.Mode.$allocate();
        i9 = 3;
        o10 = new int[] {i1, i1, i1};
        o11 = "STRUCTURED_APPEND";
        ((api.z5.Mode) o7).$init(o11, i9, o10, i9);
        api.z5.Mode.STRUCTURED_APPEND = o7;
        o9 = api.z5.Mode.$allocate();
        i10 = 16;
        i11 = 8;
        o10 = new int[] {i11, i10, i10};
        o12 = "BYTE";
        i13 = 4;
        ((api.z5.Mode) o9).$init(o12, i13, o10, i13);
        api.z5.Mode.BYTE = o9;
        o10 = api.z5.Mode.$allocate();
        o12 = new int[] {i1, i1, i1};
        o13 = "ECI";
        i14 = 5;
        i15 = 7;
        ((api.z5.Mode) o10).$init(o13, i14, o12, i15);
        api.z5.Mode.ECI = o10;
        o12 = api.z5.Mode.$allocate();
        i13 = 6;
        o8 = new int[] {i11, i4, i5};
        o4 = "KANJI";
        ((api.z5.Mode) o12).$init(o4, i13, o8, i11);
        api.z5.Mode.KANJI = o12;
        o8 = api.z5.Mode.$allocate();
        o4 = "FNC1_FIRST_POSITION";
        o13 = new int[] {i1, i1, i1};
        ((api.z5.Mode) o8).$init(o4, i15, o13, i14);
        api.z5.Mode.FNC1_FIRST_POSITION = o8;
        o13 = api.z5.Mode.$allocate();
        o4 = "FNC1_SECOND_POSITION";
        o1 = new int[] {i1, i1, i1};
        ((api.z5.Mode) o13).$init(o4, i11, o1, i6);
        api.z5.Mode.FNC1_SECOND_POSITION = o13;
        o14 = api.z5.Mode.$allocate();
        o1 = "HANZI";
        i4 = 10;
        o4 = new int[] {i11, i4, i5};
        i5 = 13;
        ((api.z5.Mode) o14).$init(o1, i6, o4, i5);
        api.z5.Mode.HANZI = o14;
        o1 = o2;
        o2 = o3;
        o3 = o7;
        o4 = o9;
        o5 = o10;
        o6 = o12;
        o7 = o8;
        o8 = o13;
        o9 = o14;
        o0 = new api.z5.Mode[] {(api.z5.Mode) o0, (api.z5.Mode) o1, (api.z5.Mode) o2, (api.z5.Mode) o3, (api.z5.Mode) o4, (api.z5.Mode) o5, (api.z5.Mode) o6, (api.z5.Mode) o7, (api.z5.Mode) o8, (api.z5.Mode) o9};
        api.z5.Mode.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I[II)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.z5.Mode) self).characterCountBitsForVersions = arg3;
        ((api.z5.Mode) self).bits = arg4;
        return;
    }

    /** forBits(I)Lz5/b; */
    public static Object forBits(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 20; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 19; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 18; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 17; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 16; continue; }
                case 5:
                    i0 = 5;
                    if (arg1 == i0) { block = 15; continue; }
                case 6:
                    i0 = 7;
                    if (arg1 == i0) { block = 14; continue; }
                case 7:
                    i0 = 8;
                    if (arg1 == i0) { block = 13; continue; }
                case 8:
                    i0 = 9;
                    if (arg1 == i0) { block = 12; continue; }
                case 9:
                    i0 = 13;
                    if (arg1 != i0) { block = 11; continue; }
                case 10:
                    oA0 = api.z5.Mode.HANZI;
                    return oA0;
                case 11:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init();
                    throw (Throwable) oA0;
                case 12:
                    oA0 = api.z5.Mode.FNC1_SECOND_POSITION;
                    return oA0;
                case 13:
                    oA0 = api.z5.Mode.KANJI;
                    return oA0;
                case 14:
                    oA0 = api.z5.Mode.ECI;
                    return oA0;
                case 15:
                    oA0 = api.z5.Mode.FNC1_FIRST_POSITION;
                    return oA0;
                case 16:
                    oA0 = api.z5.Mode.BYTE;
                    return oA0;
                case 17:
                    oA0 = api.z5.Mode.STRUCTURED_APPEND;
                    return oA0;
                case 18:
                    oA0 = api.z5.Mode.ALPHANUMERIC;
                    return oA0;
                case 19:
                    oA0 = api.z5.Mode.NUMERIC;
                    return oA0;
                case 20:
                    oA0 = api.z5.Mode.TERMINATOR;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lz5/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z5.Mode.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z5.Mode.class);
        return arg1;
    }

    /** values()[Lz5/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z5.Mode.$VALUES;
        o0 = ((api.arrays.api_z5_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z5.Mode[].class);
        return o0;
    }

    /** getBits()I */
    public static int getBits(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z5.Mode) self).bits;
        return i0;
    }

    /** getCharacterCountBits(Lz5/c;)I */
    public static int getCharacterCountBits(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.z5.Version) arg1).f();
                    i0 = 9;
                    if (iA1 > i0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 2:
                    i0 = 26;
                    if (iA1 > i0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 2;
                case 5:
                    o0 = ((api.z5.Mode) self).characterCountBitsForVersions;
                    iA1 = ((int[]) o0)[iA1];
                    return iA1;
            }
        }
    }
}
