package androidx.appcompat.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState;

/** StateListDrawableCompat.java */
class StateListDrawableCompat$StateListState extends DrawableContainerCompat$DrawableContainerState {
    int[][] mStateSets;

    public StateListDrawableCompat$StateListState(StateListDrawableCompat$StateListState stateListState, StateListDrawableCompat stateListDrawableCompat, Resources resources) {
        super(stateListState, stateListDrawableCompat, resources);
        if (stateListState != null) {
            this.mStateSets = stateListState.mStateSets;
        } else {
            this.mStateSets = new int[this.getCapacity()][];
        }
    }

    public int addStateSet(int[] indices, Drawable drawable) {
        int number = this.addChild(drawable);
        this.mStateSets[number] = indices;
        return number;
    }

    public void growArray(int number, int number2) {
        super.growArray(number, number2);
        int[][] values = new int[number2][];
        System.arraycopy(this.mStateSets, 0, values, 0, number);
        this.mStateSets = values;
    }

    public int indexOfStateSet(int[] indices) {
        int[][] mStateSets = this.mStateSets;
        int childCount = this.getChildCount();

        for (int index = 0; index < childCount; index++) {
            if (StateSet.stateSetMatches(mStateSets[index], indices)) {
                return index;
            }
        }

        return -1;
    }

    public void mutate() {
        int[][] mStateSets = this.mStateSets;
        int[][] values = new int[mStateSets.length][];

        for (int index = mStateSets.length - 1; index >= 0; index--) {
            int[] indices = this.mStateSets[index];
            int[] indices2;
            if (indices != null) {
                indices2 = (int[])indices.clone();
            } else {
                indices2 = null;
            }

            values[index] = indices2;
        }

        this.mStateSets = values;
    }

    public Drawable newDrawable() {
        return new StateListDrawableCompat(this, null);
    }

    public Drawable newDrawable(Resources resources) {
        return new StateListDrawableCompat(this, resources);
    }
}
