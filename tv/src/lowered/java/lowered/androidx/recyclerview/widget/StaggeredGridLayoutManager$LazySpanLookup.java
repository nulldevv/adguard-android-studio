package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup */
public final class StaggeredGridLayoutManager$LazySpanLookup {
    public static final int MIN_SIZE = 10;
    /** [I */
    public int[] mData;
    /** Ljava/util/List; */
    public Object mFullSpanItems;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** invalidateFullSpansAfter(I)I */
    public static int invalidateFullSpansAfter(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).getFullSpanItem(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o2).remove(o0);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    i0 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i0) { block = 9; continue; }
                case 6:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o3).mPosition;
                    if (i3 < arg1) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    i2 = i1;
                case 10:
                    if (i2 == i1) { block = 12; continue; }
                case 11:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    oA1 = ((api.java.util.List) oA1).get(i2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o0).remove(i2);
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) oA1).mPosition;
                    return arg1;
                case 12:
                    return i1;
            }
        }
    }

    /** offsetFullSpansForAddition(II)V */
    public static void offsetFullSpansForAddition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o1).mPosition;
                    if (i2 >= arg1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = i2 + arg2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o1).mPosition = i2;
                case 7:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }

    /** offsetFullSpansForRemoval(II)V */
    public static void offsetFullSpansForRemoval(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = arg1 + arg2;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 10; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o2).mPosition;
                    if (i3 >= arg1) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    if (i3 >= i1) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o2).remove(i0);
                    block = 9; continue;
                case 8:
                    i3 = i3 - arg2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o2).mPosition = i3;
                case 9:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 10:
                    return;
            }
        }
    }

    /** addFullSpanItem(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;)V */
    public static void addFullSpanItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 9; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o2).mPosition;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) arg1).mPosition;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o3).remove(i1);
                case 6:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o2).mPosition;
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) arg1).mPosition;
                    if (i2 < i3) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o0).add(i1, arg1);
                    return;
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    api.java.util.Arrays.fill$2(o0, i1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems = o0;
                    return;
            }
        }
    }

    /** ensureSize(I)V */
    public static void ensureSize(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    arg1 = api.java.lang.Math.max(arg1, i0);
                    arg1 = arg1 + 1;
                    oA1 = new int[arg1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData = oA1;
                    api.java.util.Arrays.fill$2(oA1, i1);
                    block = 4; continue;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).sizeForPosition(arg1);
                    oA1 = new int[arg1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData = oA1;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o0, i3, oA1, i3, i2);
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i2 = java.lang.reflect.Array.getLength(oA1);
                    api.java.util.Arrays.fill$2(oA1, i0, i2, i1);
                case 4:
                    return;
            }
        }
    }

    /** forceInvalidateAfter(I)I */
    public static int forceInvalidateAfter(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o1).mPosition;
                    if (i1 < arg1) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    ((api.java.util.List) o1).remove(i0);
                case 5:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).invalidateAfter(arg1);
                    return arg1;
            }
        }
    }

    /** getFirstFullSpanItemInRange(IIIZ)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem; */
    public static Object getFirstFullSpanItemInRange(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 13; continue; }
                case 4:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o3).mPosition;
                    if (i4 < arg2) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    if (i4 < arg1) { block = 12; continue; }
                case 7:
                    if (arg3 == 0) { block = 11; continue; }
                case 8:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o3).mGapDir;
                    if (i4 == arg3) { block = 11; continue; }
                case 9:
                    if (arg4 == 0) { block = 12; continue; }
                case 10:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o3).mHasUnwantedGapAfter;
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    return o3;
                case 12:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 13:
                    return o1;
            }
        }
    }

    /** getFullSpanItem(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem; */
    public static Object getFullSpanItem(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mFullSpanItems;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o2).mPosition;
                    if (i3 != arg1) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** getSpan(I)I */
    public static int getSpan(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
                case 4:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** invalidateAfter(I)I */
    public static int invalidateAfter(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).invalidateFullSpansAfter(arg1);
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    api.java.util.Arrays.fill$2(o0, arg1, i2, i1);
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    return arg1;
                case 6:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i0 = i0 + 1;
                    api.java.util.Arrays.fill$2(o2, arg1, i0, i1);
                    return i0;
            }
        }
    }

    /** offsetForAddition(II)V */
    public static void offsetForAddition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = arg1 + arg2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).ensureSize(i0);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 - arg1;
                    i2 = i2 - arg2;
                    api.java.lang.System.arraycopy(o1, arg1, o1, i0, i2);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i2 = -1;
                    api.java.util.Arrays.fill$2(o1, arg1, i0, i2);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).offsetFullSpansForAddition(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** offsetForRemoval(II)V */
    public static void offsetForRemoval(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = arg1 + arg2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).ensureSize(i0);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 - arg1;
                    i2 = i2 - arg2;
                    api.java.lang.System.arraycopy(o1, i0, o1, arg1, i2);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 - arg2;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = -1;
                    api.java.util.Arrays.fill$2(o0, i1, i2, i3);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).offsetFullSpansForRemoval(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setSpan(ILandroidx/recyclerview/widget/StaggeredGridLayoutManager$Span;)V */
    public static void setSpan(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).ensureSize(arg1);
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
        iA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg2).mIndex;
        ((int[]) o0)[arg1] = iA2;
        return;
    }

    /** sizeForPosition(I)I */
    public static int sizeForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) self).mData;
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i0 > arg1) { block = 3; continue; }
                case 2:
                    i0 = i0 * 2;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }
}
