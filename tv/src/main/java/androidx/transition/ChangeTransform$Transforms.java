package androidx.transition;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.transition.ChangeTransform;

/** ChangeTransform.java */
class ChangeTransform$Transforms {
    final float mRotationX;
    final float mRotationY;
    final float mRotationZ;
    final float mScaleX;
    final float mScaleY;
    final float mTranslationX;
    final float mTranslationY;
    final float mTranslationZ;

    public ChangeTransform$Transforms(View view) {
        this.mTranslationX = view.getTranslationX();
        this.mTranslationY = view.getTranslationY();
        this.mTranslationZ = ViewCompat.getTranslationZ(view);
        this.mScaleX = view.getScaleX();
        this.mScaleY = view.getScaleY();
        this.mRotationX = view.getRotationX();
        this.mRotationY = view.getRotationY();
        this.mRotationZ = view.getRotation();
    }

    public boolean equals(Object object) {
        boolean bl = object instanceof ChangeTransform$Transforms;
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        object = (ChangeTransform$Transforms)object;
        bl = bl2;
        if (((ChangeTransform$Transforms)object).mTranslationX == this.mTranslationX) {
            bl = bl2;
            if (((ChangeTransform$Transforms)object).mTranslationY == this.mTranslationY) {
                bl = bl2;
                if (((ChangeTransform$Transforms)object).mTranslationZ == this.mTranslationZ) {
                    bl = bl2;
                    if (((ChangeTransform$Transforms)object).mScaleX == this.mScaleX) {
                        bl = bl2;
                        if (((ChangeTransform$Transforms)object).mScaleY == this.mScaleY) {
                            bl = bl2;
                            if (((ChangeTransform$Transforms)object).mRotationX == this.mRotationX) {
                                bl = bl2;
                                if (((ChangeTransform$Transforms)object).mRotationY == this.mRotationY) {
                                    bl = bl2;
                                    if (((ChangeTransform$Transforms)object).mRotationZ == this.mRotationZ) {
                                        bl = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return bl;
    }

    public int hashCode() {
        float f3 = this.mTranslationX;
        int n2 = 0;
        int n3 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mTranslationY;
        int n4 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mTranslationZ;
        int n5 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mScaleX;
        int n6 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mScaleY;
        int n7 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mRotationX;
        int n8 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mRotationY;
        int n9 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
        f3 = this.mRotationZ;
        if (f3 != 0.0f) {
            n2 = Float.floatToIntBits(f3);
        }
        return ((((((n3 * 31 + n4) * 31 + n5) * 31 + n6) * 31 + n7) * 31 + n8) * 31 + n9) * 31 + n2;
    }

    public void restore(View view) {
        ChangeTransform.setTransforms(view, this.mTranslationX, this.mTranslationY, this.mTranslationZ, this.mScaleX, this.mScaleY, this.mRotationX, this.mRotationY, this.mRotationZ);
    }
}
