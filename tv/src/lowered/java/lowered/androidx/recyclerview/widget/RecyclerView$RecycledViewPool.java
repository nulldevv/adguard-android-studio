package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$RecycledViewPool */
public final class RecyclerView$RecycledViewPool {
    public static final int DEFAULT_MAX_SCRAP = 5;
    public int mAttachCount;
    /** Landroid/util/SparseArray; */
    public Object mScrap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount = i0;
        return;
    }

    /** getScrapDataForType(I)Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool$ScrapData; */
    public static Object getScrapDataForType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) o0).$init();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    ((api.android.util.SparseArray) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** attach()V */
    public static void attach(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount;
        i0 = i0 + 1;
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount = i0;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    i1 = ((api.android.util.SparseArray) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    o1 = ((api.android.util.SparseArray) o1).valueAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) o1).mScrapHeap;
                    ((api.java.util.ArrayList) o1).clear();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount;
        i0 = i0 + -1;
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount = i0;
        return;
    }

    /** factorInBindTime(IJ)V */
    public static void factorInBindTime(Object self, int arg1, long arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mBindRunningAverageNs;
        arg2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).runningAverage(l0, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mBindRunningAverageNs = arg2;
        return;
    }

    /** factorInCreateTime(IJ)V */
    public static void factorInCreateTime(Object self, int arg1, long arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mCreateRunningAverageNs;
        arg2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).runningAverage(l0, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mCreateRunningAverageNs = arg2;
        return;
    }

    /** getRecycledView(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getRecycledView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    oA1 = ((api.android.util.SparseArray) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.class);
                    if (oA1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mScrapHeap;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mScrapHeap;
                    i0 = ((api.java.util.ArrayList) oA1).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.ArrayList) oA1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).isAttachedToTransitionOverlay();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.java.util.ArrayList) oA1).remove(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    return oA1;
                case 6:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getRecycledViewCount(I)I */
    public static int getRecycledViewCount(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mScrapHeap;
        arg1 = ((api.java.util.ArrayList) oA1).size();
        return arg1;
    }

    /** onAdapterChanged(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView$Adapter;Z)V */
    public static void onAdapterChanged(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).detach();
                case 2:
                    if (arg3 != 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mAttachCount;
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).clear();
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).attach();
                case 7:
                    return;
            }
        }
    }

    /** putRecycledView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void putRecycledView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemViewType();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(i0);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) o1).mScrapHeap;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    o0 = ((api.android.util.SparseArray) o2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.class);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) o0).mMaxScrap;
                    i2 = ((api.java.util.ArrayList) o1).size();
                    if (i0 > i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).resetInternal();
                    ((api.java.util.ArrayList) o1).add(arg1);
                    return;
            }
        }
    }

    /** runningAverage(JJ)J */
    public static long runningAverage(Object self, long arg1, long arg2) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    l0 = 4L;
                    arg1 = arg1 / l0;
                    l2 = 3L;
                    arg1 = arg1 * l2;
                    arg2 = arg2 / l0;
                    arg1 = arg1 + arg2;
                    return arg1;
            }
        }
    }

    /** setMaxRecycledViews(II)V */
    public static void setMaxRecycledViews(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mMaxScrap = arg2;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mScrapHeap;
                case 1:
                    i0 = ((api.java.util.ArrayList) oA1).size();
                    if (i0 <= arg2) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) oA1).size();
                    i0 = i0 + -1;
                    ((api.java.util.ArrayList) oA1).remove(i0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    i2 = ((api.android.util.SparseArray) o2).size();
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).mScrap;
                    o2 = ((api.android.util.SparseArray) o2).valueAt(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) o2).mScrapHeap;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i1 = i1 + i2;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** willBindInTime(IJJ)Z */
    public static int willBindInTime(Object self, int arg1, long arg2, long arg3) throws Throwable {
        Object oA1 = null;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mBindRunningAverageNs;
                    l2 = 0L;
                    arg1 = Long.compare(l0, l2);
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    arg2 = arg2 + l0;
                    arg1 = Long.compare(arg2, arg3);
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** willCreateInTime(IJJ)Z */
    public static int willCreateInTime(Object self, int arg1, long arg2, long arg3) throws Throwable {
        Object oA1 = null;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) self).getScrapDataForType(arg1);
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData) oA1).mCreateRunningAverageNs;
                    l2 = 0L;
                    arg1 = Long.compare(l0, l2);
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    arg2 = arg2 + l0;
                    arg1 = Long.compare(arg2, arg3);
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }
}
