package lowered.androidx.arch.core.internal;

/** SafeIterableMap.java (androidx.arch.core.internal.SafeIterableMap) */
public final class SafeIterableMap {
    /** Landroidx/arch/core/internal/SafeIterableMap$Entry; */
    public Object mEnd;
    /** Ljava/util/WeakHashMap; */
    public Object mIterators;
    public int mSize;
    /** Landroidx/arch/core/internal/SafeIterableMap$Entry; */
    public Object mStart;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) o0).$init();
        ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize = i0;
        return;
    }

    /** descendingIterator()Ljava/util/Iterator; */
    public static Object descendingIterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.arch.core.internal.SafeIterableMap$DescendingIterator.$allocate();
        o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd;
        o2 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart;
        ((api.androidx.arch.core.internal.SafeIterableMap$DescendingIterator) o0).$init(o1, o2);
        o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators;
        o2 = api.java.lang.Boolean.FALSE;
        ((api.java.util.WeakHashMap) o1).put(o0, o2);
        return o0;
    }

    /** eldest()Ljava/util/Map$Entry; */
    public static Object eldest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.arch.core.internal.SafeIterableMap ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.arch.core.internal.SafeIterableMap.class);
                    i1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).size();
                    i3 = ((api.androidx.arch.core.internal.SafeIterableMap) arg1).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).iterator();
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) arg1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 8:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Iterator) arg1).next();
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    if (o4 != null) { block = 13; continue; }
                case 11:
                    if (o3 == null) { block = 7; continue; }
                case 12:
                    i3 = ((api.java.util.Map$Entry) o3).$equals(o4);
                    if (i3 != 0) { block = 7; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.java.util.Iterator) o1).hasNext();
                    if (i1 != 0) { block = 17; continue; }
                case 15:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = i2;
                case 18:
                    return i0;
            }
        }
    }

    /** get(Ljava/lang/Object;)Landroidx/arch/core/internal/SafeIterableMap$Entry; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart;
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mKey;
                    i1 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mNext;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    i2 = ((api.java.util.Map$Entry) o2).$hashCode();
                    i1 = i1 + i2;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.arch.core.internal.SafeIterableMap$AscendingIterator.$allocate();
        o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart;
        o2 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd;
        ((api.androidx.arch.core.internal.SafeIterableMap$AscendingIterator) o0).$init(o1, o2);
        o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators;
        o2 = api.java.lang.Boolean.FALSE;
        ((api.java.util.WeakHashMap) o1).put(o0, o2);
        return o0;
    }

    /** iteratorWithAdditions()Landroidx/arch/core/internal/SafeIterableMap$IteratorWithAdditions; */
    public static Object iteratorWithAdditions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions) o0).$init(self);
        o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators;
        o2 = api.java.lang.Boolean.FALSE;
        ((api.java.util.WeakHashMap) o1).put(o0, o2);
        return o0;
    }

    /** newest()Ljava/util/Map$Entry; */
    public static Object newest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd;
        return o0;
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/arch/core/internal/SafeIterableMap$Entry; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.arch.core.internal.SafeIterableMap$Entry.$allocate();
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).$init(arg1, arg2);
                    iA1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize;
                    iA1 = iA1 + 1;
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize = iA1;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart = o0;
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd = o0;
                    return o0;
                case 2:
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mNext = o0;
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mPrevious = arg1;
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd = o0;
                    return o0;
            }
        }
    }

    /** putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object putIfAbsent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o0).mValue;
                    return arg1;
                case 2:
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).put(arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).get(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize;
                    i1 = i1 + -1;
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize = i1;
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators;
                    i1 = ((api.java.util.WeakHashMap) o1).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mIterators;
                    o1 = ((api.java.util.WeakHashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.arch.core.internal.SafeIterableMap$SupportRemove.class);
                    ((api.androidx.arch.core.internal.SafeIterableMap$SupportRemove) o2).supportRemove(arg1);
                    block = 4; continue;
                case 6:
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mPrevious;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mNext;
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o1).mNext = o2;
                    block = 9; continue;
                case 8:
                    o2 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mNext;
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mStart = o2;
                case 9:
                    o2 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mNext;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) o2).mPrevious = o1;
                    block = 12; continue;
                case 11:
                    ((api.androidx.arch.core.internal.SafeIterableMap) self).mEnd = o1;
                case 12:
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mNext = o0;
                    ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mPrevious = o0;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap$Entry) arg1).mValue;
                    return arg1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.arch.core.internal.SafeIterableMap) self).mSize;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) self).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 4:
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
