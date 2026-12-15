package lowered.androidx.recyclerview.widget;

/** DiffUtil.java (androidx.recyclerview.widget.DiffUtil$DiffResult) */
public final class DiffUtil$DiffResult {
    public static final int FLAG_CHANGED = 2;
    public static final int FLAG_IGNORE = 16;
    public static final int FLAG_MASK = 31;
    public static final int FLAG_MOVED_CHANGED = 4;
    public static final int FLAG_MOVED_NOT_CHANGED = 8;
    public static final int FLAG_NOT_CHANGED = 1;
    public static final int FLAG_OFFSET = 5;
    public static final int NO_POSITION = -1;
    /** Landroidx/recyclerview/widget/DiffUtil$Callback; */
    public Object mCallback;
    public boolean mDetectMoves;
    /** [I */
    public int[] mNewItemStatuses;
    public int mNewListSize;
    /** [I */
    public int[] mOldItemStatuses;
    public int mOldListSize;
    /** Ljava/util/List; */
    public Object mSnakes;

    /** <init>(Landroidx/recyclerview/widget/DiffUtil$Callback;Ljava/util/List;[I[IZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes = arg2;
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses = arg3;
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses = arg4;
        iA2 = 0;
        arg2 = null;
        api.java.util.Arrays.fill$2(arg3, iA2);
        api.java.util.Arrays.fill$2(arg4, iA2);
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback = arg1;
        iA2 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) arg1).getOldListSize();
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldListSize = iA2;
        iA1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) arg1).getNewListSize();
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewListSize = iA1;
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mDetectMoves = arg5;
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).addRootSnake();
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).findMatchingItems();
        return;
    }

    /** addRootSnake()V */
    public static void addRootSnake(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.DiffUtil$Snake.class);
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).x;
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).y;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.recyclerview.widget.DiffUtil$Snake.$allocate();
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).$init();
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).x = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).y = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).removal = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).size = i1;
                    ((api.androidx.recyclerview.widget.DiffUtil$Snake) o0).reverse = i1;
                    o2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    ((api.java.util.List) o2).add(i1, o0);
                case 7:
                    return;
            }
        }
    }

    /** dispatchAdditions(Ljava/util/List;Landroidx/recyclerview/widget/ListUpdateCallback;III)V */
    public static void dispatchAdditions(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mDetectMoves;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onInserted(arg3, arg4);
                    return;
                case 2:
                    i0 = 1;
                    arg4 = arg4 - i0;
                case 3:
                    if (arg4 < 0) { block = 16; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    i2 = arg5 + arg4;
                    i1 = ((int[]) o1)[i2];
                    i3 = i1 & 31;
                    if (i3 == 0) { block = 12; continue; }
                case 5:
                    i4 = 4;
                    if (i3 == i4) { block = 10; continue; }
                case 6:
                    i5 = 8;
                    if (i3 == i5) { block = 10; continue; }
                case 7:
                    i1 = 16;
                    if (i3 != i1) { block = 9; continue; }
                case 8:
                    o1 = api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o1).$init(i2, arg3, i3);
                    ((api.java.util.List) arg1).add(o1);
                    block = 15; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA3 = "unknown flag for pos ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append(i2);
                    oA3 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    lA3 = (long) i3;
                    oA3 = api.java.lang.Long.toBinaryString(lA3);
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    i1 = i1 >> 5;
                    o5 = api.androidx.recyclerview.widget.DiffUtil$DiffResult.removePostponedUpdate(arg1, i1, i0);
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o5).currentPos;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onMoved(i5, arg3);
                    if (i3 != i4) { block = 15; continue; }
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o3).getChangePayload(i1, i2);
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onChanged(arg3, i0, o1);
                    block = 15; continue;
                case 12:
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onInserted(arg3, i0);
                    o1 = ((api.java.util.List) arg1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.class);
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).currentPos;
                    i3 = i3 + i0;
                    ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).currentPos = i3;
                    block = 13; continue;
                case 15:
                    arg4 = arg4 + -1;
                    block = 3; continue;
                case 16:
                    return;
            }
        }
    }

    /** dispatchRemovals(Ljava/util/List;Landroidx/recyclerview/widget/ListUpdateCallback;III)V */
    public static void dispatchRemovals(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mDetectMoves;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onRemoved(arg3, arg4);
                    return;
                case 2:
                    i0 = 1;
                    arg4 = arg4 - i0;
                case 3:
                    if (arg4 < 0) { block = 16; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    i2 = arg5 + arg4;
                    i1 = ((int[]) o1)[i2];
                    i3 = i1 & 31;
                    if (i3 == 0) { block = 12; continue; }
                case 5:
                    i4 = 4;
                    if (i3 == i4) { block = 10; continue; }
                case 6:
                    i5 = 8;
                    if (i3 == i5) { block = 10; continue; }
                case 7:
                    i1 = 16;
                    if (i3 != i1) { block = 9; continue; }
                case 8:
                    o1 = api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.$allocate();
                    i3 = arg3 + arg4;
                    ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o1).$init(i2, i3, i0);
                    ((api.java.util.List) arg1).add(o1);
                    block = 15; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA3 = "unknown flag for pos ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append(i2);
                    oA3 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    lA3 = (long) i3;
                    oA3 = api.java.lang.Long.toBinaryString(lA3);
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    i1 = i1 >> 5;
                    i5 = 0;
                    o5 = null;
                    o5 = api.androidx.recyclerview.widget.DiffUtil$DiffResult.removePostponedUpdate(arg1, i1, i5);
                    i6 = arg3 + arg4;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o5).currentPos;
                    i7 = i7 - i0;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onMoved(i6, i7);
                    if (i3 != i4) { block = 15; continue; }
                case 11:
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o5).currentPos;
                    i3 = i3 - i0;
                    o4 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o4).getChangePayload(i2, i1);
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onChanged(i3, i0, o1);
                    block = 15; continue;
                case 12:
                    i1 = arg3 + arg4;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg2).onRemoved(i1, i0);
                    o1 = ((api.java.util.List) arg1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.class);
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).currentPos;
                    i3 = i3 - i0;
                    ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).currentPos = i3;
                    block = 13; continue;
                case 15:
                    arg4 = arg4 + -1;
                    block = 3; continue;
                case 16:
                    return;
            }
        }
    }

    /** findAddition(III)V */
    public static void findAddition(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    i1 = arg1 + -1;
                    i0 = ((int[]) o0)[i1];
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).findMatchingItem(arg1, arg2, arg3, i0);
                    return;
            }
        }
    }

    /** findMatchingItem(IIIZ)Z */
    public static int findMatchingItem(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 + -1;
                    i1 = arg1;
                    i0 = arg2;
                    block = 3; continue;
                case 2:
                    i0 = arg1 + -1;
                    i1 = i0;
                case 3:
                    if (arg3 < 0) { block = 20; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    o2 = ((api.java.util.List) o2).get(arg3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.DiffUtil$Snake.class);
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o2).x;
                    i4 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o2).size;
                    i3 = i3 + i4;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o2).y;
                    i5 = i5 + i4;
                    i4 = 4;
                    i6 = 8;
                    i7 = 1;
                    if (arg4 == 0) { block = 12; continue; }
                case 5:
                    i1 = i1 - i7;
                case 6:
                    if (i1 < i3) { block = 19; continue; }
                case 7:
                    oA2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    arg2 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) oA2).areItemsTheSame(i1, i0);
                    if (arg2 == 0) { block = 11; continue; }
                case 8:
                    oA1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    arg1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) oA1).areContentsTheSame(i1, i0);
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    i4 = i6;
                case 10:
                    oA1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    arg2 = i1 << 5;
                    arg2 = arg2 | 16;
                    ((int[]) oA1)[i0] = arg2;
                    oA1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    arg2 = i0 << 5;
                    arg2 = arg2 | i4;
                    ((int[]) oA1)[i1] = arg2;
                    return i7;
                case 11:
                    i1 = i1 + -1;
                    block = 6; continue;
                case 12:
                    arg2 = arg2 - i7;
                case 13:
                    if (arg2 < i5) { block = 19; continue; }
                case 14:
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o1).areItemsTheSame(i0, arg2);
                    if (i1 == 0) { block = 18; continue; }
                case 15:
                    oA3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    arg3 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) oA3).areContentsTheSame(i0, arg2);
                    if (arg3 == 0) { block = 17; continue; }
                case 16:
                    i4 = i6;
                case 17:
                    oA3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    arg1 = arg1 - i7;
                    arg4 = arg2 << 5;
                    arg4 = arg4 | 16;
                    ((int[]) oA3)[arg1] = arg4;
                    oA3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    arg1 = arg1 << 5;
                    arg1 = arg1 | i4;
                    ((int[]) oA3)[arg2] = arg1;
                    return i7;
                case 18:
                    arg2 = arg2 + -1;
                    block = 13; continue;
                case 19:
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o2).x;
                    arg2 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o2).y;
                    arg3 = arg3 + -1;
                    block = 3; continue;
                case 20:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** findMatchingItems()V */
    public static void findMatchingItems(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldListSize;
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewListSize;
                    o2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 1;
                    i2 = i2 - i3;
                case 1:
                    if (i2 < 0) { block = 14; continue; }
                case 2:
                    o4 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.DiffUtil$Snake.class);
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).x;
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).size;
                    i5 = i5 + i6;
                    i7 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).y;
                    i7 = i7 + i6;
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mDetectMoves;
                    if (i6 == 0) { block = 7; continue; }
                case 3:
                    if (i0 <= i5) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).findAddition(i0, i1, i2);
                    i0 = i0 + -1;
                    block = 3; continue;
                case 5:
                    if (i1 <= i7) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).findRemoval(i0, i1, i2);
                    i1 = i1 + -1;
                    block = 5; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).size;
                    if (i0 >= i1) { block = 13; continue; }
                case 9:
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).x;
                    i1 = i1 + i0;
                    i5 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).y;
                    i5 = i5 + i0;
                    o6 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    i6 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o6).areContentsTheSame(i1, i5);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i6 = i3;
                    block = 12; continue;
                case 11:
                    i6 = 2;
                case 12:
                    o7 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    i8 = i5 << 5;
                    i8 = i8 | i6;
                    ((int[]) o7)[i1] = i8;
                    o7 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    i1 = i1 << 5;
                    i1 = i1 | i6;
                    ((int[]) o7)[i5] = i1;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 13:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).x;
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o4).y;
                    i2 = i2 + -1;
                    block = 1; continue;
                case 14:
                    return;
            }
        }
    }

    /** findRemoval(III)V */
    public static void findRemoval(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    i1 = arg2 + -1;
                    i0 = ((int[]) o0)[i1];
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).findMatchingItem(arg1, arg2, arg3, i0);
                    return;
            }
        }
    }

    /** removePostponedUpdate(Ljava/util/List;IZ)Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate; */
    public static Object removePostponedUpdate(Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.class);
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).posInOwnerList;
                    if (i3 != arg2) { block = 11; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) o2).removal;
                    if (i3 != arg3) { block = 11; continue; }
                case 4:
                    ((api.java.util.List) arg1).remove(i0);
                case 5:
                    arg2 = ((api.java.util.List) arg1).size();
                    if (i0 >= arg2) { block = 10; continue; }
                case 6:
                    oA1 = ((api.java.util.List) arg1).get(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate.class);
                    i3 = ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) oA1).currentPos;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    i4 = i1;
                    block = 9; continue;
                case 8:
                    i4 = -1;
                case 9:
                    i3 = i3 + i4;
                    ((api.androidx.recyclerview.widget.DiffUtil$PostponedUpdate) oA1).currentPos = i3;
                    i0 = i0 + 1;
                    block = 5; continue;
                case 10:
                    return o2;
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** convertNewPositionToOld(I)I */
    public static int convertNewPositionToOld(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewListSize;
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewItemStatuses;
                    arg1 = ((int[]) o0)[arg1];
                    i0 = arg1 & 31;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = -1;
                    return arg1;
                case 4:
                    arg1 = arg1 >> 5;
                    return arg1;
                case 5:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index out of bounds - passed position = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", new list size = ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewListSize;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** convertOldPositionToNew(I)I */
    public static int convertOldPositionToNew(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldListSize;
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    arg1 = ((int[]) o0)[arg1];
                    i0 = arg1 & 31;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = -1;
                    return arg1;
                case 4:
                    arg1 = arg1 >> 5;
                    return arg1;
                case 5:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index out of bounds - passed position = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", old list size = ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldListSize;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** dispatchUpdatesTo(Landroidx/recyclerview/widget/ListUpdateCallback;)V */
    public static void dispatchUpdatesTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.BatchingListUpdateCallback ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.BatchingListUpdateCallback.class);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.recyclerview.widget.BatchingListUpdateCallback.$allocate();
                    ((api.androidx.recyclerview.widget.BatchingListUpdateCallback) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldListSize;
                    i2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mNewListSize;
                    o3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    i3 = ((api.java.util.List) o3).size();
                    i7 = 1;
                    i3 = i3 - i7;
                    i8 = i2;
                    i9 = i3;
                case 4:
                    if (i9 < 0) { block = 15; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
                    o2 = ((api.java.util.List) o2).get(i9);
                    o10 = o2;
                    o10 = bridge.Runtime.cast(o10, api.androidx.recyclerview.widget.DiffUtil$Snake.class);
                    i11 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).size;
                    i2 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).x;
                    i12 = i2 + i11;
                    i2 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).y;
                    i13 = i2 + i11;
                    if (i12 >= i1) { block = 7; continue; }
                case 6:
                    i5 = i1 - i12;
                    o1 = self;
                    o2 = o0;
                    o3 = arg1;
                    i4 = i12;
                    i6 = i12;
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) o1).dispatchRemovals(o2, o3, i4, i5, i6);
                case 7:
                    if (i13 >= i8) { block = 9; continue; }
                case 8:
                    i5 = i8 - i13;
                    o1 = self;
                    o2 = o0;
                    o3 = arg1;
                    i4 = i12;
                    i6 = i13;
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) o1).dispatchAdditions(o2, o3, i4, i5, i6);
                case 9:
                    i11 = i11 + -1;
                case 10:
                    if (i11 < 0) { block = 14; continue; }
                case 11:
                    o1 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mOldItemStatuses;
                    i2 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).x;
                    i3 = i2 + i11;
                    i1 = ((int[]) o1)[i3];
                    i1 = i1 & 31;
                    i3 = 2;
                    if (i1 != i3) { block = 13; continue; }
                case 12:
                    i1 = i2 + i11;
                    o3 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mCallback;
                    i2 = i2 + i11;
                    i4 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).y;
                    i4 = i4 + i11;
                    o2 = ((api.androidx.recyclerview.widget.DiffUtil$Callback) o3).getChangePayload(i2, i4);
                    ((api.androidx.recyclerview.widget.BatchingListUpdateCallback) arg1).onChanged(i1, i7, o2);
                case 13:
                    i11 = i11 + -1;
                    block = 10; continue;
                case 14:
                    i1 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).x;
                    i8 = ((api.androidx.recyclerview.widget.DiffUtil$Snake) o10).y;
                    i9 = i9 + -1;
                    block = 4; continue;
                case 15:
                    ((api.androidx.recyclerview.widget.BatchingListUpdateCallback) arg1).dispatchLastEvent();
                    return;
            }
        }
    }

    /** dispatchUpdatesTo(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void dispatchUpdatesTo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.AdapterListUpdateCallback.$allocate();
        ((api.androidx.recyclerview.widget.AdapterListUpdateCallback) o0).$init(arg1);
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).dispatchUpdatesTo$2(o0);
        return;
    }

    /** getSnakes()Ljava/util/List; */
    public static Object getSnakes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) self).mSnakes;
        return o0;
    }
}
