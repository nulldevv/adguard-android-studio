package lowered.androidx.appcompat.graphics.drawable;

/** androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState */
public final class AnimatedStateListDrawableCompat$AnimatedStateListState {
    public static final long REVERSED_BIT = 4294967296L;
    public static final long REVERSIBLE_FLAG_BIT = 8589934592L;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object mStateIds;
    /** Landroidx/collection/LongSparseArray; */
    public Object mTransitions;

    /** <init>(Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat$AnimatedStateListState;Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat;Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).$init(arg1, arg2, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) arg1).mTransitions;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions = arg2;
                    arg1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) arg1).mStateIds;
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) arg1).$init();
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions = arg1;
                    arg1 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) arg1).$init();
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds = arg1;
                case 3:
                    return;
            }
        }
    }

    /** generateTransitionKey(II)J */
    public static long generateTransitionKey(int arg1, int arg2) throws Throwable {
        long l0 = 0L, lA0 = 0L;
        l0 = (long) arg1;
        arg1 = 32;
        l0 = l0 << arg1;
        lA0 = (long) arg2;
        lA0 = lA0 | l0;
        return lA0;
    }

    /** addStateSet([ILandroid/graphics/drawable/Drawable;I)I */
    public static int addStateSet(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).$parent$addStateSet(arg1, arg2);
        arg2 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds;
        oA3 = api.java.lang.Integer.valueOf(arg3);
        ((api.androidx.collection.SparseArrayCompat) arg2).put(iA1, oA3);
        return iA1;
    }

    /** addTransition(IILandroid/graphics/drawable/Drawable;Z)I */
    public static int addTransition(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o4 = null, o7 = null, oA4 = null;
        int iA3 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l7 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).$parent$addChild(arg3);
                    l0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.generateTransitionKey(arg1, arg2);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    l2 = 8589934592L;
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    o4 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
                    l5 = (long) iA3;
                    l7 = l5 | l2;
                    o7 = api.java.lang.Long.valueOf(l7);
                    ((api.androidx.collection.LongSparseArray) o4).append(l0, o7);
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    lA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.generateTransitionKey(arg2, arg1);
                    oA4 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
                    l0 = 4294967296L;
                    l0 = l0 | l5;
                    l0 = l0 | l2;
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.androidx.collection.LongSparseArray) oA4).append(lA1, o0);
                case 5:
                    return iA3;
            }
        }
    }

    /** getKeyframeIdAt(I)I */
    public static int getKeyframeIdAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    oA1 = ((api.androidx.collection.SparseArrayCompat) o1).get(arg1, o0);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) oA1).intValue();
                case 3:
                    return i0;
            }
        }
    }

    /** indexOfKeyframe([I)I */
    public static int indexOfKeyframe(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).$parent$indexOfStateSet(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    return iA1;
                case 2:
                    arg1 = api.android.util.StateSet.WILD_CARD;
                    iA1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).$parent$indexOfStateSet(arg1);
                    return iA1;
            }
        }
    }

    /** indexOfTransition(II)I */
    public static int indexOfTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l1 = 0L, lA1 = 0L;
        lA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.generateTransitionKey(arg1, arg2);
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
        l1 = -1L;
        o1 = api.java.lang.Long.valueOf(l1);
        oA1 = ((api.androidx.collection.LongSparseArray) o0).get(lA1, o1);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
        lA1 = ((api.java.lang.Long) oA1).longValue();
        arg1 = (int) lA1;
        return arg1;
    }

    /** isTransitionReversed(II)Z */
    public static int isTransitionReversed(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l0 = 0L, l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    lA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.generateTransitionKey(arg1, arg2);
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
                    l1 = -1L;
                    o1 = api.java.lang.Long.valueOf(l1);
                    oA1 = ((api.androidx.collection.LongSparseArray) o0).get(lA1, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) oA1).longValue();
                    l0 = 4294967296L;
                    lA1 = lA1 & l0;
                    l0 = 0L;
                    arg1 = Long.compare(lA1, l0);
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

    /** mutate()V */
    public static void mutate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
        o0 = ((api.androidx.collection.LongSparseArray) o0).$clone();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions = o0;
        o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds;
        o0 = ((api.androidx.collection.SparseArrayCompat) o0).$clone();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mStateIds = o0;
        return;
    }

    /** newDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) o0).$init(self, o1);
        return o0;
    }

    /** newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.$allocate();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat) o0).$init(self, arg1);
        return o0;
    }

    /** transitionHasReversibleFlag(II)Z */
    public static int transitionHasReversibleFlag(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l0 = 0L, l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    lA1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.generateTransitionKey(arg1, arg2);
                    o0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) self).mTransitions;
                    l1 = -1L;
                    o1 = api.java.lang.Long.valueOf(l1);
                    oA1 = ((api.androidx.collection.LongSparseArray) o0).get(lA1, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) oA1).longValue();
                    l0 = 8589934592L;
                    lA1 = lA1 & l0;
                    l0 = 0L;
                    arg1 = Long.compare(lA1, l0);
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
}
