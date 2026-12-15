package androidx.appcompat.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;

/** AnimatedStateListDrawableCompat.java */
class AnimatedStateListDrawableCompat$AnimatedStateListState extends StateListDrawableCompat$StateListState {
    private static final long REVERSED_BIT = 4294967296L;
    private static final long REVERSIBLE_FLAG_BIT = 8589934592L;
    SparseArrayCompat mStateIds;
    LongSparseArray mTransitions;

    public AnimatedStateListDrawableCompat$AnimatedStateListState(
        AnimatedStateListDrawableCompat$AnimatedStateListState var1, AnimatedStateListDrawableCompat var2, Resources var3
    ) {
        super(var1, var2, var3);
        if (var1 != null) {
            this.mTransitions = var1.mTransitions;
            this.mStateIds = var1.mStateIds;
        } else {
            this.mTransitions = new LongSparseArray();
            this.mStateIds = new SparseArrayCompat();
        }
    }

    private static long generateTransitionKey(int number, int number2) {
        long number3 = number;
        return number2 | number3 << 32;
    }

    public int addStateSet(int[] indices, Drawable drawable, int number) {
        int number2 = super.addStateSet(indices, drawable);
        this.mStateIds.put(number2, number);
        return number2;
    }

    public int addTransition(int number, int number2, Drawable drawable, boolean flag) {
        int number3 = super.addChild(drawable);
        long number4 = generateTransitionKey(number, number2);
        long number5;
        if (flag) {
            number5 = 8589934592L;
        } else {
            number5 = 0L;
        }

        LongSparseArray mTransitions = this.mTransitions;
        long number6 = number3;
        mTransitions.append(number4, number6 | number5);
        if (flag) {
            number4 = generateTransitionKey(number2, number);
            this.mTransitions.append(number4, 4294967296L | number6 | number5);
        }

        return number3;
    }

    public int getKeyframeIdAt(int number) {
        byte octet = 0;
        if (number < 0) {
            number = octet;
        } else {
            number = (Integer)this.mStateIds.get(number, 0);
        }

        return number;
    }

    public int indexOfKeyframe(int[] indices) {
        int number = super.indexOfStateSet(indices);
        return number >= 0 ? number : super.indexOfStateSet(StateSet.WILD_CARD);
    }

    public int indexOfTransition(int number, int number2) {
        long number3 = generateTransitionKey(number, number2);
        return (int)((Long)this.mTransitions.get(number3, -1L)).longValue();
    }

    public boolean isTransitionReversed(int number, int number2) {
        long number3 = generateTransitionKey(number, number2);
        boolean flag = ((Long)this.mTransitions.get(number3, -1L) & 4294967296L) != 0L;

        return flag;
    }

    public void mutate() {
        this.mTransitions = this.mTransitions.clone();
        this.mStateIds = this.mStateIds.clone();
    }

    public Drawable newDrawable() {
        return new AnimatedStateListDrawableCompat(this, null);
    }

    public Drawable newDrawable(Resources resources) {
        return new AnimatedStateListDrawableCompat(this, resources);
    }

    public boolean transitionHasReversibleFlag(int number, int number2) {
        long number3 = generateTransitionKey(number, number2);
        boolean flag = ((Long)this.mTransitions.get(number3, -1L) & 8589934592L) != 0L;

        return flag;
    }
}
