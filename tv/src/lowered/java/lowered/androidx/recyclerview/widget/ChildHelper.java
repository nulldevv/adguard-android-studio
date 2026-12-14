package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ChildHelper */
public final class ChildHelper {
    public static final boolean DEBUG = false;
    public static final String TAG = "ChildrenHelper";
    /** Landroidx/recyclerview/widget/ChildHelper$Bucket; */
    public Object mBucket;
    /** Landroidx/recyclerview/widget/ChildHelper$Callback; */
    public Object mCallback;
    /** Ljava/util/List; */
    public Object mHiddenViews;

    /** <init>(Landroidx/recyclerview/widget/ChildHelper$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback = arg1;
        arg1 = api.androidx.recyclerview.widget.ChildHelper$Bucket.$allocate();
        ((api.androidx.recyclerview.widget.ChildHelper$Bucket) arg1).$init();
        ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews = arg1;
        return;
    }

    /** getOffset(I)I */
    public static int getOffset(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o1).getChildCount();
                    i2 = arg1;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i3 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o3).countOnesBefore(i2);
                    i3 = i2 - i3;
                    i3 = arg1 - i3;
                    if (i3 != 0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) oA1).get(i2);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    return i2;
                case 8:
                    i2 = i2 + i3;
                    block = 3; continue;
                case 9:
                    return i0;
            }
        }
    }

    /** hideViewInternal(Landroid/view/View;)V */
    public static void hideViewInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
        ((api.java.util.List) o0).add(arg1);
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).onEnteredHiddenState(arg1);
        return;
    }

    /** unhideViewInternal(Landroid/view/View;)Z */
    public static int unhideViewInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    i0 = ((api.java.util.List) o0).remove(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).onLeftHiddenState(arg1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** addView(Landroid/view/View;IZ)V */
    public static void addView(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) oA2).getChildCount();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper) self).getOffset(arg2);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).insert(arg2, arg3);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.ChildHelper) self).hideViewInternal(arg1);
                case 5:
                    oA3 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) oA3).addView(arg1, arg2);
                    return;
            }
        }
    }

    /** addView(Landroid/view/View;Z)V */
    public static void addView$2(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.ChildHelper) self).addView(arg1, i0, arg2);
        return;
    }

    /** attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)V */
    public static void attachViewToParent(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) oA2).getChildCount();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper) self).getOffset(arg2);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).insert(arg2, arg4);
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.ChildHelper) self).hideViewInternal(arg1);
                case 5:
                    oA4 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) oA4).attachViewToParent(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** detachViewFromParent(I)V */
    public static void detachViewFromParent(Object self, int arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.recyclerview.widget.ChildHelper) self).getOffset(arg1);
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
        ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).remove(arg1);
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).detachViewFromParent(arg1);
        return;
    }

    /** findHiddenNonRemovedView(I)Landroid/view/View; */
    public static Object findHiddenNonRemovedView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o3).getChildViewHolder(o2);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getLayoutPosition();
                    if (i4 != arg1) { block = 6; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isInvalid();
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getChildAt(I)Landroid/view/View; */
    public static Object getChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        arg1 = ((api.androidx.recyclerview.widget.ChildHelper) self).getOffset(arg1);
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        oA1 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).getChildAt(arg1);
        return oA1;
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).getChildCount();
        o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
        i1 = ((api.java.util.List) o1).size();
        i0 = i0 - i1;
        return i0;
    }

    /** getUnfilteredChildAt(I)Landroid/view/View; */
    public static Object getUnfilteredChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        oA1 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).getChildAt(arg1);
        return oA1;
    }

    /** getUnfilteredChildCount()I */
    public static int getUnfilteredChildCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
        i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).getChildCount();
        return i0;
    }

    /** hide(Landroid/view/View;)V */
    public static void hide(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).indexOfChild(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).set(i0);
                    ((api.androidx.recyclerview.widget.ChildHelper) self).hideViewInternal(arg1);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "view is not a child, cannot hide ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** indexOfChild(Landroid/view/View;)I */
    public static int indexOfChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    iA1 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).indexOfChild(arg1);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).get(iA1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).countOnesBefore(iA1);
                    iA1 = iA1 - i0;
                    return iA1;
            }
        }
    }

    /** isHidden(Landroid/view/View;)Z */
    public static int isHidden(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
        iA1 = ((api.java.util.List) o0).contains(arg1);
        return iA1;
    }

    /** removeAllViewsUnfiltered()V */
    public static void removeAllViewsUnfiltered(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o0).reset();
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) o1).onLeftHiddenState(o2);
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
                    ((api.java.util.List) o1).remove(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).removeAllViews();
                    return;
            }
        }
    }

    /** removeView(Landroid/view/View;)V */
    public static void removeView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).indexOfChild(arg1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).remove(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.ChildHelper) self).unhideViewInternal(arg1);
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) arg1).removeViewAt(i0);
                    return;
            }
        }
    }

    /** removeViewAt(I)V */
    public static void removeViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper) self).getOffset(arg1);
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).getChildAt(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).remove(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.ChildHelper) self).unhideViewInternal(o0);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).removeViewAt(arg1);
                    return;
            }
        }
    }

    /** removeViewIfHidden(Landroid/view/View;)Z */
    public static int removeViewIfHidden(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).indexOfChild(arg1);
                    i1 = -1;
                    i2 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ChildHelper) self).unhideViewInternal(arg1);
                    return i2;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).get(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).remove(i0);
                    ((api.androidx.recyclerview.widget.ChildHelper) self).unhideViewInternal(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    ((api.androidx.recyclerview.widget.ChildHelper$Callback) arg1).removeViewAt(i0);
                    return i2;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
        o1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", hidden list:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mHiddenViews;
        i1 = ((api.java.util.List) o1).size();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** unhide(Landroid/view/View;)V */
    public static void unhide(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper$Callback) o0).indexOfChild(arg1);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).get(i0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) self).mBucket;
                    ((api.androidx.recyclerview.widget.ChildHelper$Bucket) o1).clear(i0);
                    ((api.androidx.recyclerview.widget.ChildHelper) self).unhideViewInternal(arg1);
                    return;
                case 3:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "trying to unhide a view that was not hidden";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "view is not a child, cannot hide ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
