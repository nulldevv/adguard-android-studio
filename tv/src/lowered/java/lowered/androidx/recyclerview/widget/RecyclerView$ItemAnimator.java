package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$ItemAnimator */
public abstract class RecyclerView$ItemAnimator {
    public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    public static final int FLAG_CHANGED = 2;
    public static final int FLAG_INVALIDATED = 4;
    public static final int FLAG_MOVED = 2048;
    public static final int FLAG_REMOVED = 8;
    public long mAddDuration;
    public long mChangeDuration;
    /** Ljava/util/ArrayList; */
    public Object mFinishedListeners;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorListener; */
    public Object mListener;
    public long mMoveDuration;
    public long mRemoveDuration;

    /** animateAppearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public abstract boolean animateAppearance(Object arg1, Object arg2, Object arg3);

    /** animateChange(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public abstract boolean animateChange(Object arg1, Object arg2, Object arg3, Object arg4);

    /** animateDisappearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public abstract boolean animateDisappearance(Object arg1, Object arg2, Object arg3);

    /** animatePersistence(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public abstract boolean animatePersistence(Object arg1, Object arg2, Object arg3);

    /** endAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public abstract void endAnimation(Object arg1);

    /** endAnimations()V */
    public abstract void endAnimations();

    /** isRunning()Z */
    public abstract boolean isRunning$();

    /** runPendingAnimations()V */
    public abstract void runPendingAnimations();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mListener = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mFinishedListeners = o0;
        l0 = 120L;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mAddDuration = l0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mRemoveDuration = l0;
        l0 = 250L;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mMoveDuration = l0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mChangeDuration = l0;
        return;
    }

    /** buildAdapterChangeFlagsForAnimations(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int buildAdapterChangeFlagsForAnimations(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mFlags;
                    i1 = i0 & 14;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isInvalid();
                    i3 = 4;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i0 = i0 & i3;
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getOldPosition();
                    iA0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getAdapterPosition();
                    i2 = -1;
                    if (i0 == i2) { block = 7; continue; }
                case 4:
                    if (iA0 == i2) { block = 7; continue; }
                case 5:
                    if (i0 == iA0) { block = 7; continue; }
                case 6:
                    i1 = i1 | 2048;
                case 7:
                    return i1;
            }
        }
    }

    /** canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int canReuseUpdatedViewHolder(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/util/List;)Z */
    public static int canReuseUpdatedViewHolder$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).canReuseUpdatedViewHolder(arg1);
        return iA1;
    }

    /** dispatchAnimationFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchAnimationFinished(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).onAnimationFinished(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener) o0).onAnimationFinished(arg1);
                case 2:
                    return;
            }
        }
    }

    /** dispatchAnimationStarted(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchAnimationStarted(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).onAnimationStarted(arg1);
        return;
    }

    /** dispatchAnimationsFinished()V */
    public static void dispatchAnimationsFinished(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mFinishedListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mFinishedListeners;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorFinishedListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorFinishedListener) o2).onAnimationsFinished();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mFinishedListeners;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** getAddDuration()J */
    public static long getAddDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mAddDuration;
        return l0;
    }

    /** getChangeDuration()J */
    public static long getChangeDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mChangeDuration;
        return l0;
    }

    /** getMoveDuration()J */
    public static long getMoveDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mMoveDuration;
        return l0;
    }

    /** getRemoveDuration()J */
    public static long getRemoveDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mRemoveDuration;
        return l0;
    }

    /** isRunning(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorFinishedListener;)Z */
    public static int isRunning(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).isRunning();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorFinishedListener) arg1).onAnimationsFinished();
                    block = 4; continue;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mFinishedListeners;
                    ((api.java.util.ArrayList) o1).add(arg1);
                case 4:
                    return i0;
            }
        }
    }

    /** obtainHolderInfo()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object obtainHolderInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) o0).$init();
        return o0;
    }

    /** onAnimationFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onAnimationFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationStarted(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onAnimationStarted(Object self, Object arg1) throws Throwable {
        return;
    }

    /** recordPostLayoutInformation(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object recordPostLayoutInformation(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).obtainHolderInfo();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg1).setFrom(arg2);
        return arg1;
    }

    /** recordPreLayoutInformation(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public static Object recordPreLayoutInformation(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).obtainHolderInfo();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg1).setFrom(arg2);
        return arg1;
    }

    /** setAddDuration(J)V */
    public static void setAddDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mAddDuration = arg1;
        return;
    }

    /** setChangeDuration(J)V */
    public static void setChangeDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mChangeDuration = arg1;
        return;
    }

    /** setListener(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorListener;)V */
    public static void setListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mListener = arg1;
        return;
    }

    /** setMoveDuration(J)V */
    public static void setMoveDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mMoveDuration = arg1;
        return;
    }

    /** setRemoveDuration(J)V */
    public static void setRemoveDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).mRemoveDuration = arg1;
        return;
    }
}
