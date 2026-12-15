package lowered.androidx.recyclerview.widget;

/** SortedList.java (androidx.recyclerview.widget.SortedList) */
public final class SortedList {
    public static final int CAPACITY_GROWTH = 10;
    public static final int DELETION = 2;
    public static final int INSERTION = 1;
    public static final int INVALID_POSITION = -1;
    public static final int LOOKUP = 4;
    public static final int MIN_CAPACITY = 10;
    /** Landroidx/recyclerview/widget/SortedList$BatchedCallback; */
    public Object mBatchedCallback;
    /** Landroidx/recyclerview/widget/SortedList$Callback; */
    public Object mCallback;
    /** [Ljava/lang/Object; */
    public Object[] mData;
    public int mNewDataStart;
    /** [Ljava/lang/Object; */
    public Object[] mOldData;
    public int mOldDataSize;
    public int mOldDataStart;
    public int mSize;
    /** Ljava/lang/Class; */
    public Object mTClass;

    /** <init>(Ljava/lang/Class;Landroidx/recyclerview/widget/SortedList$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.androidx.recyclerview.widget.SortedList) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Ljava/lang/Class;Landroidx/recyclerview/widget/SortedList$Callback;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.SortedList) self).mTClass = arg1;
        arg1 = api.java.lang.reflect.Array.newInstance(arg1, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
        ((api.androidx.recyclerview.widget.SortedList) self).mData = arg1;
        ((api.androidx.recyclerview.widget.SortedList) self).mCallback = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.SortedList) self).mSize = iA1;
        return;
    }

    /** add(Ljava/lang/Object;Z)I */
    public static int add(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i5 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    i0 = ((api.androidx.recyclerview.widget.SortedList) o0).findIndexOf(o1, o2, i3, i4, i5);
                    i1 = -1;
                    i2 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    if (i0 >= i1) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    o1 = ((Object[]) o1)[i0];
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i3 = ((api.androidx.recyclerview.widget.SortedList$Callback) o3).areItemsTheSame(o1, arg1);
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    arg2 = ((api.androidx.recyclerview.widget.SortedList$Callback) oA2).areContentsTheSame(o1, arg1);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((Object[]) oA2)[i0] = arg1;
                    return i0;
                case 6:
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((Object[]) oA2)[i0] = arg1;
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    arg1 = ((api.androidx.recyclerview.widget.SortedList$Callback) oA2).getChangePayload(o1, arg1);
                    ((api.androidx.recyclerview.widget.SortedList$Callback) oA2).onChanged(i0, i2, arg1);
                    return i0;
                case 7:
                    ((api.androidx.recyclerview.widget.SortedList) self).addToData(i0, arg1);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg1).onInserted(i0, i2);
                case 9:
                    return i0;
            }
        }
    }

    /** addAllInternal([Ljava/lang/Object;)V */
    public static void addAllInternal(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).sortAndDedup(arg1);
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.SortedList) self).mData = arg1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = i0;
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg1).onInserted(i1, i0);
                    block = 5; continue;
                case 4:
                    ((api.androidx.recyclerview.widget.SortedList) self).merge(arg1, i0);
                case 5:
                    return;
            }
        }
    }

    /** addToData(ILjava/lang/Object;)V */
    public static void addToData(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    if (arg1 > i0) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + 10;
                    o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o1, i2, o0, i2, arg1);
                    ((Object[]) o0)[arg1] = arg2;
                    arg2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i1 = arg1 + 1;
                    i2 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i2 = i2 - arg1;
                    api.java.lang.System.arraycopy(arg2, arg1, o0, i1, i2);
                    ((api.androidx.recyclerview.widget.SortedList) self).mData = o0;
                    block = 4; continue;
                case 3:
                    i2 = arg1 + 1;
                    i0 = i0 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o1, i2, i0);
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((Object[]) o0)[arg1] = arg2;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    arg1 = arg1 + 1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = arg1;
                    return;
                case 5:
                    arg2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "cannot add item to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " because size is ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** copyArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object copyArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
        i1 = java.lang.reflect.Array.getLength(arg1);
        o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        i1 = 0;
        o1 = null;
        i2 = java.lang.reflect.Array.getLength(arg1);
        api.java.lang.System.arraycopy(arg1, i1, o0, i1, i2);
        return o0;
    }

    /** findIndexOf(Ljava/lang/Object;[Ljava/lang/Object;III)I */
    public static int findIndexOf(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 1;
                    if (arg3 >= arg4) { block = 13; continue; }
                case 1:
                    i2 = arg3 + arg4;
                    i2 = i2 / 2;
                    o3 = ((Object[]) arg2)[i2];
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i4 = ((api.androidx.recyclerview.widget.SortedList$Callback) o4).compare(o3, arg1);
                    if (i4 >= 0) { block = 3; continue; }
                case 2:
                    i2 = i2 + 1;
                    arg3 = i2;
                    block = 0; continue;
                case 3:
                    if (i4 != 0) { block = 12; continue; }
                case 4:
                    arg2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    iA2 = ((api.androidx.recyclerview.widget.SortedList$Callback) arg2).areItemsTheSame(o3, arg1);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).linearEqualitySearch(arg1, i2, arg3, arg4);
                    if (arg5 != i1) { block = 11; continue; }
                case 7:
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = iA1;
                case 10:
                    return i2;
                case 11:
                    return iA1;
                case 12:
                    arg4 = i2;
                    block = 0; continue;
                case 13:
                    if (arg5 != i1) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg3 = i0;
                case 16:
                    return arg3;
            }
        }
    }

    /** findSameItem(Ljava/lang/Object;[Ljava/lang/Object;II)I */
    public static int findSameItem(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 >= arg4) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    o1 = ((Object[]) arg2)[arg3];
                    i0 = ((api.androidx.recyclerview.widget.SortedList$Callback) o0).areItemsTheSame(o1, arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    arg3 = arg3 + 1;
                    block = 0; continue;
                case 4:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** linearEqualitySearch(Ljava/lang/Object;III)I */
    public static int linearEqualitySearch(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + -1;
                case 1:
                    if (i0 < arg3) { block = 7; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i2 = ((api.androidx.recyclerview.widget.SortedList$Callback) o2).compare(o1, arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.SortedList$Callback) o2).areItemsTheSame(o1, arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    arg2 = arg2 + 1;
                    if (arg2 >= arg4) { block = 12; continue; }
                case 8:
                    oA3 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    oA3 = ((Object[]) oA3)[arg2];
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.SortedList$Callback) o0).compare(oA3, arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    arg3 = ((api.androidx.recyclerview.widget.SortedList$Callback) o0).areItemsTheSame(oA3, arg1);
                    if (arg3 == 0) { block = 7; continue; }
                case 11:
                    return arg2;
                case 12:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** merge([Ljava/lang/Object;I)V */
    public static void merge(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i0 = (o0 instanceof api.androidx.recyclerview.widget.SortedList$BatchedCallback ? 1 : 0);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.SortedList) self).beginBatchedUpdates();
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldData = o2;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i2;
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize = i3;
                    i3 = i3 + arg2;
                    i3 = i3 + 10;
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
                    o3 = api.java.lang.reflect.Array.newInstance(o4, i3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    ((api.androidx.recyclerview.widget.SortedList) self).mData = o3;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i2;
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize;
                    if (i3 < i4) { block = 5; continue; }
                case 4:
                    if (i2 >= arg2) { block = 9; continue; }
                case 5:
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    arg2 = arg2 - i2;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    api.java.lang.System.arraycopy(arg1, i2, o1, i3, arg2);
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    iA1 = iA1 + arg2;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = iA1;
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i1 = i1 + arg2;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = i1;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    iA1 = iA1 - arg2;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o1).onInserted(iA1, arg2);
                    block = 9; continue;
                case 7:
                    if (i2 != arg2) { block = 12; continue; }
                case 8:
                    i4 = i4 - i3;
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    api.java.lang.System.arraycopy(arg1, i3, oA2, i1, i4);
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    iA1 = iA1 + i4;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = iA1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldData = arg1;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.recyclerview.widget.SortedList) self).endBatchedUpdates();
                case 11:
                    return;
                case 12:
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    o3 = ((Object[]) o4)[i3];
                    o4 = ((Object[]) arg1)[i2];
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).compare(o3, o4);
                    if (i5 <= 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i6 = i5 + 1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i6;
                    ((Object[]) o3)[i5] = o4;
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i3 = i3 + i1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = i3;
                    i2 = i2 + 1;
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o3).onInserted(i5, i1);
                    block = 3; continue;
                case 14:
                    if (i5 != 0) { block = 18; continue; }
                case 15:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).areItemsTheSame(o3, o4);
                    if (i5 == 0) { block = 18; continue; }
                case 16:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i6 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i7 = i6 + 1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i7;
                    ((Object[]) o5)[i6] = o4;
                    i2 = i2 + 1;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i5 = i5 + i1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i5;
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).areContentsTheSame(o3, o4);
                    if (i5 != 0) { block = 3; continue; }
                case 17:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i6 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i6 = i6 - i1;
                    o3 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).getChangePayload(o3, o4);
                    ((api.androidx.recyclerview.widget.SortedList$Callback) o5).onChanged(i6, i1, o3);
                    block = 3; continue;
                case 18:
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i6 = i5 + 1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i6;
                    ((Object[]) o4)[i5] = o3;
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i3 = i3 + i1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i3;
                    block = 3; continue;
            }
        }
    }

    /** remove(Ljava/lang/Object;Z)Z */
    public static int remove(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i5 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) o0).findIndexOf(o1, o2, i3, i4, i5);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.androidx.recyclerview.widget.SortedList) self).removeItemAtIndex(iA1, arg2);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** removeItemAtIndex(IZ)V */
    public static void removeItemAtIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i1 = arg1 + 1;
                    i2 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i2 = i2 - arg1;
                    i3 = 1;
                    i2 = i2 - i3;
                    api.java.lang.System.arraycopy(o0, i1, o0, arg1, i2);
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i0 = i0 - i3;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = i0;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i0] = o2;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) oA2).onRemoved(arg1, i3);
                case 2:
                    return;
            }
        }
    }

    /** replaceAllInsert(Ljava/lang/Object;)V */
    public static void replaceAllInsert(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
        i1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
        ((Object[]) o0)[i1] = arg1;
        iA1 = i1 + 1;
        ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = iA1;
        iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
        i0 = 1;
        iA1 = iA1 + i0;
        ((api.androidx.recyclerview.widget.SortedList) self).mSize = iA1;
        arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
        ((api.androidx.recyclerview.widget.ListUpdateCallback) arg1).onInserted(i1, i0);
        return;
    }

    /** replaceAllInternal([Ljava/lang/Object;)V */
    public static void replaceAllInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i0 = (o0 instanceof api.androidx.recyclerview.widget.SortedList$BatchedCallback ? 1 : 0);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.SortedList) self).beginBatchedUpdates();
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i2;
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize = i3;
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldData = o3;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i2;
                    i2 = ((api.androidx.recyclerview.widget.SortedList) self).sortAndDedup(arg1);
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
                    o3 = api.java.lang.reflect.Array.newInstance(o3, i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Object[].class);
                    ((api.androidx.recyclerview.widget.SortedList) self).mData = o3;
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    if (i3 < i2) { block = 5; continue; }
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize;
                    if (i4 >= i5) { block = 9; continue; }
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize;
                    if (i4 < i5) { block = 7; continue; }
                case 6:
                    i2 = i2 - i3;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    api.java.lang.System.arraycopy(arg1, i3, o1, i3, i2);
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    iA1 = iA1 + i2;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = iA1;
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    iA1 = iA1 + i2;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = iA1;
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg1).onInserted(i3, i2);
                    block = 9; continue;
                case 7:
                    if (i3 < i2) { block = 12; continue; }
                case 8:
                    i5 = i5 - i4;
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    iA1 = iA1 - i5;
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = iA1;
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) arg1).onRemoved(i3, i5);
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldData = arg1;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.recyclerview.widget.SortedList) self).endBatchedUpdates();
                case 11:
                    return;
                case 12:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    o4 = ((Object[]) o5)[i4];
                    o3 = ((Object[]) arg1)[i3];
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).compare(o4, o3);
                    if (i5 >= 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllRemove();
                    block = 3; continue;
                case 14:
                    if (i5 <= 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllInsert(o3);
                    block = 3; continue;
                case 16:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).areItemsTheSame(o4, o3);
                    if (i5 != 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllRemove();
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllInsert(o3);
                    block = 3; continue;
                case 18:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i6 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    ((Object[]) o5)[i6] = o3;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i5 = i5 + i1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i5;
                    i6 = i6 + i1;
                    ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart = i6;
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).areContentsTheSame(o4, o3);
                    if (i5 != 0) { block = 3; continue; }
                case 19:
                    o5 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i6 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i6 = i6 - i1;
                    o3 = ((api.androidx.recyclerview.widget.SortedList$Callback) o5).getChangePayload(o4, o3);
                    ((api.androidx.recyclerview.widget.SortedList$Callback) o5).onChanged(i6, i1, o3);
                    block = 3; continue;
            }
        }
    }

    /** replaceAllRemove()V */
    public static void replaceAllRemove(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
        i1 = 1;
        i0 = i0 - i1;
        ((api.androidx.recyclerview.widget.SortedList) self).mSize = i0;
        i0 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
        i0 = i0 + i1;
        ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart = i0;
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
        i2 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
        ((api.androidx.recyclerview.widget.ListUpdateCallback) o0).onRemoved(i2, i1);
        return;
    }

    /** sortAndDedup([Ljava/lang/Object;)I */
    public static int sortAndDedup(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    api.java.util.Arrays.sort(arg1, o0);
                    i0 = 1;
                    i2 = i1;
                    i1 = i0;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i3) { block = 14; continue; }
                case 4:
                    o3 = ((Object[]) arg1)[i0];
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    o5 = ((Object[]) arg1)[i2];
                    i4 = ((api.androidx.recyclerview.widget.SortedList$Callback) o4).compare(o5, o3);
                    if (i4 != 0) { block = 10; continue; }
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).findSameItem(o3, arg1, i2, i1);
                    i5 = -1;
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    ((Object[]) arg1)[i4] = o3;
                    block = 13; continue;
                case 7:
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((Object[]) arg1)[i1] = o3;
                case 9:
                    i1 = i1 + 1;
                    block = 13; continue;
                case 10:
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((Object[]) arg1)[i1] = o3;
                case 12:
                    i2 = i1 + 1;
                    i6 = i2;
                    i2 = i1;
                    i1 = i6;
                case 13:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 14:
                    return i1;
            }
        }
    }

    /** throwIfInMutationOperation()V */
    public static void throwIfInMutationOperation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** add(Ljava/lang/Object;)I */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
        i0 = 1;
        iA1 = ((api.androidx.recyclerview.widget.SortedList) self).add(arg1, i0);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)V */
    public static void addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
        i1 = ((api.java.util.Collection) arg1).size();
        o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        arg1 = ((api.java.util.Collection) arg1).toArray(o0);
        i0 = 1;
        ((api.androidx.recyclerview.widget.SortedList) self).addAll(arg1, i0);
        return;
    }

    /** addAll([Ljava/lang/Object;)V */
    public static void addAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.SortedList) self).addAll(arg1, i0);
        return;
    }

    /** addAll([Ljava/lang/Object;Z)V */
    public static void addAll$3(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.SortedList) self).addAllInternal(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).copyArray(arg1);
                    ((api.androidx.recyclerview.widget.SortedList) self).addAllInternal(arg1);
                case 5:
                    return;
            }
        }
    }

    /** beginBatchedUpdates()V */
    public static void beginBatchedUpdates(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.SortedList$BatchedCallback ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mBatchedCallback;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.androidx.recyclerview.widget.SortedList$BatchedCallback.$allocate();
                    ((api.androidx.recyclerview.widget.SortedList$BatchedCallback) o1).$init(o0);
                    ((api.androidx.recyclerview.widget.SortedList) self).mBatchedCallback = o1;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mBatchedCallback;
                    ((api.androidx.recyclerview.widget.SortedList) self).mCallback = o0;
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.java.util.Arrays.fill(o1, i3, i0, o2);
                    ((api.androidx.recyclerview.widget.SortedList) self).mSize = i3;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o1).onRemoved(i3, i0);
                    return;
            }
        }
    }

    /** endBatchedUpdates()V */
    public static void endBatchedUpdates(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.SortedList$BatchedCallback ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.SortedList$BatchedCallback.class);
                    ((api.androidx.recyclerview.widget.SortedList$BatchedCallback) o0).dispatchLastEvent();
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mBatchedCallback;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.SortedList$BatchedCallback) o1).mWrappedCallback;
                    ((api.androidx.recyclerview.widget.SortedList) self).mCallback = o0;
                case 4:
                    return;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    if (arg1 >= i0) { block = 6; continue; }
                case 1:
                    if (arg1 < 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    if (arg1 < i1) { block = 5; continue; }
                case 4:
                    arg1 = arg1 - i1;
                    i1 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    arg1 = arg1 + i1;
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 6:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Asked to get item at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " but size is ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    i6 = 4;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg1;
                    i0 = ((api.androidx.recyclerview.widget.SortedList) o1).findIndexOf(o2, o3, i4, i5, i6);
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mOldData;
                    i5 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    i6 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataSize;
                    i7 = 4;
                    o2 = self;
                    o3 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) o2).findIndexOf(o3, o4, i5, i6, i7);
                    if (iA1 == i1) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mOldDataStart;
                    iA1 = iA1 - i0;
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).mNewDataStart;
                    iA1 = iA1 + i0;
                    return iA1;
                case 5:
                    return i1;
                case 6:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    i4 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
                    i5 = 4;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SortedList) o0).findIndexOf(o1, o2, i3, i4, i5);
                    return iA1;
            }
        }
    }

    /** recalculatePositionOfItemAt(I)V */
    public static void recalculatePositionOfItemAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).get(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.SortedList) self).removeItemAtIndex(arg1, i1);
                    i0 = ((api.androidx.recyclerview.widget.SortedList) self).add(o0, i1);
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o1).onMoved(arg1, i0);
                case 2:
                    return;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
        i0 = 1;
        iA1 = ((api.androidx.recyclerview.widget.SortedList) self).remove(arg1, i0);
        return iA1;
    }

    /** removeItemAt(I)Ljava/lang/Object; */
    public static Object removeItemAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).get(arg1);
        i1 = 1;
        ((api.androidx.recyclerview.widget.SortedList) self).removeItemAtIndex(arg1, i1);
        return o0;
    }

    /** replaceAll(Ljava/util/Collection;)V */
    public static void replaceAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.SortedList) self).mTClass;
        i1 = ((api.java.util.Collection) arg1).size();
        o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        arg1 = ((api.java.util.Collection) arg1).toArray(o0);
        i0 = 1;
        ((api.androidx.recyclerview.widget.SortedList) self).replaceAll(arg1, i0);
        return;
    }

    /** replaceAll([Ljava/lang/Object;)V */
    public static void replaceAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.SortedList) self).replaceAll(arg1, i0);
        return;
    }

    /** replaceAll([Ljava/lang/Object;Z)V */
    public static void replaceAll$3(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllInternal(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.SortedList) self).copyArray(arg1);
                    ((api.androidx.recyclerview.widget.SortedList) self).replaceAllInternal(arg1);
                case 3:
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.SortedList) self).mSize;
        return i0;
    }

    /** updateItemAt(ILjava/lang/Object;)V */
    public static void updateItemAt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.SortedList) self).throwIfInMutationOperation();
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).get(arg1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == arg2) { block = 4; continue; }
                case 1:
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i3 = ((api.androidx.recyclerview.widget.SortedList$Callback) o3).areContentsTheSame(o0, arg2);
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = i2;
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    if (o0 == arg2) { block = 10; continue; }
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    i4 = ((api.androidx.recyclerview.widget.SortedList$Callback) o4).compare(o0, arg2);
                    if (i4 != 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mData;
                    ((Object[]) o2)[arg1] = arg2;
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    arg2 = ((api.androidx.recyclerview.widget.SortedList$Callback) o2).getChangePayload(o0, arg2);
                    ((api.androidx.recyclerview.widget.SortedList$Callback) o2).onChanged(arg1, i1, arg2);
                case 9:
                    return;
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    o0 = ((api.androidx.recyclerview.widget.SortedList$Callback) o3).getChangePayload(o0, arg2);
                    ((api.androidx.recyclerview.widget.SortedList$Callback) o3).onChanged(arg1, i1, o0);
                case 12:
                    ((api.androidx.recyclerview.widget.SortedList) self).removeItemAtIndex(arg1, i2);
                    iA2 = ((api.androidx.recyclerview.widget.SortedList) self).add(arg2, i2);
                    if (arg1 == iA2) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.SortedList) self).mCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o0).onMoved(arg1, iA2);
                case 14:
                    return;
            }
        }
    }
}
