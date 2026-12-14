package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintSet$Transform */
public final class ConstraintSet$Transform {
    public static final int ELEVATION = 11;
    public static final int ROTATION = 1;
    public static final int ROTATION_X = 2;
    public static final int ROTATION_Y = 3;
    public static final int SCALE_X = 4;
    public static final int SCALE_Y = 5;
    public static final int TRANSFORM_PIVOT_TARGET = 12;
    public static final int TRANSFORM_PIVOT_X = 6;
    public static final int TRANSFORM_PIVOT_Y = 7;
    public static final int TRANSLATION_X = 8;
    public static final int TRANSLATION_Y = 9;
    public static final int TRANSLATION_Z = 10;
    /** Landroid/util/SparseIntArray; */
    public static Object mapToConstant;
    public boolean applyElevation;
    public float elevation;
    public boolean mApply;
    public float rotation;
    public float rotationX;
    public float rotationY;
    public float scaleX;
    public float scaleY;
    public int transformPivotTarget;
    public float transformPivotX;
    public float transformPivotY;
    public float translationX;
    public float translationY;
    public float translationZ;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant = o0;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_rotation;
        i2 = 1;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_rotationX;
        i2 = 2;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_rotationY;
        i2 = 3;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_scaleX;
        i2 = 4;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_scaleY;
        i2 = 5;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_transformPivotX;
        i2 = 6;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_transformPivotY;
        i2 = 7;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_translationX;
        i2 = 8;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_translationY;
        i2 = 9;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_translationZ;
        i2 = 10;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_android_elevation;
        i2 = 11;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Transform_transformPivotTarget;
        i2 = 12;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).mApply = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotation = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationY = Float.intBitsToFloat(i1);
        i2 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleY = Float.intBitsToFloat(i2);
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotY = Float.intBitsToFloat(i2);
        i2 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotTarget = i2;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationZ = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).applyElevation = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).elevation = Float.intBitsToFloat(i1);
        return;
    }

    /** copyFrom(Landroidx/constraintlayout/widget/ConstraintSet$Transform;)V */
    public static void copyFrom(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).mApply;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).mApply = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).rotation);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).rotationX);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).rotationY);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).scaleX);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).scaleY);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).transformPivotX);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).transformPivotY);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotY = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).transformPivotTarget;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotTarget = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).translationX);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).translationY);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).translationZ);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationZ = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).applyElevation;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).applyElevation = i0;
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).elevation);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).elevation = Float.intBitsToFloat(iA1);
        return;
    }

    /** fillFromAttributeList(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.Transform;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).mApply = iA2;
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 17; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    o3 = api.androidx.constraintlayout.widget.ConstraintSet$Transform.mapToConstant;
                    i3 = ((api.android.util.SparseIntArray) o3).get(i2);
                    switch (i3) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    block = 16; continue;
                case 4:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotTarget;
                    i2 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotTarget = i2;
                    block = 16; continue;
                case 5:
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).applyElevation = iA2;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).elevation);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).elevation = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationZ);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationZ = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 7:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationY = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).translationX = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 9:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotY = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 10:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).transformPivotX = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 11:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleY = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 12:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).scaleX = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 13:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationY = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 14:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotationX = Float.intBitsToFloat(i2);
                    block = 16; continue;
                case 15:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotation);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) self).rotation = Float.intBitsToFloat(i2);
                case 16:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 17:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }
}
