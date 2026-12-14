package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintSet$PropertySet */
public final class ConstraintSet$PropertySet {
    public float alpha;
    public boolean mApply;
    public float mProgress;
    public int mVisibilityMode;
    public int visibility;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mApply = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mVisibilityMode = i0;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).alpha = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mProgress = Float.intBitsToFloat(i0);
        return;
    }

    /** copyFrom(Landroidx/constraintlayout/widget/ConstraintSet$PropertySet;)V */
    public static void copyFrom(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) arg1).mApply;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mApply = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) arg1).visibility;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) arg1).alpha);
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).alpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) arg1).mProgress);
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mProgress = Float.intBitsToFloat(i0);
        iA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) arg1).mVisibilityMode;
        ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mVisibilityMode = iA1;
        return;
    }

    /** fillFromAttributeList(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.PropertySet;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mApply = iA2;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 11; continue; }
                case 2:
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndex(i0);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.PropertySet_android_alpha;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).alpha);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).alpha = Float.intBitsToFloat(i1);
                    block = 10; continue;
                case 4:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.PropertySet_android_visibility;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility = i1;
                    o1 = api.androidx.constraintlayout.widget.ConstraintSet.access$200();
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility;
                    i1 = ((int[]) o1)[i2];
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).visibility = i1;
                    block = 10; continue;
                case 6:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.PropertySet_visibilityMode;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mVisibilityMode;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mVisibilityMode = i1;
                    block = 10; continue;
                case 8:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.PropertySet_motionProgress;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mProgress);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) self).mProgress = Float.intBitsToFloat(i1);
                case 10:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 11:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }
}
