package lowered.com.fasterxml.jackson.core.sym;

/** com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer */
public final class CharsToNameCanonicalizer {
    public static final int DEFAULT_T_SIZE = 64;
    public static final int HASH_MULT = 33;
    public static final int MAX_COLL_CHAIN_LENGTH = 100;
    public static final int MAX_ENTRIES_FOR_REUSE = 12000;
    public static final int MAX_T_SIZE = 65536;
    /** [Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$Bucket; */
    public Object[] _buckets;
    public boolean _canonicalize;
    public int _flags;
    public boolean _hashShared;
    public int _indexMask;
    public int _longestCollisionList;
    /** Ljava/util/BitSet; */
    public Object _overflows;
    /** Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
    public Object _parent;
    public int _seed;
    public int _size;
    public int _sizeThreshold;
    /** [Ljava/lang/String; */
    public String[] _symbols;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object _tableInfo;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._parent = o0;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed = arg1;
        arg1 = 1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize = arg1;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._flags = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared = arg1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList = arg1;
        oA1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        i0 = 64;
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.createInitial(i0);
        ((api.java.util.concurrent.atomic.AtomicReference) oA1).$init(o0);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo = oA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer;IILcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$TableInfo;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._parent = arg1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo = arg1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._flags = arg2;
        arg1 = api.com.fasterxml.jackson.core.JsonFactory$Feature.CANONICALIZE_FIELD_NAMES;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).enabledIn(arg2);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) arg4).symbols;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols = arg1;
        oA2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) arg4).buckets;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets = oA2;
        arg2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) arg4).size;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size = arg2;
        arg2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) arg4).longestCollisionList;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList = arg2;
        iA1 = java.lang.reflect.Array.getLength(arg1);
        arg2 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer._thresholdSize(iA1);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._sizeThreshold = arg2;
        arg2 = 1;
        iA1 = iA1 - arg2;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._indexMask = iA1;
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared = arg2;
        return;
    }

    /** _addSymbol([CIIII)Ljava/lang/String; */
    public static Object _addSymbol(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).copyArrays();
                    arg4 = 0;
                    oA4 = null;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared = arg4;
                    block = 4; continue;
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._sizeThreshold;
                    if (arg4 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).rehash();
                    arg4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).calcHash(arg1, arg2, arg3);
                    arg5 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashToIndex(arg4);
                case 4:
                    oA4 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) oA4).$init(arg1, arg2, arg3);
                    arg1 = api.com.fasterxml.jackson.core.JsonFactory$Feature.INTERN_FIELD_NAMES;
                    arg2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._flags;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).enabledIn(arg2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    oA4 = ((api.com.fasterxml.jackson.core.util.InternCache) arg1).intern(oA4);
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    iA1 = iA1 + 1;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size = iA1;
                    arg1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    oA2 = ((Object[]) arg1)[arg5];
                    if (oA2 != null) { block = 8; continue; }
                case 7:
                    ((Object[]) arg1)[arg5] = oA4;
                    block = 11; continue;
                case 8:
                    iA1 = arg5 >> 1;
                    oA2 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket.$allocate();
                    oA3 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    oA3 = ((Object[]) oA3)[iA1];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) oA2).$init(oA4, oA3);
                    arg3 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) oA2).length;
                    i0 = 100;
                    if (arg3 <= i0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._handleSpillOverflow(iA1, oA2, arg5);
                    block = 11; continue;
                case 10:
                    oA5 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    ((Object[]) oA5)[iA1] = oA2;
                    iA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList;
                    iA1 = api.java.lang.Math.max(arg3, iA1);
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList = iA1;
                case 11:
                    return oA4;
            }
        }
    }

    /** _findSymbol2([CIILcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$Bucket;)Ljava/lang/String; */
    public static Object _findSymbol2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) arg4).has(arg1, arg2, arg3);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    arg4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) arg4).next;
                    block = 0; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _handleSpillOverflow(ILcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$Bucket;I)V */
    public static void _handleSpillOverflow(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._overflows;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) o0).$init();
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._overflows = o0;
                    ((api.java.util.BitSet) o0).set(arg1);
                    block = 7; continue;
                case 2:
                    i0 = ((api.java.util.BitSet) o0).get(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW;
                    i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._flags;
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 100;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).reportTooManyCollisions(i0);
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize = i0;
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._overflows;
                    ((api.java.util.BitSet) o0).set(arg1);
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    o1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) arg2).symbol;
                    ((Object[]) o0)[arg3] = o1;
                    oA3 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    i0 = 0;
                    o0 = null;
                    ((Object[]) oA3)[arg1] = o0;
                    arg1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    iA2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) arg2).length;
                    arg1 = arg1 - iA2;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size = arg1;
                    arg1 = -1;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList = arg1;
                    return;
            }
        }
    }

    /** _thresholdSize(I)I */
    public static int _thresholdSize(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >> 2;
        arg1 = arg1 - i0;
        return arg1;
    }

    /** copyArrays()V */
    public static void copyArrays(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols = o0;
        o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[].class);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets = o0;
        return;
    }

    /** createRoot()Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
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
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.createRoot(i0);
        return o0;
    }

    /** createRoot(I)Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
    public static Object createRoot$2(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.$allocate();
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0).$init(arg1);
        return o0;
    }

    /** mergeChild(Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$TableInfo;)V */
    public static void mergeChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) arg1).size;
                    o1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.class);
                    i2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) o1).size;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i2 = 12000;
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    iA1 = 64;
                    arg1 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.createInitial(iA1);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo;
                    api.androidx.lifecycle.e.a(o0, o1, arg1);
                    return;
            }
        }
    }

    /** rehash()V */
    public static void rehash(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = i1 + i1;
                    i3 = 0x10000;
                    i4 = 0;
                    o4 = null;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size = i4;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize = i4;
                    i0 = 64;
                    o0 = new api.java.lang.String[i0];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols = o0;
                    i0 = 32;
                    o0 = new api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[i0];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets = o0;
                    i0 = 63;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._indexMask = i0;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared = i4;
                    return;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    o5 = new api.java.lang.String[i2];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols = o5;
                    i5 = i2 >> 1;
                    o5 = new api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[i5];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets = o5;
                    i5 = i2 + -1;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._indexMask = i5;
                    i2 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer._thresholdSize(i2);
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._sizeThreshold = i2;
                    i2 = i4;
                    i5 = i2;
                    i6 = i5;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o7 = ((Object[]) o0)[i2];
                    if (o7 == null) { block = 8; continue; }
                case 5:
                    i5 = i5 + 1;
                    i8 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).calcHash(o7);
                    i8 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashToIndex(i8);
                    o9 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    o10 = ((Object[]) o9)[i8];
                    if (o10 != null) { block = 7; continue; }
                case 6:
                    ((Object[]) o9)[i8] = o7;
                    block = 8; continue;
                case 7:
                    i8 = i8 >> 1;
                    o9 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket.$allocate();
                    o10 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    o10 = ((Object[]) o10)[i8];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o9).$init(o7, o10);
                    o7 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    ((Object[]) o7)[i8] = o9;
                    i7 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o9).length;
                    i6 = api.java.lang.Math.max(i6, i7);
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    i0 = i1 >> 1;
                case 10:
                    if (i4 >= i0) { block = 18; continue; }
                case 11:
                    o1 = ((Object[]) o3)[i4];
                case 12:
                    if (o1 == null) { block = 17; continue; }
                case 13:
                    i5 = i5 + 1;
                    o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o1).symbol;
                    i7 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).calcHash(o2);
                    i7 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashToIndex(i7);
                    o8 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    o9 = ((Object[]) o8)[i7];
                    if (o9 != null) { block = 15; continue; }
                case 14:
                    ((Object[]) o8)[i7] = o2;
                    block = 16; continue;
                case 15:
                    i7 = i7 >> 1;
                    o8 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket.$allocate();
                    o9 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    o9 = ((Object[]) o9)[i7];
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o8).$init(o2, o9);
                    o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    ((Object[]) o2)[i7] = o8;
                    i2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o8).length;
                    i6 = api.java.lang.Math.max(i6, i2);
                case 16:
                    o1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o1).next;
                    block = 12; continue;
                case 17:
                    i4 = i4 + 1;
                    block = 10; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList = i6;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._overflows = o0;
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    if (i5 != i0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.java.lang.Integer.valueOf(i5);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Internal error on SymbolTable.rehash(): had %d entries; now have %d";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _hashToIndex(I)I */
    public static int _hashToIndex(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >>> 15;
        arg1 = arg1 + i0;
        i0 = arg1 << 7;
        arg1 = arg1 ^ i0;
        i0 = arg1 >>> 3;
        arg1 = arg1 + i0;
        i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._indexMask;
        arg1 = arg1 & i0;
        return arg1;
    }

    /** bucketCount()I */
    public static int bucketCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** calcHash(Ljava/lang/String;)I */
    public static int calcHash(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i1 = i1 * 33;
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i1 = i1 + i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** calcHash([CII)I */
    public static int calcHash$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed;
                    arg3 = arg3 + arg2;
                case 1:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 2:
                    i0 = i0 * 33;
                    i1 = ((char[]) arg1)[arg2];
                    i0 = i0 + i1;
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** collisionCount()I */
    public static int collisionCount(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o4).length;
                    i3 = i3 + i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** findSymbol([CIII)Ljava/lang/String; */
    public static Object findSymbol(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    oA4 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) oA4).$init(arg1, arg2, arg3);
                    return oA4;
                case 4:
                    i5 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashToIndex(arg4);
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    o0 = ((Object[]) o0)[i5];
                    if (o0 == null) { block = 15; continue; }
                case 5:
                    i1 = ((api.java.lang.String) o0).length();
                    if (i1 != arg3) { block = 10; continue; }
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    i2 = ((api.java.lang.String) o0).charAt(i1);
                    i3 = arg2 + i1;
                    i3 = ((char[]) arg1)[i3];
                    if (i2 != i3) { block = 10; continue; }
                case 8:
                    i1 = i1 + 1;
                    if (i1 != arg3) { block = 7; continue; }
                case 9:
                    return o0;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    i1 = i5 >> 1;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 15; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o0).has(arg1, arg2, arg3);
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o0).next;
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._findSymbol2(arg1, arg2, arg3, o0);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0)._addSymbol(o1, i2, i3, i4, i5);
                    return arg1;
            }
        }
    }

    /** hashSeed()I */
    public static int hashSeed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed;
        return i0;
    }

    /** makeChild(I)Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
    public static Object makeChild(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.$allocate();
        i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._seed;
        o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo;
        o2 = ((api.java.util.concurrent.atomic.AtomicReference) o2).get();
        o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.class);
        ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0).$init(self, arg1, i1, o2);
        return o0;
    }

    /** maxCollisionLength()I */
    public static int maxCollisionLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._longestCollisionList;
        return i0;
    }

    /** maybeDirty()Z */
    public static int maybeDirty(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared;
        i0 = i0 ^ 1;
        return i0;
    }

    /** release()V */
    public static void release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self).maybeDirty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._parent;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._canonicalize;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.$allocate();
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) o1).$init(self);
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0).mergeChild(o1);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._hashShared = i0;
                case 5:
                    return;
            }
        }
    }

    /** reportTooManyCollisions(I)V */
    public static void reportTooManyCollisions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i2 = 0;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Longest collision chain in symbol table (of size ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = ") now exceeds maximum, ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        oA1 = " -- suspect a DoS attack based on hash collisions";
        ((api.java.lang.StringBuilder) o1).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(oA1);
        throw (Throwable) o0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._tableInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo.class);
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo) o0).size;
                    return i0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    return i0;
            }
        }
    }

    /** verifyInternalConsistency()V */
    public static void verifyInternalConsistency(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._symbols;
                    o4 = ((Object[]) o4)[i2];
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    i3 = i3 + 1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = i0 >> 1;
                case 6:
                    if (i1 >= i0) { block = 11; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._buckets;
                    o2 = ((Object[]) o2)[i1];
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    i3 = i3 + 1;
                    o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) o2).next;
                    block = 8; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    if (i3 != i0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) self)._size;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Internal error: expected internal size %d vs calculated count %d";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
