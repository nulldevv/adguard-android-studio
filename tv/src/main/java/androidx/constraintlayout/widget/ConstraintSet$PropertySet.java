package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.R.styleable;

/** ConstraintSet.java */
public class ConstraintSet$PropertySet {
    public float alpha;
    public boolean mApply = false;
    public float mProgress;
    public int mVisibilityMode;
    public int visibility = 0;

    public ConstraintSet$PropertySet() {
        this.mVisibilityMode = 0;
        this.alpha = 1.0F;
        this.mProgress = Float.NaN;
    }

    public void copyFrom(ConstraintSet$PropertySet propertySet) {
        this.mApply = propertySet.mApply;
        this.visibility = propertySet.visibility;
        this.alpha = propertySet.alpha;
        this.mProgress = propertySet.mProgress;
        this.mVisibilityMode = propertySet.mVisibilityMode;
    }

    public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.PropertySet);
        this.mApply = true;
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            if (index2 == styleable.PropertySet_android_alpha) {
                this.alpha = typedArray.getFloat(index2, this.alpha);
            } else if (index2 == styleable.PropertySet_android_visibility) {
                this.visibility = typedArray.getInt(index2, this.visibility);
                this.visibility = ConstraintSet.access$200()[this.visibility];
            } else if (index2 == styleable.PropertySet_visibilityMode) {
                this.mVisibilityMode = typedArray.getInt(index2, this.mVisibilityMode);
            } else if (index2 == styleable.PropertySet_motionProgress) {
                this.mProgress = typedArray.getFloat(index2, this.mProgress);
            }
        }

        typedArray.recycle();
    }
}
