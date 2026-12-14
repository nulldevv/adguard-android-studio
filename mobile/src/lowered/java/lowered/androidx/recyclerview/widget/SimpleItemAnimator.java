package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.SimpleItemAnimator */
public abstract class SimpleItemAnimator {
    public static final boolean DEBUG = false;
    public static final String TAG = "SimpleItemAnimator";
    public boolean mSupportsChangeAnimations;

    /** animateAdd(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public abstract boolean animateAdd(Object arg1);

    /** animateChange(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z */
    public abstract boolean animateChange$(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6);

    /** animateMove(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z */
    public abstract boolean animateMove(Object arg1, int arg2, int arg3, int arg4, int arg5);

    /** animateRemove(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public abstract boolean animateRemove(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).$init();
        i0 = 1;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).mSupportsChangeAnimations = i0;
        return;
    }

    /** animateAppearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public static int animateAppearance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).left;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).left;
                    if (i2 != i4) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).top;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).top;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    o0 = self;
                    o1 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) o0).animateMove(o1, i2, i3, i4, i5);
                    return iA1;
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).animateAdd(arg1);
                    return iA1;
            }
        }
    }

    /** animateChange(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public static int animateChange(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).left;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).shouldIgnore();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).left;
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    i6 = iA3;
                    i5 = iA4;
                    block = 3; continue;
                case 2:
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg4).left;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg4).top;
                    i5 = iA3;
                    i6 = iA4;
                case 3:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) o0).animateChange(o1, o2, i3, i4, i5, i6);
                    return iA1;
            }
        }
    }

    /** animateDisappearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public static int animateDisappearance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).left;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).top;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    if (arg3 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getLeft();
                case 2:
                    i4 = i0;
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).left;
                    block = 2; continue;
                case 4:
                    if (arg3 != null) { block = 7; continue; }
                case 5:
                    iA3 = ((api.android.view.View) arg2).getTop();
                case 6:
                    i5 = iA3;
                    block = 8; continue;
                case 7:
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    block = 6; continue;
                case 8:
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isRemoved();
                    if (iA3 != 0) { block = 12; continue; }
                case 9:
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    if (i3 == i5) { block = 12; continue; }
                case 11:
                    iA3 = ((api.android.view.View) arg2).getWidth();
                    iA3 = iA3 + i4;
                    i0 = ((api.android.view.View) arg2).getHeight();
                    i0 = i0 + i5;
                    ((api.android.view.View) arg2).layout(i4, i5, iA3, i0);
                    o0 = self;
                    o1 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) o0).animateMove(o1, i2, i3, i4, i5);
                    return iA1;
                case 12:
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).animateRemove(arg1);
                    return iA1;
            }
        }
    }

    /** animatePersistence(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z */
    public static int animatePersistence(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).left;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).left;
                    if (i2 != i4) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).top;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg2).top;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo) arg3).top;
                    o0 = self;
                    o1 = arg1;
                    iA1 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) o0).animateMove(o1, i2, i3, i4, i5);
                    return iA1;
            }
        }
    }

    /** canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int canReuseUpdatedViewHolder(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).mSupportsChangeAnimations;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isInvalid();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** dispatchAddFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchAddFinished(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onAddFinished(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationFinished(arg1);
        return;
    }

    /** dispatchAddStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchAddStarting(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onAddStarting(arg1);
        return;
    }

    /** dispatchChangeFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void dispatchChangeFinished(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onChangeFinished(arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationFinished(arg1);
        return;
    }

    /** dispatchChangeStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void dispatchChangeStarting(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onChangeStarting(arg1, arg2);
        return;
    }

    /** dispatchMoveFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchMoveFinished(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onMoveFinished(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationFinished(arg1);
        return;
    }

    /** dispatchMoveStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchMoveStarting(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onMoveStarting(arg1);
        return;
    }

    /** dispatchRemoveFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchRemoveFinished(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onRemoveFinished(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationFinished(arg1);
        return;
    }

    /** dispatchRemoveStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchRemoveStarting(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).onRemoveStarting(arg1);
        return;
    }

    /** getSupportsChangeAnimations()Z */
    public static int getSupportsChangeAnimations(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).mSupportsChangeAnimations;
        return i0;
    }

    /** onAddFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onAddFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAddStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onAddStarting(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onChangeFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void onChangeFinished(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** onChangeStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void onChangeStarting(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** onMoveFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onMoveFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onMoveStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onMoveStarting(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onRemoveFinished(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onRemoveFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onRemoveStarting(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onRemoveStarting(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSupportsChangeAnimations(Z)V */
    public static void setSupportsChangeAnimations(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).mSupportsChangeAnimations = arg1;
        return;
    }
}
