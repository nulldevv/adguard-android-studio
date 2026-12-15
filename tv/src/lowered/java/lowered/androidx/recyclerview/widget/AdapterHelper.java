package lowered.androidx.recyclerview.widget;

/** AdapterHelper.java (androidx.recyclerview.widget.AdapterHelper) */
public final class AdapterHelper {
    public static final boolean DEBUG = false;
    public static final int POSITION_TYPE_INVISIBLE = 0;
    public static final int POSITION_TYPE_NEW_OR_LAID_OUT = 1;
    public static final String TAG = "AHT";
    /** Landroidx/recyclerview/widget/AdapterHelper$Callback; */
    public Object mCallback;
    public boolean mDisableRecycler;
    public int mExistingUpdateTypes;
    /** Ljava/lang/Runnable; */
    public Object mOnItemProcessedCallback;
    /** Landroidx/recyclerview/widget/OpReorderer; */
    public Object mOpReorderer;
    /** Ljava/util/ArrayList; */
    public Object mPendingUpdates;
    /** Ljava/util/ArrayList; */
    public Object mPostponedList;
    /** Landroidx/core/util/Pools$Pool; */
    public Object mUpdateOpPool;

    /** <init>(Landroidx/recyclerview/widget/AdapterHelper$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/AdapterHelper$Callback;Z)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.core.util.Pools$SimplePool.$allocate();
        i1 = 30;
        ((api.androidx.core.util.Pools$SimplePool) o0).$init(i1);
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mUpdateOpPool = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = i0;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback = arg1;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mDisableRecycler = arg2;
        arg1 = api.androidx.recyclerview.widget.OpReorderer.$allocate();
        ((api.androidx.recyclerview.widget.OpReorderer) arg1).$init(self);
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mOpReorderer = arg1;
        return;
    }

    /** applyAdd(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void applyAdd(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(arg1);
        return;
    }

    /** applyMove(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void applyMove(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(arg1);
        return;
    }

    /** applyRemove(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void applyRemove(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    i1 = i1 + i0;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    i4 = i0;
                    i5 = i2;
                case 1:
                    i6 = 0;
                    o6 = null;
                    i7 = 2;
                    if (i4 >= i1) { block = 17; continue; }
                case 2:
                    o8 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    o8 = ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o8).findViewHolder(i4);
                    i9 = 1;
                    if (o8 != null) { block = 9; continue; }
                case 3:
                    i8 = ((api.androidx.recyclerview.widget.AdapterHelper) self).canFindInPreLayout(i4);
                    if (i8 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    if (i3 != i9) { block = 7; continue; }
                case 6:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i7, i0, i5, o6);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(o3);
                    i3 = i9;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    i6 = i2;
                    block = 13; continue;
                case 9:
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i7, i0, i5, o6);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchAndUpdateViewHolders(o3);
                    i3 = i9;
                    block = 12; continue;
                case 11:
                    i3 = i2;
                case 12:
                    i6 = i9;
                case 13:
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i4 = i4 - i5;
                    i1 = i1 - i5;
                    i5 = i9;
                    block = 16; continue;
                case 15:
                    i5 = i5 + 1;
                case 16:
                    i4 = i4 + i9;
                    i3 = i6;
                    block = 1; continue;
                case 17:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    if (i5 == i1) { block = 19; continue; }
                case 18:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i7, i0, i5, o6);
                case 19:
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchAndUpdateViewHolders(arg1);
                    block = 22; continue;
                case 21:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(arg1);
                case 22:
                    return;
            }
        }
    }

    /** applyUpdate(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void applyUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    i1 = i1 + i0;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    i5 = i2;
                    i4 = i3;
                    i3 = i0;
                case 1:
                    i6 = 4;
                    if (i0 >= i1) { block = 12; continue; }
                case 2:
                    o7 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    o7 = ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o7).findViewHolder(i0);
                    i8 = 1;
                    if (o7 != null) { block = 8; continue; }
                case 3:
                    i7 = ((api.androidx.recyclerview.widget.AdapterHelper) self).canFindInPreLayout(i0);
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    if (i4 != i8) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i6, i3, i5, o4);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(o3);
                    i3 = i0;
                    i5 = i2;
                case 7:
                    i4 = i2;
                    block = 11; continue;
                case 8:
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i6, i3, i5, o4);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchAndUpdateViewHolders(o3);
                    i3 = i0;
                    i5 = i2;
                case 10:
                    i4 = i8;
                case 11:
                    i5 = i5 + i8;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 12:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    if (i5 == i0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i6, i3, i5, o0);
                case 14:
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchAndUpdateViewHolders(arg1);
                    block = 17; continue;
                case 16:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).postponeAndUpdateViewHolders(arg1);
                case 17:
                    return;
            }
        }
    }

    /** canFindInPreLayout(I)Z */
    public static int canFindInPreLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).cmd;
                    i5 = 8;
                    i6 = 1;
                    if (i4 != i5) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    i4 = i2 + 1;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).findPositionOffset(i3, i4);
                    if (i3 != arg1) { block = 11; continue; }
                case 4:
                    return i6;
                case 5:
                    if (i4 != i6) { block = 11; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    i3 = i3 + i4;
                case 7:
                    if (i4 >= i3) { block = 11; continue; }
                case 8:
                    i5 = i2 + 1;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper) self).findPositionOffset(i4, i5);
                    if (i5 != arg1) { block = 10; continue; }
                case 9:
                    return i6;
                case 10:
                    i4 = i4 + 1;
                    block = 7; continue;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    return i1;
            }
        }
    }

    /** dispatchAndUpdateViewHolders(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void dispatchAndUpdateViewHolders(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    i1 = 1;
                    if (i0 == i1) { block = 23; continue; }
                case 1:
                    i2 = 8;
                    if (i0 == i2) { block = 23; continue; }
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).updatePositionWithPostponed(i2, i0);
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    i4 = 2;
                    i5 = 4;
                    if (i3 == i4) { block = 6; continue; }
                case 3:
                    if (i3 != i5) { block = 5; continue; }
                case 4:
                    i3 = i1;
                    block = 7; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "op should be remove or update.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    i6 = i1;
                    i7 = i6;
                case 8:
                    i8 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    if (i6 >= i8) { block = 20; continue; }
                case 9:
                    i8 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i9 = i3 * i6;
                    i8 = i8 + i9;
                    i9 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    i8 = ((api.androidx.recyclerview.widget.AdapterHelper) self).updatePositionWithPostponed(i8, i9);
                    i9 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    if (i9 == i4) { block = 14; continue; }
                case 10:
                    if (i9 == i5) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i10 = i0 + 1;
                    if (i8 != i10) { block = 16; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    if (i8 != i0) { block = 16; continue; }
                case 15:
                    i7 = i7 + 1;
                    block = 19; continue;
                case 16:
                    o10 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i9, i0, i7, o10);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchFirstPassAndUpdateViewHolders(o0, i2);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(o0);
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    if (i0 != i5) { block = 18; continue; }
                case 17:
                    i2 = i2 + i7;
                case 18:
                    i7 = i1;
                    i0 = i8;
                case 19:
                    i6 = i6 + 1;
                    block = 8; continue;
                case 20:
                    o1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(arg1);
                    if (i7 <= 0) { block = 22; continue; }
                case 21:
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(iA1, i0, i7, o1);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).dispatchFirstPassAndUpdateViewHolders(arg1, i2);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(arg1);
                case 22:
                    return;
                case 23:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "should not dispatch add or move for pre layout";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** postponeAndUpdateViewHolders(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void postponeAndUpdateViewHolders(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 4;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 8;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).offsetPositionsForMove(i1, iA1);
                    block = 9; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown update op type for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).markViewHoldersUpdated(i1, i2, arg1);
                    block = 9; continue;
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).offsetPositionsForRemovingLaidOutOrNewView(i1, iA1);
                    block = 9; continue;
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).positionStart;
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).offsetPositionsForAdd(i1, iA1);
                case 9:
                    return;
            }
        }
    }

    /** updatePositionWithPostponed(II)I */
    public static int updatePositionWithPostponed(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    i2 = 8;
                    if (i0 < 0) { block = 34; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).cmd;
                    i5 = 2;
                    if (i4 != i2) { block = 24; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    if (i2 >= i4) { block = 5; continue; }
                case 4:
                    i6 = i2;
                    i7 = i4;
                    block = 6; continue;
                case 5:
                    i7 = i2;
                    i6 = i4;
                case 6:
                    if (arg1 < i6) { block = 19; continue; }
                case 7:
                    if (arg1 > i7) { block = 19; continue; }
                case 8:
                    if (i6 != i2) { block = 14; continue; }
                case 9:
                    if (arg2 != i1) { block = 11; continue; }
                case 10:
                    i4 = i4 + 1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount = i4;
                    block = 13; continue;
                case 11:
                    if (arg2 != i5) { block = 13; continue; }
                case 12:
                    i4 = i4 + -1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount = i4;
                case 13:
                    arg1 = arg1 + 1;
                    block = 33; continue;
                case 14:
                    if (arg2 != i1) { block = 16; continue; }
                case 15:
                    i2 = i2 + 1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                    block = 18; continue;
                case 16:
                    if (arg2 != i5) { block = 18; continue; }
                case 17:
                    i2 = i2 + -1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                case 18:
                    arg1 = arg1 + -1;
                    block = 33; continue;
                case 19:
                    if (arg1 >= i2) { block = 33; continue; }
                case 20:
                    if (arg2 != i1) { block = 22; continue; }
                case 21:
                    i2 = i2 + 1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                    i4 = i4 + 1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount = i4;
                    block = 33; continue;
                case 22:
                    if (arg2 != i5) { block = 33; continue; }
                case 23:
                    i2 = i2 + -1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                    i4 = i4 + -1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount = i4;
                    block = 33; continue;
                case 24:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    if (i2 > arg1) { block = 29; continue; }
                case 25:
                    if (i4 != i1) { block = 27; continue; }
                case 26:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    arg1 = arg1 - i2;
                    block = 33; continue;
                case 27:
                    if (i4 != i5) { block = 33; continue; }
                case 28:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    arg1 = arg1 + i2;
                    block = 33; continue;
                case 29:
                    if (arg2 != i1) { block = 31; continue; }
                case 30:
                    i2 = i2 + 1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                    block = 33; continue;
                case 31:
                    if (arg2 != i5) { block = 33; continue; }
                case 32:
                    i2 = i2 + -1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart = i2;
                case 33:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 34:
                    oA2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    arg2 = ((api.java.util.ArrayList) oA2).size();
                    arg2 = arg2 - i1;
                case 35:
                    if (arg2 < 0) { block = 43; continue; }
                case 36:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).cmd;
                    if (i1 != i2) { block = 40; continue; }
                case 37:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).itemCount;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).positionStart;
                    if (i1 == i3) { block = 39; continue; }
                case 38:
                    if (i1 >= 0) { block = 42; continue; }
                case 39:
                    o1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    ((api.java.util.ArrayList) o1).remove(arg2);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(o0);
                    block = 42; continue;
                case 40:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).itemCount;
                    if (i1 > 0) { block = 42; continue; }
                case 41:
                    o1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    ((api.java.util.ArrayList) o1).remove(arg2);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(o0);
                case 42:
                    arg2 = arg2 + -1;
                    block = 35; continue;
                case 43:
                    return arg1;
            }
        }
    }

    /** addUpdateOp([Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)Landroidx/recyclerview/widget/AdapterHelper; */
    public static Object addUpdateOp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
        api.java.util.Collections.addAll(o0, arg1);
        return self;
    }

    /** applyPendingUpdatesToPosition(I)I */
    public static int applyPendingUpdatesToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 19; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).cmd;
                    i4 = 1;
                    if (i3 == i4) { block = 16; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 12; continue; }
                case 4:
                    i4 = 8;
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    block = 18; continue;
                case 6:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).positionStart;
                    if (i3 != arg1) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).itemCount;
                    block = 18; continue;
                case 8:
                    if (i3 >= arg1) { block = 10; continue; }
                case 9:
                    arg1 = arg1 + -1;
                case 10:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).itemCount;
                    if (i2 > arg1) { block = 18; continue; }
                case 11:
                    arg1 = arg1 + 1;
                    block = 18; continue;
                case 12:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).positionStart;
                    if (i3 > arg1) { block = 18; continue; }
                case 13:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).itemCount;
                    i3 = i3 + i2;
                    if (i3 <= arg1) { block = 15; continue; }
                case 14:
                    arg1 = -1;
                    return arg1;
                case 15:
                    arg1 = arg1 - i2;
                    block = 18; continue;
                case 16:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).positionStart;
                    if (i3 > arg1) { block = 18; continue; }
                case 17:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).itemCount;
                    arg1 = arg1 + i2;
                case 18:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 19:
                    return arg1;
            }
        }
    }

    /** consumePostponedUpdates()V */
    public static void consumePostponedUpdates(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o3).onDispatchSecondPass(o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOpsAndClearList(o0);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = i1;
                    return;
            }
        }
    }

    /** consumeUpdatesInOnePass()V */
    public static void consumeUpdatesInOnePass(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).consumePostponedUpdates();
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 14; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i4 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).cmd;
                    i5 = 1;
                    if (i4 == i5) { block = 10; continue; }
                case 3:
                    i5 = 2;
                    if (i4 == i5) { block = 9; continue; }
                case 4:
                    i5 = 4;
                    if (i4 == i5) { block = 8; continue; }
                case 5:
                    i5 = 8;
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).onDispatchSecondPass(o3);
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).offsetPositionsForMove(i5, i3);
                    block = 11; continue;
                case 8:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).onDispatchSecondPass(o3);
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i6 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).payload;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).markViewHoldersUpdated(i5, i6, o3);
                    block = 11; continue;
                case 9:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).onDispatchSecondPass(o3);
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).offsetPositionsForRemovingInvisible(i5, i3);
                    block = 11; continue;
                case 10:
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).onDispatchSecondPass(o3);
                    o4 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).positionStart;
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o3).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o4).offsetPositionsForAdd(i5, i3);
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mOnItemProcessedCallback;
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    ((api.java.lang.Runnable) o3).run();
                case 13:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOpsAndClearList(o0);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = i1;
                    return;
            }
        }
    }

    /** dispatchFirstPassAndUpdateViewHolders(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;I)V */
    public static void dispatchFirstPassAndUpdateViewHolders(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).onDispatchFirstPass(arg1);
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).cmd;
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 4;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).markViewHoldersUpdated(arg2, i1, arg1);
                    block = 5; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "only remove and update ops can be dispatched in first pass";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mCallback;
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).itemCount;
                    ((api.androidx.recyclerview.widget.AdapterHelper$Callback) o0).offsetPositionsForRemovingInvisible(arg2, iA1);
                case 5:
                    return;
            }
        }
    }

    /** findPositionOffset(I)I */
    public static int findPositionOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).findPositionOffset(arg1, i0);
        return arg1;
    }

    /** findPositionOffset(II)I */
    public static int findPositionOffset$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 1:
                    if (arg2 >= i0) { block = 17; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).cmd;
                    i3 = 8;
                    if (i2 != i3) { block = 9; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).positionStart;
                    if (i2 != arg1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).itemCount;
                    block = 16; continue;
                case 5:
                    if (i2 >= arg1) { block = 7; continue; }
                case 6:
                    arg1 = arg1 + -1;
                case 7:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).itemCount;
                    if (i1 > arg1) { block = 16; continue; }
                case 8:
                    arg1 = arg1 + 1;
                    block = 16; continue;
                case 9:
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).positionStart;
                    if (i3 > arg1) { block = 16; continue; }
                case 10:
                    i4 = 2;
                    if (i2 != i4) { block = 14; continue; }
                case 11:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).itemCount;
                    i3 = i3 + i1;
                    if (arg1 >= i3) { block = 13; continue; }
                case 12:
                    arg1 = -1;
                    return arg1;
                case 13:
                    arg1 = arg1 - i1;
                    block = 16; continue;
                case 14:
                    i3 = 1;
                    if (i2 != i3) { block = 16; continue; }
                case 15:
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o1).itemCount;
                    arg1 = arg1 + i1;
                case 16:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 17:
                    return arg1;
            }
        }
    }

    /** hasAnyUpdateTypes(I)Z */
    public static int hasAnyUpdateTypes(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** hasPendingUpdates()Z */
    public static int hasPendingUpdates(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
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

    /** hasUpdates()Z */
    public static int hasUpdates(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** obtainUpdateOp(IIILjava/lang/Object;)Landroidx/recyclerview/widget/AdapterHelper$UpdateOp; */
    public static Object obtainUpdateOp(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mUpdateOpPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.$allocate();
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).$init(arg1, arg2, arg3, arg4);
                    block = 3; continue;
                case 2:
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).cmd = arg1;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).positionStart = arg2;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).itemCount = arg3;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o0).payload = arg4;
                case 3:
                    return o0;
            }
        }
    }

    /** onItemRangeChanged(IILjava/lang/Object;)Z */
    public static int onItemRangeChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 >= i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i3 = 4;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i3, arg1, arg2, arg3);
                    ((api.java.util.ArrayList) o2).add(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes;
                    arg1 = arg1 | i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
            }
        }
    }

    /** onItemRangeInserted(II)Z */
    public static int onItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 >= i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i3 = 0;
                    o3 = null;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i1, arg1, arg2, o3);
                    ((api.java.util.ArrayList) o2).add(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes;
                    arg1 = arg1 | i1;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
            }
        }
    }

    /** onItemRangeMoved(III)Z */
    public static int onItemRangeMoved(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 1;
                    if (arg3 != i1) { block = 6; continue; }
                case 3:
                    oA3 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i2 = 0;
                    o2 = null;
                    i3 = 8;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i3, arg1, arg2, o2);
                    ((api.java.util.ArrayList) oA3).add(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes;
                    arg1 = arg1 | i3;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    i0 = i1;
                case 5:
                    return i0;
                case 6:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Moving more than 1 item is not supported yet";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** onItemRangeRemoved(II)Z */
    public static int onItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 >= i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).obtainUpdateOp(i4, arg1, arg2, o3);
                    ((api.java.util.ArrayList) o2).add(oA1);
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes;
                    arg1 = arg1 | i4;
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
            }
        }
    }

    /** preProcess()V */
    public static void preProcess(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mOpReorderer;
                    o1 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    ((api.androidx.recyclerview.widget.OpReorderer) o0).reorderOps(o1);
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 14; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    i3 = ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) o2).cmd;
                    i4 = 1;
                    if (i3 == i4) { block = 10; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 9; continue; }
                case 4:
                    i4 = 4;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    i4 = 8;
                    if (i3 == i4) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).applyMove(o2);
                    block = 11; continue;
                case 8:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).applyUpdate(o2);
                    block = 11; continue;
                case 9:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).applyRemove(o2);
                    block = 11; continue;
                case 10:
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).applyAdd(o2);
                case 11:
                    o2 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mOnItemProcessedCallback;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    ((api.java.lang.Runnable) o2).run();
                case 13:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** recycleUpdateOp(Landroidx/recyclerview/widget/AdapterHelper$UpdateOp;)V */
    public static void recycleUpdateOp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mDisableRecycler;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.AdapterHelper$UpdateOp) arg1).payload = o0;
                    o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mUpdateOpPool;
                    ((api.androidx.core.util.Pools$Pool) o0).release(arg1);
                case 2:
                    return;
            }
        }
    }

    /** recycleUpdateOpsAndClearList(Ljava/util/List;)V */
    public static void recycleUpdateOpsAndClearList(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.AdapterHelper$UpdateOp.class);
                    ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOp(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).clear();
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPendingUpdates;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOpsAndClearList(o0);
        o0 = ((api.androidx.recyclerview.widget.AdapterHelper) self).mPostponedList;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).recycleUpdateOpsAndClearList(o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.AdapterHelper) self).mExistingUpdateTypes = i0;
        return;
    }
}
