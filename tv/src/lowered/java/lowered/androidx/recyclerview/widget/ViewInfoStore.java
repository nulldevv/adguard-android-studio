package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ViewInfoStore */
public final class ViewInfoStore {
    public static boolean DEBUG;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mLayoutHolderMap;
    /** Landroidx/collection/LongSparseArray; */
    public Object mOldChangedHolders;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap = o0;
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders = o0;
        return;
    }

    /** popFromLayoutStep(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object popFromLayoutStep(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    iA1 = ((api.androidx.collection.SimpleArrayMap) o0).indexOfKey(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).valueAt(iA1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o1 == null) { block = 12; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o1).flags;
                    i3 = i2 & arg2;
                    if (i3 == 0) { block = 12; continue; }
                case 4:
                    i0 = ~arg2;
                    i0 = i0 & i2;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o1).flags = i0;
                    i2 = 4;
                    if (arg2 != i2) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o1).preInfo;
                    block = 8; continue;
                case 6:
                    i2 = 8;
                    if (arg2 != i2) { block = 11; continue; }
                case 7:
                    oA2 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o1).postInfo;
                case 8:
                    i0 = i0 & 12;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    ((api.androidx.collection.SimpleArrayMap) o0).removeAt(iA1);
                    api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(o1);
                case 10:
                    return oA2;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Must provide flag PRE or POST";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 12:
                    return o0;
            }
        }
    }

    /** addToAppearedInPreLayoutHolders(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void addToAppearedInPreLayoutHolders(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags;
                    iA1 = iA1 | 2;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags = iA1;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).preInfo = arg2;
                    return;
            }
        }
    }

    /** addToDisappearedInLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void addToDisappearedInLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags;
                    iA1 = iA1 | 1;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags = iA1;
                    return;
            }
        }
    }

    /** addToOldChangeHolders(JLandroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void addToOldChangeHolders(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
        ((api.androidx.collection.LongSparseArray) o0).put(arg1, arg2);
        return;
    }

    /** addToPostLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void addToPostLayout(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).postInfo = arg2;
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags;
                    iA1 = iA1 | 8;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags = iA1;
                    return;
            }
        }
    }

    /** addToPreLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void addToPreLayout(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 2:
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).preInfo = arg2;
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags;
                    iA1 = iA1 | 4;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).flags = iA1;
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
        ((api.androidx.collection.SimpleArrayMap) o0).clear();
        o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
        ((api.androidx.collection.LongSparseArray) o0).clear();
        return;
    }

    /** getFromOldChangeHolders(J)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getFromOldChangeHolders(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
        oA1 = ((api.androidx.collection.LongSparseArray) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
        return oA1;
    }

    /** isDisappearing(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int isDisappearing(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).flags;
                    i0 = 1;
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isInPreLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int isInPreLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).flags;
                    iA1 = iA1 & 4;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** onDetach()V */
    public static void onDetach(Object self) throws Throwable {
        api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.drainCache();
        return;
    }

    /** onViewDetached(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewDetached(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.ViewInfoStore) self).removeFromDisappearedInLayout(arg1);
        return;
    }

    /** popFromPostLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object popFromPostLayout(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 8;
        arg1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).popFromLayoutStep(arg1, i0);
        return arg1;
    }

    /** popFromPreLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object popFromPreLayout(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 4;
        arg1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).popFromLayoutStep(arg1, i0);
        return arg1;
    }

    /** process(Landroidx/recyclerview/widget/ViewInfoStore$ProcessCallback;)V */
    public static void process(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 17; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).keyAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o2).removeAt(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    i3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).flags;
                    i4 = i3 & 3;
                    i5 = 3;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).unused(o1);
                    block = 16; continue;
                case 4:
                    i4 = i3 & 1;
                    if (i4 == 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).preInfo;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).unused(o1);
                    block = 16; continue;
                case 7:
                    o4 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).postInfo;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).processDisappeared(o1, o3, o4);
                    block = 16; continue;
                case 8:
                    i4 = i3 & 14;
                    i5 = 14;
                    if (i4 != i5) { block = 10; continue; }
                case 9:
                    o3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).preInfo;
                    o4 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).postInfo;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).processAppeared(o1, o3, o4);
                    block = 16; continue;
                case 10:
                    i4 = i3 & 12;
                    i5 = 12;
                    if (i4 != i5) { block = 12; continue; }
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).preInfo;
                    o4 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).postInfo;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).processPersistent(o1, o3, o4);
                    block = 16; continue;
                case 12:
                    i4 = i3 & 4;
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).preInfo;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).processDisappeared(o1, o3, o4);
                    block = 16; continue;
                case 14:
                    i3 = i3 & 8;
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).preInfo;
                    o4 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o2).postInfo;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$ProcessCallback) arg1).processAppeared(o1, o3, o4);
                case 16:
                    api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(o2);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 17:
                    return;
            }
        }
    }

    /** removeFromDisappearedInLayout(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void removeFromDisappearedInLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).flags;
                    i0 = i0 & -2;
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).flags = i0;
                    return;
            }
        }
    }

    /** removeViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void removeViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
                    i0 = ((api.androidx.collection.LongSparseArray) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
                    o1 = ((api.androidx.collection.LongSparseArray) o1).valueAt(i0);
                    if (arg1 != o1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mOldChangedHolders;
                    ((api.androidx.collection.LongSparseArray) o1).removeAt(i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.ViewInfoStore) self).mLayoutHolderMap;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(arg1);
                case 7:
                    return;
            }
        }
    }
}
