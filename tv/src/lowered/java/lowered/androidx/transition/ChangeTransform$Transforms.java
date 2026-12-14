package lowered.androidx.transition;

/** androidx.transition.ChangeTransform$Transforms */
public final class ChangeTransform$Transforms {
    public float mRotationX;
    public float mRotationY;
    public float mRotationZ;
    public float mScaleX;
    public float mScaleY;
    public float mTranslationX;
    public float mTranslationY;
    public float mTranslationZ;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getTranslationZ(arg1));
        ((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationZ = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleX());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mScaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleY());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mScaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationX());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mRotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationY());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mRotationY = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotation());
        ((api.androidx.transition.ChangeTransform$Transforms) self).mRotationZ = Float.intBitsToFloat(iA1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.transition.ChangeTransform$Transforms ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.ChangeTransform$Transforms.class);
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mTranslationX);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mTranslationY);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mTranslationZ);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationZ);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mScaleX);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mScaleY);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mRotationX);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationX);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mRotationY);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationY);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    iA1 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) arg1).mRotationZ);
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationZ);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    i1 = 1;
                case 11:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationX);
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    i0 = i3;
                case 3:
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationY);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    i2 = i3;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationZ);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 9; continue;
                case 8:
                    i2 = i3;
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleX);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 12; continue;
                case 11:
                    i2 = i3;
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleY);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 15; continue;
                case 14:
                    i2 = i3;
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationX);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 18; continue;
                case 17:
                    i2 = i3;
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationY);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    block = 21; continue;
                case 20:
                    i2 = i3;
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationZ);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                case 23:
                    i0 = i0 + i3;
                    return i0;
            }
        }
    }

    /** restore(Landroid/view/View;)V */
    public static void restore(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i1 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationX);
        i2 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationY);
        i3 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mTranslationZ);
        i4 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleX);
        i5 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mScaleY);
        i6 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationX);
        i7 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationY);
        i8 = Float.floatToRawIntBits(((api.androidx.transition.ChangeTransform$Transforms) self).mRotationZ);
        o0 = arg1;
        api.androidx.transition.ChangeTransform.setTransforms(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
        return;
    }
}
