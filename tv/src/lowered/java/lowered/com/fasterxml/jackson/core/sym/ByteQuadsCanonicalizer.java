package lowered.com.fasterxml.jackson.core.sym;

/** ByteQuadsCanonicalizer.java (com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) */
public final class ByteQuadsCanonicalizer {
    public static final int DEFAULT_T_SIZE = 64;
    public static final int MAX_ENTRIES_FOR_REUSE = 6000;
    public static final int MAX_T_SIZE = 65536;
    public static final int MIN_HASH_SIZE = 16;
    public static final int MULT = 33;
    public static final int MULT2 = 65599;
    public static final int MULT3 = 31;
    public int _count;
    public boolean _failOnDoS;
    /** [I */
    public int[] _hashArea;
    public boolean _hashShared;
    public int _hashSize;
    public boolean _intern;
    public int _longNameOffset;
    /** [Ljava/lang/String; */
    public String[] _names;
    /** Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public Object _parent;
    public int _secondaryStart;
    public int _seed;
    public int _spilloverEnd;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object _tableInfo;
    public int _tertiaryShift;
    public int _tertiaryStart;

    /** <init>(IZIZ)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._parent = o0;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed = arg3;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern = arg2;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._failOnDoS = arg4;
                    arg2 = 16;
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                    block = 5; continue;
                case 2:
                    arg3 = arg1 + -1;
                    arg3 = arg3 & arg1;
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    if (arg2 >= arg1) { block = 1; continue; }
                case 4:
                    arg2 = arg2 + arg2;
                    block = 3; continue;
                case 5:
                    oA2 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    oA1 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.createInitial(arg1);
                    ((api.java.util.concurrent.atomic.AtomicReference) oA2).$init(oA1);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo = oA2;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;ZIZLcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer$TableInfo;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._parent = arg1;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed = arg3;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern = arg2;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._failOnDoS = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo = arg1;
        iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).count;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = iA1;
        iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).size;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize = iA1;
        iA1 = iA1 << 2;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart = iA1;
        arg2 = iA1 >> 1;
        iA1 = iA1 + arg2;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart = iA1;
        iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).tertiaryShift;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).mainHash;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea = arg1;
        arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).names;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names = arg1;
        iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).spilloverEnd;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd = iA1;
        iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg5).longNameOffset;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._longNameOffset = iA1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared = iA1;
        return;
    }

    /** _appendLongName([II)I */
    public static int _appendLongName(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._longNameOffset;
                    i1 = i0 + arg2;
                    o2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 <= i3) { block = 2; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i1 = i1 - i2;
                    i2 = 4096;
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i2 = api.java.lang.Math.min(i2, i3);
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i1 = api.java.lang.Math.max(i1, i2);
                    i3 = i3 + i1;
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    o1 = api.java.util.Arrays.copyOf$4(o1, i3);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea = o1;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    api.java.lang.System.arraycopy(arg1, i1, o2, i0, arg2);
                    iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._longNameOffset;
                    iA1 = iA1 + arg2;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._longNameOffset = iA1;
                    return i0;
            }
        }
    }

    /** _calcOffset(I)I */
    public static int _calcOffset(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
        i0 = i0 + -1;
        arg1 = arg1 & i0;
        arg1 = arg1 << 2;
        return arg1;
    }

    /** _calcTertiaryShift(I)I */
    public static int _calcTertiaryShift(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 >> 2;
                    i0 = 64;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = 4;
                    return arg1;
                case 2:
                    i0 = 256;
                    if (arg1 > i0) { block = 4; continue; }
                case 3:
                    arg1 = 5;
                    return arg1;
                case 4:
                    i0 = 1024;
                    if (arg1 > i0) { block = 6; continue; }
                case 5:
                    arg1 = 6;
                    return arg1;
                case 6:
                    arg1 = 7;
                    return arg1;
            }
        }
    }

    /** _checkNeedForRehash()Z */
    public static int _checkNeedForRehash(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i2 = 1;
                    i1 = i1 >> i2;
                    if (i0 <= i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                    i0 = i0 - i1;
                    i0 = i0 >> 2;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    i3 = i1 + 1;
                    i3 = i3 >> 7;
                    if (i0 > i3) { block = 3; continue; }
                case 2:
                    l0 = Double.doubleToRawLongBits((double) i1);
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    l3 = Double.doubleToRawLongBits((double) i3);
                    l5 = 4605380978949069210L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l3));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** _findOffsetForAdd(I)I */
    public static int _findOffsetForAdd(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(arg1);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = i0 + 3;
                    i2 = ((int[]) o1)[i2];
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._checkNeedForRehash();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._resizeAndFindOffsetForAdd(arg1);
                    return arg1;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i3 = i0 >> 3;
                    i3 = i3 << 2;
                    i2 = i2 + i3;
                    i3 = i2 + 3;
                    i3 = ((int[]) o1)[i3];
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i4 = i3 + 2;
                    i0 = i0 >> i4;
                    i0 = i0 << i3;
                    i2 = i2 + i0;
                    i0 = 1;
                    i0 = i0 << i3;
                    i0 = i0 + i2;
                case 7:
                    if (i2 >= i0) { block = 11; continue; }
                case 8:
                    i3 = i2 + 3;
                    i3 = ((int[]) o1)[i3];
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i2 = i2 + 4;
                    block = 7; continue;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    i1 = i0 + 4;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd = i1;
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i2 = i2 << 3;
                    if (i1 < i2) { block = 15; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._failOnDoS;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._reportTooManyCollisions();
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._resizeAndFindOffsetForAdd(arg1);
                    return arg1;
                case 15:
                    return i0;
            }
        }
    }

    /** _findSecondary(II)Ljava/lang/String; */
    public static Object _findSecondary(Object self, int arg1, int arg2) throws Throwable {
        Object o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i2 = i1 + 2;
                    arg1 = arg1 >> i2;
                    arg1 = arg1 << i1;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = 1;
                    i1 = i2 << i1;
                    i1 = i1 + i0;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i0 >= i1) { block = 8; continue; }
                case 2:
                    i4 = i0 + 3;
                    i4 = ((int[]) oA1)[i4];
                    i5 = ((int[]) oA1)[i0];
                    if (arg2 != i5) { block = 5; continue; }
                case 3:
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 5:
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    if (i0 >= i1) { block = 14; continue; }
                case 10:
                    i1 = ((int[]) oA1)[i0];
                    if (arg2 != i1) { block = 13; continue; }
                case 11:
                    i1 = i0 + 3;
                    i1 = ((int[]) oA1)[i1];
                    if (i2 != i1) { block = 13; continue; }
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 13:
                    i0 = i0 + 4;
                    block = 9; continue;
                case 14:
                    return o3;
            }
        }
    }

    /** _findSecondary(III)Ljava/lang/String; */
    public static Object _findSecondary$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i2 = i1 + 2;
                    arg1 = arg1 >> i2;
                    arg1 = arg1 << i1;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = 1;
                    i1 = i2 << i1;
                    i1 = i1 + i0;
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    if (i0 >= i1) { block = 9; continue; }
                case 2:
                    i4 = i0 + 3;
                    i4 = ((int[]) oA1)[i4];
                    i5 = ((int[]) oA1)[i0];
                    if (arg2 != i5) { block = 6; continue; }
                case 3:
                    i5 = i0 + 1;
                    i5 = ((int[]) oA1)[i5];
                    if (arg3 != i5) { block = 6; continue; }
                case 4:
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 6:
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    return o2;
                case 8:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                case 10:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    if (i0 >= i1) { block = 16; continue; }
                case 11:
                    i1 = ((int[]) oA1)[i0];
                    if (arg2 != i1) { block = 15; continue; }
                case 12:
                    i1 = i0 + 1;
                    i1 = ((int[]) oA1)[i1];
                    if (arg3 != i1) { block = 15; continue; }
                case 13:
                    i1 = i0 + 3;
                    i1 = ((int[]) oA1)[i1];
                    if (i3 != i1) { block = 15; continue; }
                case 14:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 15:
                    i0 = i0 + 4;
                    block = 10; continue;
                case 16:
                    return o2;
            }
        }
    }

    /** _findSecondary(IIII)Ljava/lang/String; */
    public static Object _findSecondary$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i2 = i1 + 2;
                    arg1 = arg1 >> i2;
                    arg1 = arg1 << i1;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = 1;
                    i1 = i2 << i1;
                    i1 = i1 + i0;
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    if (i0 >= i1) { block = 10; continue; }
                case 2:
                    i4 = i0 + 3;
                    i4 = ((int[]) oA1)[i4];
                    i5 = ((int[]) oA1)[i0];
                    if (arg2 != i5) { block = 7; continue; }
                case 3:
                    i5 = i0 + 1;
                    i5 = ((int[]) oA1)[i5];
                    if (arg3 != i5) { block = 7; continue; }
                case 4:
                    i5 = i0 + 2;
                    i5 = ((int[]) oA1)[i5];
                    if (arg4 != i5) { block = 7; continue; }
                case 5:
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 7:
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                case 11:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    if (i0 >= i1) { block = 18; continue; }
                case 12:
                    i1 = ((int[]) oA1)[i0];
                    if (arg2 != i1) { block = 17; continue; }
                case 13:
                    i1 = i0 + 1;
                    i1 = ((int[]) oA1)[i1];
                    if (arg3 != i1) { block = 17; continue; }
                case 14:
                    i1 = i0 + 2;
                    i1 = ((int[]) oA1)[i1];
                    if (arg4 != i1) { block = 17; continue; }
                case 15:
                    i1 = i0 + 3;
                    i1 = ((int[]) oA1)[i1];
                    if (i3 != i1) { block = 17; continue; }
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 17:
                    i0 = i0 + 4;
                    block = 11; continue;
                case 18:
                    return o2;
            }
        }
    }

    /** _findSecondary(II[II)Ljava/lang/String; */
    public static Object _findSecondary$4(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i2 = i1 + 2;
                    arg1 = arg1 >> i2;
                    arg1 = arg1 << i1;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = 1;
                    i1 = i2 << i1;
                    i1 = i1 + i0;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 9; continue; }
                case 2:
                    i3 = i0 + 3;
                    i3 = ((int[]) oA1)[i3];
                    i4 = ((int[]) oA1)[i0];
                    if (arg2 != i4) { block = 6; continue; }
                case 3:
                    if (arg4 != i3) { block = 6; continue; }
                case 4:
                    i4 = i0 + 1;
                    i4 = ((int[]) oA1)[i4];
                    i4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifyLongName(arg3, arg4, i4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 6:
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    return o2;
                case 8:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                case 10:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    if (i0 >= i1) { block = 16; continue; }
                case 11:
                    i1 = ((int[]) oA1)[i0];
                    if (arg2 != i1) { block = 15; continue; }
                case 12:
                    i1 = i0 + 3;
                    i1 = ((int[]) oA1)[i1];
                    if (arg4 != i1) { block = 15; continue; }
                case 13:
                    i1 = i0 + 1;
                    i1 = ((int[]) oA1)[i1];
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifyLongName(arg3, arg4, i1);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 15:
                    i0 = i0 + 4;
                    block = 10; continue;
                case 16:
                    return o2;
            }
        }
    }

    /** _resizeAndFindOffsetForAdd(I)I */
    public static int _resizeAndFindOffsetForAdd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).rehash();
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(arg1);
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i1 = arg1 + 3;
                    i1 = ((int[]) o0)[i1];
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i2 = arg1 >> 3;
                    i2 = i2 << 2;
                    i1 = i1 + i2;
                    i2 = i1 + 3;
                    i2 = ((int[]) o0)[i2];
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift;
                    i3 = i2 + 2;
                    arg1 = arg1 >> i3;
                    arg1 = arg1 << i2;
                    i1 = i1 + arg1;
                    arg1 = 1;
                    arg1 = arg1 << i2;
                    arg1 = arg1 + i1;
                case 5:
                    if (i1 >= arg1) { block = 9; continue; }
                case 6:
                    i2 = i1 + 3;
                    i2 = ((int[]) o0)[i2];
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i1 = i1 + 4;
                    block = 5; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    i0 = arg1 + 4;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd = i0;
                    return arg1;
            }
        }
    }

    /** _spilloverStart()I */
    public static int _spilloverStart(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
        i1 = i0 << 3;
        i1 = i1 - i0;
        return i1;
    }

    /** _verifyLongName([III)Z */
    public static int _verifyLongName(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (arg2) {
                        case 4: block = 17; continue;
                        case 5: block = 13; continue;
                        case 6: block = 9; continue;
                        case 7: block = 5; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifyLongName2(arg1, arg2, arg3);
                    return iA1;
                case 2:
                    arg2 = ((int[]) arg1)[i2];
                    i3 = arg3 + 1;
                    arg3 = ((int[]) o0)[arg3];
                    if (arg2 == arg3) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg2 = i1;
                    arg3 = i3;
                    block = 6; continue;
                case 5:
                    arg2 = i2;
                case 6:
                    i3 = arg2 + 1;
                    arg2 = ((int[]) arg1)[arg2];
                    i4 = arg3 + 1;
                    arg3 = ((int[]) o0)[arg3];
                    if (arg2 == arg3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    arg3 = i4;
                    block = 10; continue;
                case 9:
                    i3 = i2;
                case 10:
                    arg2 = i3 + 1;
                    i3 = ((int[]) arg1)[i3];
                    i4 = arg3 + 1;
                    arg3 = ((int[]) o0)[arg3];
                    if (i3 == arg3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    arg3 = i4;
                    block = 14; continue;
                case 13:
                    arg2 = i2;
                case 14:
                    i3 = arg2 + 1;
                    arg2 = ((int[]) arg1)[arg2];
                    i4 = arg3 + 1;
                    arg3 = ((int[]) o0)[arg3];
                    if (arg2 == arg3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    arg3 = i4;
                    block = 18; continue;
                case 17:
                    i3 = i2;
                case 18:
                    arg2 = i3 + 1;
                    i4 = ((int[]) arg1)[i3];
                    i5 = arg3 + 1;
                    i6 = ((int[]) o0)[arg3];
                    if (i4 == i6) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i4 = i3 + 2;
                    arg2 = ((int[]) arg1)[arg2];
                    i6 = arg3 + 2;
                    i5 = ((int[]) o0)[i5];
                    if (arg2 == i5) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i3 = i3 + 3;
                    arg2 = ((int[]) arg1)[i4];
                    arg3 = arg3 + 3;
                    i4 = ((int[]) o0)[i6];
                    if (arg2 == i4) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    iA1 = ((int[]) arg1)[i3];
                    arg2 = ((int[]) o0)[arg3];
                    if (iA1 == arg2) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i1;
            }
        }
    }

    /** _verifyLongName2([III)Z */
    public static int _verifyLongName2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = i1 + 1;
                    i1 = ((int[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i4 = arg3 + 1;
                    arg3 = ((int[]) o3)[arg3];
                    if (i1 == arg3) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    if (i2 < arg2) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    i1 = i2;
                    arg3 = i4;
                    block = 1; continue;
            }
        }
    }

    /** _verifySharing()V */
    public static void _verifySharing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea = o0;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared = i0;
                case 2:
                    return;
            }
        }
    }

    /** createRoot()Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public static Object createRoot() throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        i2 = (int) l0;
        i3 = 32;
        l0 = l0 >>> i3;
        i0 = (int) l0;
        i2 = i2 + i0;
        i0 = i2 | 1;
        o0 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.createRoot(i0);
        return o0;
    }

    /** createRoot(I)Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public static Object createRoot$2(int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.$allocate();
        i1 = 64;
        i2 = 1;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).$init(i1, i2, arg1, i2);
        return o0;
    }

    /** mergeChild(Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer$TableInfo;)V */
    public static void mergeChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) arg1).count;
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.class);
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) o1).count;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i2 = 6000;
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    iA1 = 64;
                    arg1 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.createInitial(iA1);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo;
                    api.androidx.lifecycle.e.a(o0, o1, arg1);
                    return;
            }
        }
    }

    /** nukeSymbols(Z)V */
    public static void nukeSymbols(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = i0;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd = i1;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i1 = i1 << 3;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._longNameOffset = i1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    api.java.util.Arrays.fill$2(oA1, i0);
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i0 = 0;
                    o0 = null;
                    api.java.util.Arrays.fill(oA1, o0);
                case 2:
                    return;
            }
        }
    }

    /** rehash()V */
    public static void rehash(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o11 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared = i0;
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    o2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    i5 = i3 + i3;
                    i6 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
                    i7 = 0x10000;
                    i8 = 1;
                    if (i5 <= i7) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).nukeSymbols(i8);
                    return;
                case 2:
                    i7 = java.lang.reflect.Array.getLength(o1);
                    i9 = 3;
                    i3 = i3 << i9;
                    i7 = i7 + i3;
                    o3 = new int[i7];
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea = o3;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize = i5;
                    i3 = i5 << 2;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart = i3;
                    i7 = i3 >> 1;
                    i3 = i3 + i7;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart = i3;
                    i3 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer._calcTertiaryShift(i5);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryShift = i3;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i3 = i3 << i8;
                    o3 = new api.java.lang.String[i3];
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names = o3;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).nukeSymbols(i0);
                    i3 = 16;
                    o3 = new int[i3];
                    i5 = i0;
                    i7 = i5;
                case 3:
                    if (i5 >= i6) { block = 16; continue; }
                case 4:
                    i10 = i5 + 3;
                    i10 = ((int[]) o1)[i10];
                    if (i10 != 0) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    i7 = i7 + 1;
                    i11 = i5 >> 2;
                    o11 = ((Object[]) o2)[i11];
                    if (i10 == i8) { block = 14; continue; }
                case 7:
                    i12 = 2;
                    if (i10 == i12) { block = 13; continue; }
                case 8:
                    if (i10 == i9) { block = 12; continue; }
                case 9:
                    i12 = java.lang.reflect.Array.getLength(o3);
                    if (i10 <= i12) { block = 11; continue; }
                case 10:
                    o3 = new int[i10];
                case 11:
                    i12 = i5 + 1;
                    i12 = ((int[]) o1)[i12];
                    api.java.lang.System.arraycopy(o1, i12, o3, i0, i10);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).addName(o11, o3, i10);
                    block = 15; continue;
                case 12:
                    i10 = ((int[]) o1)[i5];
                    ((int[]) o3)[i0] = i10;
                    i10 = i5 + 1;
                    i10 = ((int[]) o1)[i10];
                    ((int[]) o3)[i8] = i10;
                    i10 = i5 + 2;
                    i10 = ((int[]) o1)[i10];
                    ((int[]) o3)[i12] = i10;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).addName(o11, o3, i9);
                    block = 15; continue;
                case 13:
                    i10 = ((int[]) o1)[i5];
                    ((int[]) o3)[i0] = i10;
                    i10 = i5 + 1;
                    i10 = ((int[]) o1)[i10];
                    ((int[]) o3)[i8] = i10;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).addName(o11, o3, i12);
                    block = 15; continue;
                case 14:
                    i10 = ((int[]) o1)[i5];
                    ((int[]) o3)[i0] = i10;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).addName(o11, o3, i8);
                case 15:
                    i5 = i5 + 4;
                    block = 3; continue;
                case 16:
                    if (i7 != i4) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed rehash(): old count=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i4);
                    o2 = ", copyCount=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i7);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _reportTooManyCollisions()V */
    public static void _reportTooManyCollisions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i1 = 1024;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Spill-over slots in symbol table with ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " entries, hash area of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " slots is now full (all ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i2 = i2 >> 3;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addName(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object addName(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifySharing();
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o0).intern(arg1);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg2);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    ((int[]) o1)[i0] = arg2;
                    arg2 = i0 + 3;
                    i2 = 1;
                    ((int[]) o1)[arg2] = i2;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i0 = i0 >> 2;
                    ((Object[]) oA2)[i0] = arg1;
                    arg2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    arg2 = arg2 + i2;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = arg2;
                    return arg1;
            }
        }
    }

    /** addName(Ljava/lang/String;II)Ljava/lang/String; */
    public static Object addName$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifySharing();
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o0).intern(arg1);
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg2);
                    block = 5; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg2, arg3);
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    ((int[]) o1)[i0] = arg2;
                    arg2 = i0 + 1;
                    ((int[]) o1)[arg2] = arg3;
                    arg2 = i0 + 3;
                    arg3 = 2;
                    ((int[]) o1)[arg2] = arg3;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg3 = i0 >> 2;
                    ((Object[]) oA2)[arg3] = arg1;
                    arg2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    arg2 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = arg2;
                    return arg1;
            }
        }
    }

    /** addName(Ljava/lang/String;III)Ljava/lang/String; */
    public static Object addName$3(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifySharing();
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o0).intern(arg1);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg2, arg3, arg4);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    ((int[]) o1)[i0] = arg2;
                    arg2 = i0 + 1;
                    ((int[]) o1)[arg2] = arg3;
                    arg2 = i0 + 2;
                    ((int[]) o1)[arg2] = arg4;
                    arg2 = i0 + 3;
                    arg3 = 3;
                    ((int[]) o1)[arg2] = arg3;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg3 = i0 >> 2;
                    ((Object[]) oA2)[arg3] = arg1;
                    arg2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    arg2 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = arg2;
                    return arg1;
            }
        }
    }

    /** addName(Ljava/lang/String;[II)Ljava/lang/String; */
    public static Object addName$4(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifySharing();
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._intern;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o0).intern(arg1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 1;
                    if (arg3 == i2) { block = 8; continue; }
                case 3:
                    if (arg3 == i1) { block = 7; continue; }
                case 4:
                    i3 = 3;
                    if (arg3 == i3) { block = 6; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg2, arg3);
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(i0);
                    o4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    ((int[]) o4)[i3] = i0;
                    iA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._appendLongName(arg2, arg3);
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i4 = i3 + 1;
                    ((int[]) o0)[i4] = iA2;
                    iA2 = i3 + 3;
                    ((int[]) o0)[iA2] = arg3;
                    block = 9; continue;
                case 6:
                    arg3 = ((int[]) arg2)[i0];
                    i4 = ((int[]) arg2)[i2];
                    i5 = ((int[]) arg2)[i1];
                    arg3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg3, i4, i5);
                    arg3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(arg3);
                    o4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i0 = ((int[]) arg2)[i0];
                    ((int[]) o4)[arg3] = i0;
                    i0 = arg3 + 1;
                    i5 = ((int[]) arg2)[i2];
                    ((int[]) o4)[i0] = i5;
                    i0 = arg3 + 2;
                    iA2 = ((int[]) arg2)[i1];
                    ((int[]) o4)[i0] = iA2;
                    iA2 = arg3 + 3;
                    ((int[]) o4)[iA2] = i3;
                    i3 = arg3;
                    block = 9; continue;
                case 7:
                    arg3 = ((int[]) arg2)[i0];
                    i3 = ((int[]) arg2)[i2];
                    arg3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg3, i3);
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(arg3);
                    oA3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i0 = ((int[]) arg2)[i0];
                    ((int[]) oA3)[i3] = i0;
                    i0 = i3 + 1;
                    iA2 = ((int[]) arg2)[i2];
                    ((int[]) oA3)[i0] = iA2;
                    iA2 = i3 + 3;
                    ((int[]) oA3)[iA2] = i1;
                    block = 9; continue;
                case 8:
                    arg3 = ((int[]) arg2)[i0];
                    arg3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg3);
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findOffsetForAdd(arg3);
                    oA3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    iA2 = ((int[]) arg2)[i0];
                    ((int[]) oA3)[i3] = iA2;
                    iA2 = i3 + 3;
                    ((int[]) oA3)[iA2] = i2;
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg3 = i3 >> 2;
                    ((Object[]) arg2)[arg3] = arg1;
                    iA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    iA2 = iA2 + i2;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count = iA2;
                    return arg1;
            }
        }
    }

    /** bucketCount()I */
    public static int bucketCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
        return i0;
    }

    /** calcHash(I)I */
    public static int calcHash(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
        arg1 = arg1 ^ i0;
        i0 = arg1 >>> 16;
        arg1 = arg1 + i0;
        i0 = arg1 << 3;
        arg1 = arg1 ^ i0;
        i0 = arg1 >>> 12;
        arg1 = arg1 + i0;
        return arg1;
    }

    /** calcHash(II)I */
    public static int calcHash$2(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = arg1 >>> 15;
        arg1 = arg1 + i0;
        i0 = arg1 >>> 9;
        arg1 = arg1 ^ i0;
        arg2 = arg2 * 33;
        arg1 = arg1 + arg2;
        arg2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
        arg1 = arg1 ^ arg2;
        arg2 = arg1 >>> 16;
        arg1 = arg1 + arg2;
        arg2 = arg1 >>> 4;
        arg1 = arg1 ^ arg2;
        arg2 = arg1 << 3;
        arg1 = arg1 + arg2;
        return arg1;
    }

    /** calcHash(III)I */
    public static int calcHash$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
        arg1 = arg1 ^ i0;
        i0 = arg1 >>> 9;
        arg1 = arg1 + i0;
        arg1 = arg1 * 31;
        arg1 = arg1 + arg2;
        arg1 = arg1 * 33;
        arg2 = arg1 >>> 15;
        arg1 = arg1 + arg2;
        arg1 = arg1 ^ arg3;
        arg2 = arg1 >>> 4;
        arg1 = arg1 + arg2;
        arg2 = arg1 >>> 15;
        arg1 = arg1 + arg2;
        arg2 = arg1 << 9;
        arg1 = arg1 ^ arg2;
        return arg1;
    }

    /** calcHash([II)I */
    public static int calcHash$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg2 < i0) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i0 = ((int[]) arg1)[i0];
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
                    i0 = i0 ^ i1;
                    i1 = i0 >>> 9;
                    i0 = i0 + i1;
                    i1 = 1;
                    i1 = ((int[]) arg1)[i1];
                    i0 = i0 + i1;
                    i1 = i0 >>> 15;
                    i0 = i0 + i1;
                    i0 = i0 * 33;
                    i1 = 2;
                    i1 = ((int[]) arg1)[i1];
                    i0 = i0 ^ i1;
                    i1 = i0 >>> 4;
                    i0 = i0 + i1;
                    i1 = 3;
                case 2:
                    if (i1 >= arg2) { block = 4; continue; }
                case 3:
                    i2 = ((int[]) arg1)[i1];
                    i3 = i2 >> 21;
                    i2 = i2 ^ i3;
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = 0x1003f;
                    i0 = i0 * iA1;
                    iA1 = i0 >>> 19;
                    i0 = i0 + iA1;
                    iA1 = i0 << 5;
                    iA1 = iA1 ^ i0;
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** findName(I)Ljava/lang/String; */
    public static Object findName(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg1);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = i0 + 3;
                    i2 = ((int[]) o1)[i2];
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 != i4) { block = 3; continue; }
                case 1:
                    i2 = ((int[]) o1)[i0];
                    if (i2 != arg1) { block = 5; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i0 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[i0];
                    return oA1;
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return o3;
                case 5:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i5 = i0 >> 3;
                    i5 = i5 << 2;
                    i2 = i2 + i5;
                    i5 = i2 + 3;
                    i5 = ((int[]) o1)[i5];
                    if (i5 != i4) { block = 8; continue; }
                case 6:
                    i1 = ((int[]) o1)[i2];
                    if (i1 != arg1) { block = 10; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    i0 = i2 >> 2;
                    oA1 = ((Object[]) oA1)[i0];
                    return oA1;
                case 8:
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    return o3;
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findSecondary(i0, arg1);
                    return oA1;
            }
        }
    }

    /** findName(II)Ljava/lang/String; */
    public static Object findName$2(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg1, arg2);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = i0 + 3;
                    i2 = ((int[]) o1)[i2];
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    if (i2 != i4) { block = 4; continue; }
                case 1:
                    i2 = ((int[]) o1)[i0];
                    if (arg1 != i2) { block = 6; continue; }
                case 2:
                    i2 = i0 + 1;
                    i2 = ((int[]) o1)[i2];
                    if (arg2 != i2) { block = 6; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i5 = i0 >> 3;
                    i5 = i5 << i4;
                    i2 = i2 + i5;
                    i5 = i2 + 3;
                    i5 = ((int[]) o1)[i5];
                    if (i5 != i4) { block = 10; continue; }
                case 7:
                    i3 = ((int[]) o1)[i2];
                    if (arg1 != i3) { block = 12; continue; }
                case 8:
                    i3 = i2 + 1;
                    i1 = ((int[]) o1)[i3];
                    if (arg2 != i1) { block = 12; continue; }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i2 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 10:
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    return o3;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findSecondary(i0, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** findName(III)Ljava/lang/String; */
    public static Object findName$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg1, arg2, arg3);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(i0);
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i2 = i0 + 3;
                    i2 = ((int[]) o1)[i2];
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    if (i2 != i4) { block = 5; continue; }
                case 1:
                    i2 = ((int[]) o1)[i0];
                    if (arg1 != i2) { block = 7; continue; }
                case 2:
                    i2 = i0 + 1;
                    i2 = ((int[]) o1)[i2];
                    if (i2 != arg2) { block = 7; continue; }
                case 3:
                    i2 = i0 + 2;
                    i2 = ((int[]) o1)[i2];
                    if (i2 != arg3) { block = 7; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i0 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 5:
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i5 = i0 >> 3;
                    i5 = i5 << 2;
                    i2 = i2 + i5;
                    i5 = i2 + 3;
                    i5 = ((int[]) o1)[i5];
                    if (i5 != i4) { block = 12; continue; }
                case 8:
                    i3 = ((int[]) o1)[i2];
                    if (arg1 != i3) { block = 14; continue; }
                case 9:
                    i3 = i2 + 1;
                    i3 = ((int[]) o1)[i3];
                    if (i3 != arg2) { block = 14; continue; }
                case 10:
                    i3 = i2 + 2;
                    i1 = ((int[]) o1)[i3];
                    if (i1 != arg3) { block = 14; continue; }
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i2 >> 2;
                    oA1 = ((Object[]) oA1)[arg2];
                    return oA1;
                case 12:
                    if (i5 != 0) { block = 14; continue; }
                case 13:
                    return o3;
                case 14:
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findSecondary(i0, arg1, arg2, arg3);
                    return oA1;
            }
        }
    }

    /** findName([II)Ljava/lang/String; */
    public static Object findName$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 2;
                    if (arg2 >= i0) { block = 8; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i2 = 1;
                    if (arg2 == i2) { block = 7; continue; }
                case 2:
                    if (arg2 == i1) { block = 6; continue; }
                case 3:
                    i3 = 3;
                    if (arg2 == i3) { block = 5; continue; }
                case 4:
                    arg1 = "";
                    return arg1;
                case 5:
                    arg2 = ((int[]) arg1)[i0];
                    i0 = ((int[]) arg1)[i2];
                    iA1 = ((int[]) arg1)[i1];
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).findName(arg2, i0, iA1);
                    return arg1;
                case 6:
                    arg2 = ((int[]) arg1)[i0];
                    iA1 = ((int[]) arg1)[i2];
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).findName(arg2, iA1);
                    return arg1;
                case 7:
                    iA1 = ((int[]) arg1)[i0];
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).findName(iA1);
                    return arg1;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).calcHash(arg1, arg2);
                    i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._calcOffset(i0);
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i4 = i2 + 3;
                    i4 = ((int[]) o3)[i4];
                    i5 = ((int[]) o3)[i2];
                    if (i0 != i5) { block = 12; continue; }
                case 9:
                    if (i4 != arg2) { block = 12; continue; }
                case 10:
                    i5 = i2 + 1;
                    i5 = ((int[]) o3)[i5];
                    i5 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifyLongName(arg1, arg2, i5);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i2 >> 2;
                    arg1 = ((Object[]) arg1)[arg2];
                    return arg1;
                case 12:
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 14:
                    i4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i5 = i2 >> 3;
                    i5 = i5 << i1;
                    i4 = i4 + i5;
                    i5 = i4 + 3;
                    i5 = ((int[]) o3)[i5];
                    i6 = ((int[]) o3)[i4];
                    if (i0 != i6) { block = 18; continue; }
                case 15:
                    if (i5 != arg2) { block = 18; continue; }
                case 16:
                    i5 = i4 + 1;
                    i3 = ((int[]) o3)[i5];
                    i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._verifyLongName(arg1, arg2, i3);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._names;
                    arg2 = i4 >> 2;
                    arg1 = ((Object[]) arg1)[arg2];
                    return arg1;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._findSecondary(i2, i0, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** hashSeed()I */
    public static int hashSeed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
        return i0;
    }

    /** makeChild(I)Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public static Object makeChild(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.$allocate();
        o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.INTERN_FIELD_NAMES;
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o0).enabledIn(arg1);
        i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._seed;
        o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW;
        i4 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o0).enabledIn(arg1);
        oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReference) oA1).get();
        o5 = oA1;
        o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.class);
        o0 = o6;
        o1 = self;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).$init(o1, i2, i3, i4, o5);
        return o6;
    }

    /** maybeDirty()Z */
    public static int maybeDirty(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared;
        i0 = i0 ^ 1;
        return i0;
    }

    /** primaryCount()I */
    public static int primaryCount(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = ((int[]) o3)[i2];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                case 4:
                    i2 = i2 + 4;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** release()V */
    public static void release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._parent;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).maybeDirty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._parent;
                    o1 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.$allocate();
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) o1).$init(self);
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).mergeChild(o1);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashShared = i0;
                case 3:
                    return;
            }
        }
    }

    /** secondaryCount()I */
    public static int secondaryCount(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._secondaryStart;
                    i0 = i0 + 3;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = ((int[]) o3)[i0];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tableInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo.class);
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo) o0).count;
                    return i0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
                    return i0;
            }
        }
    }

    /** spilloverCount()I */
    public static int spilloverCount(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverEnd;
        i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._spilloverStart();
        i0 = i0 - i1;
        i0 = i0 >> 2;
        return i0;
    }

    /** tertiaryCount()I */
    public static int tertiaryCount(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._tertiaryStart;
                    i0 = i0 + 3;
                    i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i1 = i1 + i0;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = ((int[]) o3)[i0];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i0 = i0 + 4;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).primaryCount();
        i1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).secondaryCount();
        i2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).tertiaryCount();
        i3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).spilloverCount();
        i4 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self).totalCount();
        o5 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.class;
        o6 = ((api.java.lang.Class) o5).getName();
        i5 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._count;
        o7 = api.java.lang.Integer.valueOf(i5);
        i5 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
        o8 = api.java.lang.Integer.valueOf(i5);
        o9 = api.java.lang.Integer.valueOf(i0);
        o10 = api.java.lang.Integer.valueOf(i1);
        o11 = api.java.lang.Integer.valueOf(i2);
        o12 = api.java.lang.Integer.valueOf(i3);
        i0 = i0 + i1;
        i0 = i0 + i2;
        i0 = i0 + i3;
        o13 = api.java.lang.Integer.valueOf(i0);
        o14 = api.java.lang.Integer.valueOf(i4);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o6, (api.java.lang.Object) o7, (api.java.lang.Object) o8, (api.java.lang.Object) o9, (api.java.lang.Object) o10, (api.java.lang.Object) o11, (api.java.lang.Object) o12, (api.java.lang.Object) o13, (api.java.lang.Object) o14};
        o1 = "[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** totalCount()I */
    public static int totalCount(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashSize;
                    i1 = 3;
                    i0 = i0 << i1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) self)._hashArea;
                    i3 = ((int[]) o3)[i1];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i1 = i1 + 4;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }
}
