package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ChildHelper$Bucket */
public final class ChildHelper$Bucket {
    public static final int BITS_PER_WORD = 64;
    public static final long LAST_BIT = -9223372036854775808L;
    public long mData;
    /** Landroidx/recyclerview/widget/ChildHelper$Bucket; */
    public Object mNext;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
        return;
    }

    /** ensureNext()V */
    public static void ensureNext(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ChildHelper$Bucket.$allocate();
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).$init();
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext = o0;
                case 2:
                    return;
            }
        }
    }

    /** clear(I)V */
    public static void clear(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    arg1 = arg1 - i0;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).clear(arg1);
                    block = 4; continue;
                case 3:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l2 = 1L;
                    l2 = l2 << arg1;
                    l2 = ~l2;
                    l0 = l0 & l2;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
                case 4:
                    return;
            }
        }
    }

    /** countOnesBefore(I)I */
    public static int countOnesBefore(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    i1 = 64;
                    l2 = 1L;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    arg1 = api.java.lang.Long.bitCount(l0);
                    return arg1;
                case 3:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l4 = l2 << arg1;
                    l4 = l4 - l2;
                    l0 = l0 & l4;
                    arg1 = api.java.lang.Long.bitCount(l0);
                    return arg1;
                case 4:
                    if (arg1 >= i1) { block = 6; continue; }
                case 5:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l4 = l2 << arg1;
                    l4 = l4 - l2;
                    l0 = l0 & l4;
                    arg1 = api.java.lang.Long.bitCount(l0);
                    return arg1;
                case 6:
                    arg1 = arg1 - i1;
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).countOnesBefore(arg1);
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    i0 = api.java.lang.Long.bitCount(l0);
                    arg1 = arg1 + i0;
                    return arg1;
            }
        }
    }

    /** get(I)Z */
    public static int get(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).ensureNext();
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    arg1 = arg1 - i0;
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).get(arg1);
                    return arg1;
                case 2:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l2 = 1L;
                    l2 = l2 << arg1;
                    l0 = l0 & l2;
                    l2 = 0L;
                    arg1 = Long.compare(l0, l2);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** insert(IZ)V */
    public static void insert(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).ensureNext();
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    arg1 = arg1 - i0;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).insert(arg1, arg2);
                    block = 11; continue;
                case 2:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l2 = -9223372036854775808L;
                    l2 = l2 & l0;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i4;
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    l5 = 1L;
                    l7 = l5 << arg1;
                    l7 = l7 - l5;
                    l5 = l0 & l7;
                    l7 = ~l7;
                    l0 = l0 & l7;
                    l0 = l0 << i4;
                    l0 = l0 | l5;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).set(arg1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).clear(arg1);
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).ensureNext();
                    oA1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) oA1).insert(i3, i2);
                case 11:
                    return;
            }
        }
    }

    /** remove(I)Z */
    public static int remove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).ensureNext();
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    arg1 = arg1 - i0;
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).remove(arg1);
                    return arg1;
                case 2:
                    l0 = 1L;
                    l2 = l0 << arg1;
                    l4 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l6 = l4 & l2;
                    l8 = 0L;
                    arg1 = Long.compare(l6, l8);
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = i6;
                    block = 5; continue;
                case 4:
                    arg1 = i7;
                case 5:
                    l8 = ~l2;
                    l4 = l4 & l8;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l4;
                    l2 = l2 - l0;
                    l0 = l4 & l2;
                    l2 = ~l2;
                    l2 = l2 & l4;
                    l2 = api.java.lang.Long.rotateRight(l2, i6);
                    l0 = l0 | l2;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).get(i7);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 63;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).set(i0);
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).remove(i7);
                case 9:
                    return arg1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).reset();
                case 2:
                    return;
            }
        }
    }

    /** set(I)V */
    public static void set(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).ensureNext();
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    arg1 = arg1 - i0;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).set(arg1);
                    block = 3; continue;
                case 2:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    l2 = 1L;
                    l2 = l2 << arg1;
                    l0 = l0 | l2;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData = l0;
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    o0 = api.java.lang.Long.toBinaryString(l0);
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mNext;
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "xx";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) self).mData;
                    o1 = api.java.lang.Long.toBinaryString(l1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }
}
