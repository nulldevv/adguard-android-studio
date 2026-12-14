package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.Constraints$LayoutParams */
public final class Constraints$LayoutParams {
    public float alpha;
    public boolean applyElevation;
    public float elevation;
    public float rotation;
    public float rotationX;
    public float rotationY;
    public float scaleX;
    public float scaleY;
    public float transformPivotX;
    public float transformPivotY;
    public float translationX;
    public float translationY;
    public float translationZ;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).$init(arg1, arg2);
        arg1 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).alpha = Float.intBitsToFloat(arg1);
        arg2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).applyElevation = arg2;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).elevation = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotation = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationX = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationY = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleX = Float.intBitsToFloat(arg1);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleY = Float.intBitsToFloat(arg1);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotX = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotY = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationX = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationY = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationZ = Float.intBitsToFloat(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).$init(arg1, arg2);
                    i0 = 0x3f800000;
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).alpha = Float.intBitsToFloat(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).applyElevation = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).elevation = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotation = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleX = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleY = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationZ = Float.intBitsToFloat(i2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                case 1:
                    if (i1 >= iA2) { block = 27; continue; }
                case 2:
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_alpha;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).alpha);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).alpha = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 4:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_elevation;
                    if (i0 != i2) { block = 6; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).elevation);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).elevation = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).applyElevation = i0;
                    block = 26; continue;
                case 6:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_rotationX;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationX);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationX = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 8:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_rotationY;
                    if (i0 != i2) { block = 10; continue; }
                case 9:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationY);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationY = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 10:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_rotation;
                    if (i0 != i2) { block = 12; continue; }
                case 11:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotation);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotation = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 12:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_scaleX;
                    if (i0 != i2) { block = 14; continue; }
                case 13:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleX);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleX = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 14:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_scaleY;
                    if (i0 != i2) { block = 16; continue; }
                case 15:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleY);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleY = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 16:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_transformPivotX;
                    if (i0 != i2) { block = 18; continue; }
                case 17:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotX);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotX = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 18:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_transformPivotY;
                    if (i0 != i2) { block = 20; continue; }
                case 19:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotY);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotY = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 20:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_translationX;
                    if (i0 != i2) { block = 22; continue; }
                case 21:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationX);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationX = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 22:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_translationY;
                    if (i0 != i2) { block = 24; continue; }
                case 23:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationY);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationY = Float.intBitsToFloat(i0);
                    block = 26; continue;
                case 24:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintSet_android_translationZ;
                    if (i0 != i2) { block = 26; continue; }
                case 25:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationZ);
                    i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i0, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationZ = Float.intBitsToFloat(i0);
                case 26:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 27:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** <init>(Landroidx/constraintlayout/widget/Constraints$LayoutParams;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).$init$2(arg1);
        iA1 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).alpha = Float.intBitsToFloat(iA1);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).applyElevation = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).elevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).rotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).scaleY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).transformPivotY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.Constraints$LayoutParams) self).translationZ = Float.intBitsToFloat(i0);
        return;
    }
}
