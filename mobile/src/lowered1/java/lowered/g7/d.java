package lowered.g7;

/** MapBuilder.kt (g7.d) */
public final class d {
    /** Lg7/d$a; */
    public static Object u;
    /** Lg7/d; */
    public static Object v;
    /** [Ljava/lang/Object; */
    public Object[] keysArray;
    /** [Ljava/lang/Object; */
    public Object[] valuesArray;
    /** [I */
    public int[] presenceArray;
    /** [I */
    public int[] hashArray;
    public int maxProbeDistance;
    public int length;
    public int hashShift;
    public int modCount;
    public int size;
    /** Lg7/f; */
    public Object keysView;
    /** Lg7/g; */
    public Object valuesView;
    /** Lg7/e; */
    public Object entriesView;
    public boolean isReadOnly;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g7.MapBuilder$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g7.MapBuilder$a) o0).$init(o1);
        api.g7.d.u = o0;
        o0 = api.g7.d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g7.d) o0).$init(i1);
        i1 = 1;
        ((api.g7.d) o0).isReadOnly = i1;
        api.g7.d.v = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.g7.d) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int initialCapacity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o1 = api.g7.ListBuilder$c.d(initialCapacity);
        o3 = new int[initialCapacity];
        o0 = api.g7.d.u;
        initialCapacity = api.g7.MapBuilder$a.a(o0, initialCapacity);
        o4 = new int[initialCapacity];
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        ((api.g7.d) o0).$init(o1, o2, o3, o4, i5, i6);
        return;
    }

    /** <init>([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V */
    public static void initialize$3(Object self, Object keysArray, Object valuesArray, Object presenceArray, Object hashArray, int maxProbeDistance, int length) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.g7.d) self).keysArray = keysArray;
        ((api.g7.d) self).valuesArray = valuesArray;
        ((api.g7.d) self).presenceArray = presenceArray;
        ((api.g7.d) self).hashArray = hashArray;
        ((api.g7.d) self).maxProbeDistance = maxProbeDistance;
        ((api.g7.d) self).length = length;
        keysArray = api.g7.d.u;
        iA2 = ((api.g7.d) self).getHashSize();
        iA1 = api.g7.MapBuilder$a.b(keysArray, iA2);
        ((api.g7.d) self).hashShift = iA1;
        return;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g7.d) self).modCount;
        i0 = i0 + 1;
        ((api.g7.d) self).modCount = i0;
        return;
    }

    /** a(Lg7/d;)[Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.g7.d) arg1).k();
        return arg1;
    }

    /** b()Lg7/d; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.g7.d.v;
        return o0;
    }

    /** c(Lg7/d;)[Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.g7.d) arg1).keysArray;
        return arg1;
    }

    /** d(Lg7/d;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.g7.d) arg1).length;
        return iA0;
    }

    /** e(Lg7/d;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.g7.d) arg1).modCount;
        return iA0;
    }

    /** g(Lg7/d;)[I */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.g7.d) arg1).presenceArray;
        return arg1;
    }

    /** h(Lg7/d;)[Ljava/lang/Object; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.g7.d) arg1).valuesArray;
        return arg1;
    }

    /** i(Lg7/d;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.g7.d) arg1).O(arg2);
        return;
    }

    /** r(I)V */
    public static void r(Object self, int minCapacity) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (minCapacity < 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.g7.d) self).getCapacity();
                    if (minCapacity <= i0) { block = 7; continue; }
                case 2:
                    o0 = api.f7.AbstractList.e;
                    i1 = ((api.g7.d) self).getCapacity();
                    minCapacity = ((api.f7.AbstractList$a) o0).e(i1, minCapacity);
                    o0 = ((api.g7.d) self).keysArray;
                    o0 = api.g7.ListBuilder$c.e(o0, minCapacity);
                    ((api.g7.d) self).keysArray = o0;
                    o0 = ((api.g7.d) self).valuesArray;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.g7.ListBuilder$c.e(o0, minCapacity);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    ((api.g7.d) self).valuesArray = o0;
                    o0 = ((api.g7.d) self).presenceArray;
                    o0 = api.java.util.Arrays.copyOf$3(o0, minCapacity);
                    o1 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.g7.d) self).presenceArray = o0;
                    o0 = api.g7.d.u;
                    minCapacity = api.g7.MapBuilder$a.a(o0, minCapacity);
                    i0 = ((api.g7.d) self).getHashSize();
                    if (minCapacity <= i0) { block = 7; continue; }
                case 6:
                    ((api.g7.d) self).J(minCapacity);
                case 7:
                    return;
                case 8:
                    oA1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** t(I)V */
    public static void t(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).Q(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.g7.d) self).getHashSize();
                    ((api.g7.d) self).J(arg1);
                    block = 3; continue;
                case 2:
                    i0 = ((api.g7.d) self).length;
                    i0 = i0 + arg1;
                    ((api.g7.d) self).r(i0);
                case 3:
                    return;
            }
        }
    }

    /** A()Ljava/util/Set; */
    public static Object getKeys(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).keysView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.g7.MapBuilder$f.$allocate();
                    ((api.g7.MapBuilder$f) o0).$init(self);
                    ((api.g7.d) self).keysView = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** B()I */
    public static int getSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g7.d) self).size2;
        return i0;
    }

    /** C()Ljava/util/Collection; */
    public static Object getValues(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).valuesView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.g7.MapBuilder$g.$allocate();
                    ((api.g7.MapBuilder$g) o0).$init(self);
                    ((api.g7.d) self).valuesView = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** D(Ljava/lang/Object;)I */
    public static int D(Object self, Object key) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (key == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Object) key).$hashCode();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    key = null;
                case 3:
                    i0 = -1640531527;
                    iA1 = iA1 * i0;
                    i0 = ((api.g7.d) self).hashShift;
                    iA1 = iA1 >>> i0;
                    return iA1;
            }
        }
    }

    /** E()Lg7/d$e; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g7.d$e.$allocate();
        ((api.g7.d$e) o0).$init(self);
        return o0;
    }

    /** F(Ljava/util/Collection;)Z */
    public static int F(Object self, Object from) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) from).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.util.Collection) from).size();
                    ((api.g7.d) self).t(i0);
                    from = ((api.java.util.Collection) from).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) from).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) from).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    i0 = ((api.g7.d) self).G(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 5:
                    i1 = 1;
                    block = 3; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** G(Ljava/util/Map$Entry;)Z */
    public static int G(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) entry).getKey();
                    i0 = ((api.g7.d) self).j(o0);
                    o1 = ((api.g7.d) self).k();
                    i2 = 1;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    entry = ((api.java.util.Map$Entry) entry).getValue();
                    ((Object[]) o1)[i0] = entry;
                    return i2;
                case 2:
                    i0 = -i0;
                    i0 = i0 - i2;
                    o3 = ((Object[]) o1)[i0];
                    o4 = ((api.java.util.Map$Entry) entry).getValue();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o4, o3);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    entry = ((api.java.util.Map$Entry) entry).getValue();
                    ((Object[]) o1)[i0] = entry;
                    return i2;
                case 4:
                    iA1 = 0;
                    entry = null;
                    return iA1;
            }
        }
    }

    /** H(I)Z */
    public static int H(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).keysArray;
                    o0 = ((Object[]) o0)[arg1];
                    i0 = ((api.g7.d) self).D(o0);
                    i1 = ((api.g7.d) self).maxProbeDistance;
                case 1:
                    o2 = ((api.g7.d) self).hashArray;
                    i3 = ((int[]) o2)[i0];
                    i4 = 1;
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    i1 = arg1 + 1;
                    ((int[]) o2)[i0] = i1;
                    o1 = ((api.g7.d) self).presenceArray;
                    ((int[]) o1)[arg1] = i0;
                    return i4;
                case 3:
                    i1 = i1 + -1;
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 5:
                    i2 = i0 + -1;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.g7.d) self).getHashSize();
                    i0 = i0 - i4;
                    block = 1; continue;
                case 7:
                    i0 = i2;
                    block = 1; continue;
            }
        }
    }

    /** J(I)V */
    public static void J(Object self, int newHashSize) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).I();
                    i0 = ((api.g7.d) self).length;
                    i1 = ((api.g7.d) self).size();
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.g7.d) self).n();
                case 2:
                    i0 = ((api.g7.d) self).getHashSize();
                    i1 = 0;
                    o1 = null;
                    if (newHashSize == i0) { block = 4; continue; }
                case 3:
                    o0 = new int[newHashSize];
                    ((api.g7.d) self).hashArray = o0;
                    o0 = api.g7.d.u;
                    newHashSize = api.g7.MapBuilder$a.b(o0, newHashSize);
                    ((api.g7.d) self).hashShift = newHashSize;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.g7.d) self).hashArray;
                    i0 = ((api.g7.d) self).getHashSize();
                    api.f7.i.m(oA1, i1, i1, i0);
                case 5:
                    newHashSize = ((api.g7.d) self).length;
                    if (i1 >= newHashSize) { block = 9; continue; }
                case 6:
                    newHashSize = i1 + 1;
                    i0 = ((api.g7.d) self).H(i1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i1 = newHashSize;
                    block = 5; continue;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 9:
                    return;
            }
        }
    }

    /** L(Ljava/util/Map$Entry;)Z */
    public static int L(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entry";
                    api.kotlin.jvm.internal.Intrinsics.g(entry, o0);
                    ((api.g7.d) self).m();
                    o0 = ((api.java.util.Map$Entry) entry).getKey();
                    i0 = ((api.g7.d) self).v(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.g7.d) self).valuesArray;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((Object[]) o2)[i0];
                    entry = ((api.java.util.Map$Entry) entry).getValue();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o2, entry);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    ((api.g7.d) self).O(i0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** M(I)V */
    public static void M(Object self, int removedHash) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).maxProbeDistance;
                    i0 = i0 * 2;
                    i1 = ((api.g7.d) self).getHashSize();
                    i1 = i1 / 2;
                    i0 = api.z7.l.f(i0, i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i0;
                    i3 = i1;
                    i0 = removedHash;
                case 1:
                    i4 = removedHash + -1;
                    if (removedHash != 0) { block = 3; continue; }
                case 2:
                    removedHash = ((api.g7.d) self).getHashSize();
                    removedHash = removedHash + -1;
                    block = 4; continue;
                case 3:
                    removedHash = i4;
                case 4:
                    i3 = i3 + 1;
                    i4 = ((api.g7.d) self).maxProbeDistance;
                    if (i3 <= i4) { block = 6; continue; }
                case 5:
                    oA1 = ((api.g7.d) self).hashArray;
                    ((int[]) oA1)[i0] = i1;
                    return;
                case 6:
                    o4 = ((api.g7.d) self).hashArray;
                    i5 = ((int[]) o4)[removedHash];
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    ((int[]) o4)[i0] = i1;
                    return;
                case 8:
                    i6 = -1;
                    if (i5 >= 0) { block = 11; continue; }
                case 9:
                    ((int[]) o4)[i0] = i6;
                case 10:
                    i0 = removedHash;
                    i3 = i1;
                    block = 13; continue;
                case 11:
                    o4 = ((api.g7.d) self).keysArray;
                    i7 = i5 + -1;
                    o4 = ((Object[]) o4)[i7];
                    i4 = ((api.g7.d) self).D(o4);
                    i4 = i4 - removedHash;
                    i8 = ((api.g7.d) self).getHashSize();
                    i8 = i8 + -1;
                    i4 = i4 & i8;
                    if (i4 < i3) { block = 13; continue; }
                case 12:
                    o3 = ((api.g7.d) self).hashArray;
                    ((int[]) o3)[i0] = i5;
                    o3 = ((api.g7.d) self).presenceArray;
                    ((int[]) o3)[i7] = i0;
                    block = 10; continue;
                case 13:
                    i2 = i2 + i6;
                    if (i2 >= 0) { block = 1; continue; }
                case 14:
                    oA1 = ((api.g7.d) self).hashArray;
                    ((int[]) oA1)[i0] = i6;
                    return;
            }
        }
    }

    /** N(Ljava/lang/Object;)I */
    public static int N(Object self, Object key) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                    iA1 = ((api.g7.d) self).v(key);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    ((api.g7.d) self).O(iA1);
                    return iA1;
            }
        }
    }

    /** O(I)V */
    public static void O(Object self, int index) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.g7.d) self).keysArray;
        api.g7.ListBuilder$c.f(o0, index);
        o0 = ((api.g7.d) self).presenceArray;
        i0 = ((int[]) o0)[index];
        ((api.g7.d) self).M(i0);
        o0 = ((api.g7.d) self).presenceArray;
        i1 = -1;
        ((int[]) o0)[index] = i1;
        index = ((api.g7.d) self).size();
        index = index + i1;
        ((api.g7.d) self).size2 = index;
        ((api.g7.d) self).I();
        return;
    }

    /** P(Ljava/lang/Object;)Z */
    public static int P(Object self, Object element) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                    iA1 = ((api.g7.d) self).w(element);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    element = null;
                    return iA1;
                case 2:
                    ((api.g7.d) self).O(iA1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** Q(I)Z */
    public static int Q(Object self, int extraCapacity) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).getCapacity();
                    i1 = ((api.g7.d) self).length;
                    i0 = i0 - i1;
                    i2 = ((api.g7.d) self).size();
                    i1 = i1 - i2;
                    if (i0 >= extraCapacity) { block = 4; continue; }
                case 1:
                    i0 = i0 + i1;
                    if (i0 < extraCapacity) { block = 4; continue; }
                case 2:
                    extraCapacity = ((api.g7.d) self).getCapacity();
                    extraCapacity = extraCapacity / 4;
                    if (i1 < extraCapacity) { block = 4; continue; }
                case 3:
                    extraCapacity = 1;
                    block = 5; continue;
                case 4:
                    extraCapacity = 0;
                    oA1 = null;
                case 5:
                    return extraCapacity;
            }
        }
    }

    /** R()Lg7/d$f; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g7.d$f.$allocate();
        ((api.g7.d$f) o0).$init(self);
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                    o0 = api.z7.PrimitiveRanges$h.$allocate();
                    i1 = ((api.g7.d) self).length;
                    i1 = i1 + -1;
                    i2 = 0;
                    o2 = null;
                    ((api.z7.PrimitiveRanges$h) o0).$init(i2, i1);
                    o0 = ((api.z7.Progressions$f) o0).e();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.f7.PrimitiveIterators$I) o0).nextInt();
                    o3 = ((api.g7.d) self).presenceArray;
                    i4 = ((int[]) o3)[i1];
                    if (i4 < 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.g7.d) self).hashArray;
                    ((int[]) o5)[i4] = i2;
                    i4 = -1;
                    ((int[]) o3)[i1] = i4;
                    block = 1; continue;
                case 4:
                    o0 = ((api.g7.d) self).keysArray;
                    i1 = ((api.g7.d) self).length;
                    api.g7.ListBuilder$c.g(o0, i2, i1);
                    o0 = ((api.g7.d) self).valuesArray;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.g7.d) self).length;
                    api.g7.ListBuilder$c.g(o0, i2, i1);
                case 6:
                    ((api.g7.d) self).size2 = i2;
                    ((api.g7.d) self).length = i2;
                    ((api.g7.d) self).I();
                    return;
            }
        }
    }

    /** containsKey(Ljava/lang/Object;)Z */
    public static int containsKey(Object self, Object key) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.g7.d) self).v(key);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    key = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** containsValue(Ljava/lang/Object;)Z */
    public static int containsValue(Object self, Object value) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.g7.d) self).w(value);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    value = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** entrySet()Ljava/util/Set; */
    public static Object entrySet(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.d) self).getEntries();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (other == self) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    other = bridge.Runtime.cast(other, api.java.util.Map.class);
                    iA1 = ((api.g7.d) self).q(other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.g7.d) self).v(key);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    key = null;
                    return key;
                case 2:
                    o0 = ((api.g7.d) self).valuesArray;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    key = ((Object[]) o0)[iA1];
                    return key;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).u();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.g7.MapBuilder$d) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.g7.MapBuilder$b) o0).k();
                    i1 = i1 + i2;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).size();
                    if (i0 != 0) { block = 2; continue; }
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

    /** j(Ljava/lang/Object;)I */
    public static int j(Object self, Object key) throws Throwable {
        Object o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                case 1:
                    i0 = ((api.g7.d) self).D(key);
                    i1 = ((api.g7.d) self).maxProbeDistance;
                    i1 = i1 * 2;
                    i2 = ((api.g7.d) self).getHashSize();
                    i2 = i2 / 2;
                    i1 = api.z7.l.f(i1, i2);
                    i2 = 0;
                    o2 = null;
                case 2:
                    o3 = ((api.g7.d) self).hashArray;
                    i3 = ((int[]) o3)[i0];
                    i4 = 1;
                    if (i3 > 0) { block = 8; continue; }
                case 3:
                    i1 = ((api.g7.d) self).length;
                    i3 = ((api.g7.d) self).getCapacity();
                    if (i1 < i3) { block = 5; continue; }
                case 4:
                    ((api.g7.d) self).t(i4);
                    block = 1; continue;
                case 5:
                    i1 = ((api.g7.d) self).length;
                    i3 = i1 + 1;
                    ((api.g7.d) self).length = i3;
                    o5 = ((api.g7.d) self).keysArray;
                    ((Object[]) o5)[i1] = key;
                    key = ((api.g7.d) self).presenceArray;
                    ((int[]) key)[i1] = i0;
                    key = ((api.g7.d) self).hashArray;
                    ((int[]) key)[i0] = i3;
                    iA1 = ((api.g7.d) self).size();
                    iA1 = iA1 + i4;
                    ((api.g7.d) self).size2 = iA1;
                    ((api.g7.d) self).I();
                    iA1 = ((api.g7.d) self).maxProbeDistance;
                    if (i2 <= iA1) { block = 7; continue; }
                case 6:
                    ((api.g7.d) self).maxProbeDistance = i2;
                case 7:
                    return i1;
                case 8:
                    o5 = ((api.g7.d) self).keysArray;
                    i6 = i3 + -1;
                    o5 = ((Object[]) o5)[i6];
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, key);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    iA1 = -i3;
                    return iA1;
                case 10:
                    i2 = i2 + 1;
                    if (i2 <= i1) { block = 12; continue; }
                case 11:
                    i0 = ((api.g7.d) self).getHashSize();
                    i0 = i0 * 2;
                    ((api.g7.d) self).J(i0);
                    block = 1; continue;
                case 12:
                    i3 = i0 + -1;
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.g7.d) self).getHashSize();
                    i0 = i0 - i4;
                    block = 2; continue;
                case 14:
                    i0 = i3;
                    block = 2; continue;
            }
        }
    }

    /** k()[Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).valuesArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = ((api.g7.d) self).getCapacity();
                    o0 = api.g7.ListBuilder$c.d(i0);
                    ((api.g7.d) self).valuesArray = o0;
                    return o0;
            }
        }
    }

    /** keySet()Ljava/util/Set; */
    public static Object keySet(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.d) self).getKeys();
        return o0;
    }

    /** l()Ljava/util/Map; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                    i0 = 1;
                    ((api.g7.d) self).isReadOnly = i0;
                    i0 = ((api.g7.d) self).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.g7.d.v;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 3:
                    return o0;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).isReadOnly;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).valuesArray;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.g7.d) self).length;
                    if (i1 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.g7.d) self).presenceArray;
                    i3 = ((int[]) o3)[i1];
                    if (i3 < 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.g7.d) self).keysArray;
                    o4 = ((Object[]) o3)[i1];
                    ((Object[]) o3)[i2] = o4;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i1];
                    ((Object[]) o0)[i2] = o3;
                case 5:
                    i2 = i2 + 1;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    o1 = ((api.g7.d) self).keysArray;
                    api.g7.ListBuilder$c.g(o1, i2, i3);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.g7.d) self).length;
                    api.g7.ListBuilder$c.g(o0, i2, i1);
                case 9:
                    ((api.g7.d) self).length = i2;
                    return;
            }
        }
    }

    /** o(Ljava/util/Collection;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "m";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                        i0 = ((api.g7.d) self).p(o0);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i0 != 0) { block = 1; continue; }
                case 5:
                case 6:
                    return i1;
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** p(Ljava/util/Map$Entry;)Z */
    public static int p(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entry";
                    api.kotlin.jvm.internal.Intrinsics.g(entry, o0);
                    o0 = ((api.java.util.Map$Entry) entry).getKey();
                    i0 = ((api.g7.d) self).v(o0);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    entry = null;
                    return iA1;
                case 2:
                    o1 = ((api.g7.d) self).valuesArray;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o0 = ((Object[]) o1)[i0];
                    entry = ((api.java.util.Map$Entry) entry).getValue();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, entry);
                    return iA1;
            }
        }
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object key, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.d) self).m();
                    iA1 = ((api.g7.d) self).j(key);
                    o0 = ((api.g7.d) self).k();
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = -iA1;
                    iA1 = iA1 + -1;
                    o1 = ((Object[]) o0)[iA1];
                    ((Object[]) o0)[iA1] = value;
                    return o1;
                case 2:
                    ((Object[]) o0)[iA1] = value;
                    iA1 = 0;
                    key = null;
                    return key;
            }
        }
    }

    /** putAll(Ljava/util/Map;)V */
    public static void putAll(Object self, Object from) throws Throwable {
        Object o0 = null;
        o0 = "from";
        api.kotlin.jvm.internal.Intrinsics.g(from, o0);
        ((api.g7.d) self).m();
        from = ((api.java.util.Map) from).entrySet();
        ((api.g7.d) self).F(from);
        return;
    }

    /** q(Ljava/util/Map;)Z */
    public static int q(Object self, Object other) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).size();
                    i1 = ((api.java.util.Map) other).size();
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    other = ((api.java.util.Map) other).entrySet();
                    iA1 = ((api.g7.d) self).o(other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.g7.d) self).N(key);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    key = null;
                    return key;
                case 2:
                    o0 = ((api.g7.d) self).valuesArray;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = ((Object[]) o0)[iA1];
                    api.g7.ListBuilder$c.f(o0, iA1);
                    return o1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g7.d) self).getSize();
        return i0;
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
                    i1 = ((api.g7.d) self).size();
                    i1 = i1 * 3;
                    i1 = i1 + 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.g7.d) self).u();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.g7.MapBuilder$d) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 4:
                    ((api.g7.MapBuilder$b) o1).j(o0);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }

    /** u()Lg7/d$b; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g7.MapBuilder$b.$allocate();
        ((api.g7.MapBuilder$b) o0).$init(self);
        return o0;
    }

    /** v(Ljava/lang/Object;)I */
    public static int v(Object self, Object key) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).D(key);
                    i1 = ((api.g7.d) self).maxProbeDistance;
                case 1:
                    o2 = ((api.g7.d) self).hashArray;
                    i2 = ((int[]) o2)[i0];
                    i3 = -1;
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    if (i2 <= 0) { block = 6; continue; }
                case 4:
                    o4 = ((api.g7.d) self).keysArray;
                    i2 = i2 + -1;
                    o4 = ((Object[]) o4)[i2];
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, key);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i1 + i3;
                    if (i1 >= 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    i2 = i0 + -1;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.g7.d) self).getHashSize();
                    i0 = i0 + -1;
                    block = 1; continue;
                case 10:
                    i0 = i2;
                    block = 1; continue;
            }
        }
    }

    /** values()Ljava/util/Collection; */
    public static Object values(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.d) self).getValues();
        return o0;
    }

    /** w(Ljava/lang/Object;)I */
    public static int w(Object self, Object value) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.d) self).length;
                case 1:
                    i1 = -1;
                    i0 = i0 + i1;
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.g7.d) self).presenceArray;
                    i1 = ((int[]) o1)[i0];
                    if (i1 < 0) { block = 1; continue; }
                case 3:
                    o1 = ((api.g7.d) self).valuesArray;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = ((Object[]) o1)[i0];
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, value);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return i0;
                case 5:
                    return i1;
            }
        }
    }

    /** x()I */
    public static int getCapacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.d) self).keysArray;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** y()Ljava/util/Set; */
    public static Object getEntries(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.d) self).entriesView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.g7.MapBuilder$e.$allocate();
                    ((api.g7.MapBuilder$e) o0).$init(self);
                    ((api.g7.d) self).entriesView = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** z()I */
    public static int getHashSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.d) self).hashArray;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }
}
