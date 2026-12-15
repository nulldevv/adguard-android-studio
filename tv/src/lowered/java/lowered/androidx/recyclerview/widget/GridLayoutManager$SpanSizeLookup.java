package lowered.androidx.recyclerview.widget;

/** GridLayoutManager.java (androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) */
public abstract class GridLayoutManager$SpanSizeLookup {
    public boolean mCacheSpanGroupIndices;
    public boolean mCacheSpanIndices;
    /** Landroid/util/SparseIntArray; */
    public Object mSpanGroupIndexCache;
    /** Landroid/util/SparseIntArray; */
    public Object mSpanIndexCache;

    /** getSpanSize(I)I */
    public abstract int getSpanSize(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache = o0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanIndices = i0;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanGroupIndices = i0;
        return;
    }

    /** findFirstKeyLessThan(Landroid/util/SparseIntArray;I)I */
    public static int findFirstKeyLessThan(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseIntArray) arg1).size();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 > i0) { block = 5; continue; }
                case 2:
                    i2 = i1 + i0;
                    i2 = i2 >>> 1;
                    i3 = ((api.android.util.SparseIntArray) arg1).keyAt(i2);
                    if (i3 >= arg2) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                    i1 = i2;
                    block = 1; continue;
                case 4:
                    i2 = i2 + -1;
                    i0 = i2;
                    block = 1; continue;
                case 5:
                    i1 = i1 + -1;
                    if (i1 < 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.android.util.SparseIntArray) arg1).size();
                    if (i1 >= arg2) { block = 8; continue; }
                case 7:
                    iA0 = ((api.android.util.SparseIntArray) arg1).keyAt(i1);
                    return iA0;
                case 8:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** getCachedSpanGroupIndex(II)I */
    public static int getCachedSpanGroupIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanGroupIndices;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanGroupIndex(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    i1 = -1;
                    i0 = ((api.android.util.SparseIntArray) o0).get(arg1, i1);
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanGroupIndex(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    ((api.android.util.SparseIntArray) o0).put(arg1, arg2);
                    return arg2;
            }
        }
    }

    /** getCachedSpanIndex(II)I */
    public static int getCachedSpanIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanIndices;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanIndex(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache;
                    i1 = -1;
                    i0 = ((api.android.util.SparseIntArray) o0).get(arg1, i1);
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanIndex(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache;
                    ((api.android.util.SparseIntArray) o0).put(arg1, arg2);
                    return arg2;
            }
        }
    }

    /** getSpanGroupIndex(II)I */
    public static int getSpanGroupIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanGroupIndices;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    i0 = api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.findFirstKeyLessThan(o0, arg1);
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    i2 = ((api.android.util.SparseIntArray) o2).get(i0);
                    i3 = i0 + 1;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getCachedSpanIndex(i0, arg2);
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(i0);
                    i4 = i4 + i0;
                    if (i4 != arg2) { block = 5; continue; }
                case 3:
                    i2 = i2 + 1;
                    i4 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(arg1);
                case 6:
                    if (i3 >= arg1) { block = 12; continue; }
                case 7:
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(i3);
                    i4 = i4 + i5;
                    if (i4 != arg2) { block = 9; continue; }
                case 8:
                    i2 = i2 + 1;
                    i4 = i1;
                    block = 11; continue;
                case 9:
                    if (i4 <= arg2) { block = 11; continue; }
                case 10:
                    i2 = i2 + 1;
                    i4 = i5;
                case 11:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 12:
                    i4 = i4 + i0;
                    if (i4 <= arg2) { block = 14; continue; }
                case 13:
                    i2 = i2 + 1;
                case 14:
                    return i2;
            }
        }
    }

    /** getSpanIndex(II)I */
    public static int getSpanIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanIndices;
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache;
                    i2 = api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.findFirstKeyLessThan(o2, arg1);
                    if (i2 < 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache;
                    i3 = ((api.android.util.SparseIntArray) o3).get(i2);
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(i2);
                    i3 = i3 + i4;
                    block = 11; continue;
                case 5:
                    i2 = i1;
                    i3 = i2;
                case 6:
                    if (i2 >= arg1) { block = 12; continue; }
                case 7:
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).getSpanSize(i2);
                    i3 = i3 + i4;
                    if (i3 != arg2) { block = 9; continue; }
                case 8:
                    i3 = i1;
                    block = 11; continue;
                case 9:
                    if (i3 <= arg2) { block = 11; continue; }
                case 10:
                    i3 = i4;
                case 11:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 12:
                    i0 = i0 + i3;
                    if (i0 > arg2) { block = 14; continue; }
                case 13:
                    return i3;
                case 14:
                    return i1;
            }
        }
    }

    /** invalidateSpanGroupIndexCache()V */
    public static void invalidateSpanGroupIndexCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
        ((api.android.util.SparseIntArray) o0).clear();
        return;
    }

    /** invalidateSpanIndexCache()V */
    public static void invalidateSpanIndexCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanIndexCache;
        ((api.android.util.SparseIntArray) o0).clear();
        return;
    }

    /** isSpanGroupIndexCacheEnabled()Z */
    public static int isSpanGroupIndexCacheEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanGroupIndices;
        return i0;
    }

    /** isSpanIndexCacheEnabled()Z */
    public static int isSpanIndexCacheEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanIndices;
        return i0;
    }

    /** setSpanGroupIndexCacheEnabled(Z)V */
    public static void setSpanGroupIndexCacheEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    ((api.android.util.SparseIntArray) o0).clear();
                case 2:
                    ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanGroupIndices = arg1;
                    return;
            }
        }
    }

    /** setSpanIndexCacheEnabled(Z)V */
    public static void setSpanIndexCacheEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mSpanGroupIndexCache;
                    ((api.android.util.SparseIntArray) o0).clear();
                case 2:
                    ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) self).mCacheSpanIndices = arg1;
                    return;
            }
        }
    }
}
