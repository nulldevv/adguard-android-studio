package lowered.androidx.recyclerview.widget;

/** DefaultItemAnimator.java (androidx.recyclerview.widget.DefaultItemAnimator) */
public final class DefaultItemAnimator {
    public static boolean DEBUG;
    /** Landroid/animation/TimeInterpolator; */
    public static Object sDefaultInterpolator;
    /** Ljava/util/ArrayList; */
    public Object mAddAnimations;
    /** Ljava/util/ArrayList; */
    public Object mAdditionsList;
    /** Ljava/util/ArrayList; */
    public Object mChangeAnimations;
    /** Ljava/util/ArrayList; */
    public Object mChangesList;
    /** Ljava/util/ArrayList; */
    public Object mMoveAnimations;
    /** Ljava/util/ArrayList; */
    public Object mMovesList;
    /** Ljava/util/ArrayList; */
    public Object mPendingAdditions;
    /** Ljava/util/ArrayList; */
    public Object mPendingChanges;
    /** Ljava/util/ArrayList; */
    public Object mPendingMoves;
    /** Ljava/util/ArrayList; */
    public Object mPendingRemovals;
    /** Ljava/util/ArrayList; */
    public Object mRemoveAnimations;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAddAnimations = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMoveAnimations = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mRemoveAnimations = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations = o0;
        return;
    }

    /** animateRemoveImpl(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void animateRemoveImpl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        long l2 = 0L;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = ((api.android.view.View) o0).animate();
        o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mRemoveAnimations;
        ((api.java.util.ArrayList) o2).add(arg1);
        l2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getRemoveDuration();
        o2 = ((api.android.view.ViewPropertyAnimator) o1).setDuration(l2);
        i3 = 0;
        o3 = null;
        o2 = ((api.android.view.ViewPropertyAnimator) o2).alpha(Float.intBitsToFloat(i3));
        o3 = api.androidx.recyclerview.widget.DefaultItemAnimator$4.$allocate();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$4) o3).$init(self, arg1, o1, o0);
        arg1 = ((api.android.view.ViewPropertyAnimator) o2).setListener(o3);
        ((api.android.view.ViewPropertyAnimator) arg1).start();
        return;
    }

    /** endChangeAnimation(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void endChangeAnimation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.class);
                    i2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimationIfNecessary(o1, arg2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o1).oldHolder;
                    if (o2 != null) { block = 6; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o1).newHolder;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) arg1).remove(o1);
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;)V */
    public static void endChangeAnimationIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).oldHolder;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimationIfNecessary(arg1, o0);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).newHolder;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimationIfNecessary(arg1, o0);
                case 4:
                    return;
            }
        }
    }

    /** endChangeAnimationIfNecessary(Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int endChangeAnimationIfNecessary$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).newHolder;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o0 != arg2) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).newHolder = o2;
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).oldHolder;
                    if (o0 != arg2) { block = 5; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).oldHolder = o2;
                    i3 = i1;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    i0 = 0x3f800000;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchChangeFinished(arg2, i3);
                    return i1;
                case 5:
                    return i3;
            }
        }
    }

    /** resetAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void resetAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o0).$init();
                    o0 = ((api.android.animation.ValueAnimator) o0).getInterpolator();
                    api.androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o0 = ((api.android.view.View) o0).animate();
                    o1 = api.androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator;
                    ((api.android.view.ViewPropertyAnimator) o0).setInterpolator(o1);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endAnimation(arg1);
                    return;
            }
        }
    }

    /** animateAdd(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int animateAdd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).resetAnimation(arg1);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
        ((api.java.util.ArrayList) o0).add(arg1);
        iA1 = 1;
        return iA1;
    }

    /** animateAddImpl(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void animateAddImpl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l3 = 0L;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = ((api.android.view.View) o0).animate();
        o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAddAnimations;
        ((api.java.util.ArrayList) o2).add(arg1);
        i2 = 0x3f800000;
        o2 = ((api.android.view.ViewPropertyAnimator) o1).alpha(Float.intBitsToFloat(i2));
        l3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getAddDuration();
        o2 = ((api.android.view.ViewPropertyAnimator) o2).setDuration(l3);
        o3 = api.androidx.recyclerview.widget.DefaultItemAnimator$5.$allocate();
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) o3).$init(self, arg1, o0, o1);
        arg1 = ((api.android.view.ViewPropertyAnimator) o2).setListener(o3);
        ((api.android.view.ViewPropertyAnimator) arg1).start();
        return;
    }

    /** animateChange(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z */
    public static int animateChange(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg3;
                    i3 = arg4;
                    i4 = arg5;
                    i5 = arg6;
                    iA1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) o0).animateMove(o1, i2, i3, i4, i5);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o1).getTranslationY());
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o2).getAlpha());
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).resetAnimation(arg1);
                    i3 = arg5 - arg3;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i4 = arg6 - arg4;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i1));
                    i4 = (int) Float.intBitsToFloat(i4);
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.android.view.View) o5).setTranslationX(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i2));
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).resetAnimation(arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    i1 = -i3;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    i1 = -i4;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    o8 = api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.$allocate();
                    o1 = o8;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    i7 = arg6;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o1).$init(o2, o3, i4, i5, i6, i7);
                    ((api.java.util.ArrayList) o0).add(o8);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** animateChangeImpl(Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;)V */
    public static void animateChangeImpl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).oldHolder;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).newHolder;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.android.view.View) o0).animate();
                    l4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getChangeDuration();
                    o3 = ((api.android.view.ViewPropertyAnimator) o3).setDuration(l4);
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations;
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).oldHolder;
                    ((api.java.util.ArrayList) o4).add(o5);
                    i4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).toX;
                    i5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).fromX;
                    i4 = i4 - i5;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.view.ViewPropertyAnimator) o3).translationX(Float.intBitsToFloat(i4));
                    i4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).toY;
                    i5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).fromY;
                    i4 = i4 - i5;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.view.ViewPropertyAnimator) o3).translationY(Float.intBitsToFloat(i4));
                    o4 = ((api.android.view.ViewPropertyAnimator) o3).alpha(Float.intBitsToFloat(i2));
                    o5 = api.androidx.recyclerview.widget.DefaultItemAnimator$7.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$7) o5).$init(self, arg1, o3, o0);
                    o0 = ((api.android.view.ViewPropertyAnimator) o4).setListener(o5);
                    ((api.android.view.ViewPropertyAnimator) o0).start();
                case 7:
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.android.view.View) o1).animate();
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations;
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) arg1).newHolder;
                    ((api.java.util.ArrayList) o3).add(o4);
                    o3 = ((api.android.view.ViewPropertyAnimator) o0).translationX(Float.intBitsToFloat(i2));
                    o2 = ((api.android.view.ViewPropertyAnimator) o3).translationY(Float.intBitsToFloat(i2));
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getChangeDuration();
                    o2 = ((api.android.view.ViewPropertyAnimator) o2).setDuration(l3);
                    i3 = 0x3f800000;
                    o2 = ((api.android.view.ViewPropertyAnimator) o2).alpha(Float.intBitsToFloat(i3));
                    o3 = api.androidx.recyclerview.widget.DefaultItemAnimator$8.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) o3).$init(self, arg1, o0, o1);
                    arg1 = ((api.android.view.ViewPropertyAnimator) o2).setListener(o3);
                    ((api.android.view.ViewPropertyAnimator) arg1).start();
                case 9:
                    return;
            }
        }
    }

    /** animateMove(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z */
    public static int animateMove(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA2 = null, oA3 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i4 = arg2 + i1;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg2 = Float.floatToRawIntBits(((api.android.view.View) oA2).getTranslationY());
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    i5 = arg3 + arg2;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).resetAnimation(arg1);
                    arg2 = arg4 - i4;
                    arg3 = arg5 - i5;
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = -arg2;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(arg2));
                case 5:
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    arg2 = -arg3;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(arg2));
                case 7:
                    oA2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    oA3 = api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.$allocate();
                    o2 = oA3;
                    o3 = arg1;
                    i6 = arg4;
                    i7 = arg5;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o2).$init(o3, i4, i5, i6, i7);
                    ((api.java.util.ArrayList) oA2).add(oA3);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** animateMoveImpl(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)V */
    public static void animateMoveImpl(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i3 = 0, i5 = 0;
        long lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i3 = arg4 - arg2;
                    i5 = arg5 - arg3;
                    arg2 = 0;
                    oA2 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.android.view.View) o4).animate();
                    ((api.android.view.ViewPropertyAnimator) oA3).translationX(Float.intBitsToFloat(arg2));
                case 2:
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    oA3 = ((api.android.view.View) o4).animate();
                    ((api.android.view.ViewPropertyAnimator) oA3).translationY(Float.intBitsToFloat(arg2));
                case 4:
                    o6 = ((api.android.view.View) o4).animate();
                    oA2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMoveAnimations;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    lA2 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getMoveDuration();
                    oA2 = ((api.android.view.ViewPropertyAnimator) o6).setDuration(lA2);
                    oA3 = api.androidx.recyclerview.widget.DefaultItemAnimator$6.$allocate();
                    o0 = oA3;
                    o1 = self;
                    o2 = arg1;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) o0).$init(o1, o2, i3, o4, i5, o6);
                    arg1 = ((api.android.view.ViewPropertyAnimator) oA2).setListener(oA3);
                    ((api.android.view.ViewPropertyAnimator) arg1).start();
                    return;
            }
        }
    }

    /** animateRemove(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int animateRemove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).resetAnimation(arg1);
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
        ((api.java.util.ArrayList) o0).add(arg1);
        iA1 = 1;
        return iA1;
    }

    /** canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/util/List;)Z */
    public static int canReuseUpdatedViewHolder(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).$parent$canReuseUpdatedViewHolder(arg1, arg2);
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

    /** cancelAll(Ljava/util/List;)V */
    public static void cancelAll(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    o1 = ((api.android.view.View) o1).animate();
                    ((api.android.view.ViewPropertyAnimator) o1).cancel();
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dispatchFinishedWhenDone()V */
    public static void dispatchFinishedWhenDone(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).isRunning();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationsFinished();
                case 2:
                    return;
            }
        }
    }

    /** endAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void endAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = ((api.android.view.View) o0).animate();
                    ((api.android.view.ViewPropertyAnimator) o1).cancel();
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 + -1;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i1 < 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.class);
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o3).holder;
                    if (o3 != arg1) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i2));
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i2));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(arg1);
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    ((api.java.util.ArrayList) o2).remove(i1);
                case 4:
                    i1 = i1 + -1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimation(o1, arg1);
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    i1 = ((api.java.util.ArrayList) o1).remove(arg1);
                    i3 = 0x3f800000;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i3));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchRemoveFinished(arg1);
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    i1 = ((api.java.util.ArrayList) o1).remove(arg1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i3));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchAddFinished(arg1);
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 + -1;
                case 10:
                    if (i1 < 0) { block = 14; continue; }
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    o4 = ((api.java.util.ArrayList) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimation(o4, arg1);
                    i4 = ((api.java.util.ArrayList) o4).isEmpty();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    ((api.java.util.ArrayList) o4).remove(i1);
                case 13:
                    i1 = i1 + -1;
                    block = 10; continue;
                case 14:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 + -1;
                case 15:
                    if (i1 < 0) { block = 23; continue; }
                case 16:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    o4 = ((api.java.util.ArrayList) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    i5 = ((api.java.util.ArrayList) o4).size();
                    i5 = i5 + -1;
                case 17:
                    if (i5 < 0) { block = 22; continue; }
                case 18:
                    o6 = ((api.java.util.ArrayList) o4).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.class);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o6).holder;
                    if (o6 != arg1) { block = 21; continue; }
                case 19:
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i2));
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i2));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(arg1);
                    ((api.java.util.ArrayList) o4).remove(i5);
                    i4 = ((api.java.util.ArrayList) o4).isEmpty();
                    if (i4 == 0) { block = 22; continue; }
                case 20:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    ((api.java.util.ArrayList) o4).remove(i1);
                    block = 22; continue;
                case 21:
                    i5 = i5 + -1;
                    block = 17; continue;
                case 22:
                    i1 = i1 + -1;
                    block = 15; continue;
                case 23:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 + -1;
                case 24:
                    if (i1 < 0) { block = 29; continue; }
                case 25:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                    i4 = ((api.java.util.ArrayList) o2).remove(arg1);
                    if (i4 == 0) { block = 28; continue; }
                case 26:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i3));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchAddFinished(arg1);
                    i2 = ((api.java.util.ArrayList) o2).isEmpty();
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    ((api.java.util.ArrayList) o2).remove(i1);
                case 28:
                    i1 = i1 + -1;
                    block = 24; continue;
                case 29:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mRemoveAnimations;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAddAnimations;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMoveAnimations;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).dispatchFinishedWhenDone();
                    return;
            }
        }
    }

    /** endAnimations()V */
    public static void endAnimations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.class);
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o2).holder;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    ((api.android.view.View) o3).setTranslationY(Float.intBitsToFloat(i1));
                    ((api.android.view.View) o3).setTranslationX(Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o2).holder;
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(o1);
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    ((api.java.util.ArrayList) o1).remove(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 4:
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchRemoveFinished(o2);
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    ((api.java.util.ArrayList) o2).remove(i0);
                    i0 = i0 + -1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 7:
                    i2 = 0x3f800000;
                    if (i0 < 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    ((api.android.view.View) o4).setAlpha(Float.intBitsToFloat(i2));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchAddFinished(o3);
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    ((api.java.util.ArrayList) o2).remove(i0);
                    i0 = i0 + -1;
                    block = 7; continue;
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 10:
                    if (i0 < 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.class);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimationIfNecessary(o3);
                    i0 = i0 + -1;
                    block = 10; continue;
                case 12:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).isRunning();
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 15:
                    if (i0 < 0) { block = 22; continue; }
                case 16:
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    i4 = ((api.java.util.ArrayList) o3).size();
                    i4 = i4 + -1;
                case 17:
                    if (i4 < 0) { block = 21; continue; }
                case 18:
                    o5 = ((api.java.util.ArrayList) o3).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.class);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o5).holder;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).itemView;
                    ((api.android.view.View) o6).setTranslationY(Float.intBitsToFloat(i1));
                    ((api.android.view.View) o6).setTranslationX(Float.intBitsToFloat(i1));
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o5).holder;
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchMoveFinished(o5);
                    ((api.java.util.ArrayList) o3).remove(i4);
                    i5 = ((api.java.util.ArrayList) o3).isEmpty();
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    ((api.java.util.ArrayList) o5).remove(o3);
                case 20:
                    i4 = i4 + -1;
                    block = 17; continue;
                case 21:
                    i0 = i0 + -1;
                    block = 15; continue;
                case 22:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 23:
                    if (i0 < 0) { block = 30; continue; }
                case 24:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    i3 = ((api.java.util.ArrayList) o1).size();
                    i3 = i3 + -1;
                case 25:
                    if (i3 < 0) { block = 29; continue; }
                case 26:
                    o4 = ((api.java.util.ArrayList) o1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).itemView;
                    ((api.android.view.View) o5).setAlpha(Float.intBitsToFloat(i2));
                    ((api.androidx.recyclerview.widget.SimpleItemAnimator) self).dispatchAddFinished(o4);
                    ((api.java.util.ArrayList) o1).remove(i3);
                    i4 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    ((api.java.util.ArrayList) o4).remove(o1);
                case 28:
                    i3 = i3 + -1;
                    block = 25; continue;
                case 29:
                    i0 = i0 + -1;
                    block = 23; continue;
                case 30:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 31:
                    if (i0 < 0) { block = 38; continue; }
                case 32:
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    i2 = ((api.java.util.ArrayList) o1).size();
                    i2 = i2 + -1;
                case 33:
                    if (i2 < 0) { block = 37; continue; }
                case 34:
                    o3 = ((api.java.util.ArrayList) o1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.class);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).endChangeAnimationIfNecessary(o3);
                    i3 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i3 == 0) { block = 36; continue; }
                case 35:
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    ((api.java.util.ArrayList) o3).remove(o1);
                case 36:
                    i2 = i2 + -1;
                    block = 33; continue;
                case 37:
                    i0 = i0 + -1;
                    block = 31; continue;
                case 38:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mRemoveAnimations;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).cancelAll(o0);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMoveAnimations;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).cancelAll(o0);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAddAnimations;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).cancelAll(o0);
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).cancelAll(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).dispatchAnimationsFinished();
                    return;
            }
        }
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMoveAnimations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mRemoveAnimations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAddAnimations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangeAnimations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 13:
                    i0 = 1;
                case 14:
                    return i0;
            }
        }
    }

    /** runPendingAnimations()V */
    public static void runPendingAnimations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l6 = 0L, l7 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    i0 = i0 ^ 1;
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    i1 = i1 ^ 1;
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    i2 = ((api.java.util.ArrayList) o2).isEmpty();
                    i2 = i2 ^ 1;
                    o3 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    i3 = ((api.java.util.ArrayList) o3).isEmpty();
                    i3 = i3 ^ 1;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    if (i3 != 0) { block = 5; continue; }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).animateRemoveImpl(o5);
                    block = 6; continue;
                case 8:
                    o4 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingRemovals;
                    ((api.java.util.ArrayList) o4).clear();
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    ((api.java.util.ArrayList) o5).addAll(o6);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mMovesList;
                    ((api.java.util.ArrayList) o6).add(o5);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingMoves;
                    ((api.java.util.ArrayList) o6).clear();
                    o6 = api.androidx.recyclerview.widget.DefaultItemAnimator$1.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$1) o6).$init(self, o5);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.class);
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) o5).holder;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).itemView;
                    l7 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getRemoveDuration();
                    api.androidx.core.view.ViewCompat.postOnAnimationDelayed(o5, o6, l7);
                    block = 12; continue;
                case 11:
                    ((api.java.lang.Runnable) o6).run();
                case 12:
                    if (i2 == 0) { block = 16; continue; }
                case 13:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    ((api.java.util.ArrayList) o5).addAll(o6);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mChangesList;
                    ((api.java.util.ArrayList) o6).add(o5);
                    o6 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingChanges;
                    ((api.java.util.ArrayList) o6).clear();
                    o6 = api.androidx.recyclerview.widget.DefaultItemAnimator$2.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) o6).$init(self, o5);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.class);
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o5).oldHolder;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).itemView;
                    l7 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getRemoveDuration();
                    api.androidx.core.view.ViewCompat.postOnAnimationDelayed(o5, o6, l7);
                    block = 16; continue;
                case 15:
                    ((api.java.lang.Runnable) o6).run();
                case 16:
                    if (i3 == 0) { block = 31; continue; }
                case 17:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    ((api.java.util.ArrayList) o3).addAll(o5);
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mAdditionsList;
                    ((api.java.util.ArrayList) o5).add(o3);
                    o5 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) self).mPendingAdditions;
                    ((api.java.util.ArrayList) o5).clear();
                    o5 = api.androidx.recyclerview.widget.DefaultItemAnimator$3.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator$3) o5).$init(self, o3);
                    if (i0 != 0) { block = 22; continue; }
                case 18:
                    if (i1 != 0) { block = 22; continue; }
                case 19:
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    ((api.java.lang.Runnable) o5).run();
                    block = 31; continue;
                case 22:
                    l6 = 0L;
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    l8 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getRemoveDuration();
                    block = 25; continue;
                case 24:
                    l8 = l6;
                case 25:
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getMoveDuration();
                    block = 28; continue;
                case 27:
                    l0 = l6;
                case 28:
                    if (i2 == 0) { block = 30; continue; }
                case 29:
                    l6 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) self).getChangeDuration();
                case 30:
                    l0 = api.java.lang.Math.max(l0, l6);
                    l8 = l8 + l0;
                    o0 = ((api.java.util.ArrayList) o3).get(i4);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    api.androidx.core.view.ViewCompat.postOnAnimationDelayed(o0, o5, l8);
                case 31:
                    return;
            }
        }
    }
}
