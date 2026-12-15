package androidx.transition;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.View;

/** ChangeTransform.java */
class ChangeTransform$PathAnimatorMatrix {
    private final Matrix mMatrix = new Matrix();
    private float mTranslationX;
    private float mTranslationY;
    private final float[] mValues;
    private final View mView;

    public ChangeTransform$PathAnimatorMatrix(View mView, float[] values) {
        this.mView = mView;
        float[] values2 = (float[])values.clone();
        this.mValues = values2;
        this.mTranslationX = values2[2];
        this.mTranslationY = values2[5];
        this.setAnimationMatrix();
    }

    private void setAnimationMatrix() {
        float[] mValues = this.mValues;
        mValues[2] = this.mTranslationX;
        mValues[5] = this.mTranslationY;
        this.mMatrix.setValues(mValues);
        ViewUtils.setAnimationMatrix(this.mView, this.mMatrix);
    }

    public Matrix getMatrix() {
        return this.mMatrix;
    }

    public void setTranslation(PointF pointF) {
        this.mTranslationX = pointF.x;
        this.mTranslationY = pointF.y;
        this.setAnimationMatrix();
    }

    public void setValues(float[] values) {
        System.arraycopy(values, 0, this.mValues, 0, values.length);
        this.setAnimationMatrix();
    }
}
