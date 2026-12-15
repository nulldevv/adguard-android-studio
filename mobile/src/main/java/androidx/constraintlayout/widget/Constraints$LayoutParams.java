package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.R.styleable;

/** Constraints.java */
public class Constraints$LayoutParams extends ConstraintLayout$LayoutParams {
    public float alpha = 1.0F;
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

    public Constraints$LayoutParams(int number, int number2) {
        super(number, number2);
        this.applyElevation = false;
        this.elevation = 0.0F;
        this.rotation = 0.0F;
        this.rotationX = 0.0F;
        this.rotationY = 0.0F;
        this.scaleX = 1.0F;
        this.scaleY = 1.0F;
        this.transformPivotX = 0.0F;
        this.transformPivotY = 0.0F;
        this.translationX = 0.0F;
        this.translationY = 0.0F;
        this.translationZ = 0.0F;
    }

    public Constraints$LayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int number = 0;
        this.applyElevation = false;
        this.elevation = 0.0F;
        this.rotation = 0.0F;
        this.rotationX = 0.0F;
        this.rotationY = 0.0F;
        this.scaleX = 1.0F;
        this.scaleY = 1.0F;
        this.transformPivotX = 0.0F;
        this.transformPivotY = 0.0F;
        this.translationX = 0.0F;
        this.translationY = 0.0F;
        this.translationZ = 0.0F;
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.ConstraintSet);

        for (int indexCount = typedArray.getIndexCount(); number < indexCount; number++) {
            int index = typedArray.getIndex(number);
            if (index == styleable.ConstraintSet_android_alpha) {
                this.alpha = typedArray.getFloat(index, this.alpha);
            } else if (index == styleable.ConstraintSet_android_elevation) {
                this.elevation = typedArray.getFloat(index, this.elevation);
                this.applyElevation = true;
            } else if (index == styleable.ConstraintSet_android_rotationX) {
                this.rotationX = typedArray.getFloat(index, this.rotationX);
            } else if (index == styleable.ConstraintSet_android_rotationY) {
                this.rotationY = typedArray.getFloat(index, this.rotationY);
            } else if (index == styleable.ConstraintSet_android_rotation) {
                this.rotation = typedArray.getFloat(index, this.rotation);
            } else if (index == styleable.ConstraintSet_android_scaleX) {
                this.scaleX = typedArray.getFloat(index, this.scaleX);
            } else if (index == styleable.ConstraintSet_android_scaleY) {
                this.scaleY = typedArray.getFloat(index, this.scaleY);
            } else if (index == styleable.ConstraintSet_android_transformPivotX) {
                this.transformPivotX = typedArray.getFloat(index, this.transformPivotX);
            } else if (index == styleable.ConstraintSet_android_transformPivotY) {
                this.transformPivotY = typedArray.getFloat(index, this.transformPivotY);
            } else if (index == styleable.ConstraintSet_android_translationX) {
                this.translationX = typedArray.getFloat(index, this.translationX);
            } else if (index == styleable.ConstraintSet_android_translationY) {
                this.translationY = typedArray.getFloat(index, this.translationY);
            } else if (index == styleable.ConstraintSet_android_translationZ) {
                this.translationZ = typedArray.getFloat(index, this.translationZ);
            }
        }

        typedArray.recycle();
    }

    public Constraints$LayoutParams(Constraints$LayoutParams layoutParams) {
        super(layoutParams);
        this.applyElevation = false;
        this.elevation = 0.0F;
        this.rotation = 0.0F;
        this.rotationX = 0.0F;
        this.rotationY = 0.0F;
        this.scaleX = 1.0F;
        this.scaleY = 1.0F;
        this.transformPivotX = 0.0F;
        this.transformPivotY = 0.0F;
        this.translationX = 0.0F;
        this.translationY = 0.0F;
        this.translationZ = 0.0F;
    }
}
