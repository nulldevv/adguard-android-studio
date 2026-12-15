package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R.styleable;

/** ConstraintSet.java */
public class ConstraintSet$Transform {
    private static final int ELEVATION = 11;
    private static final int ROTATION = 1;
    private static final int ROTATION_X = 2;
    private static final int ROTATION_Y = 3;
    private static final int SCALE_X = 4;
    private static final int SCALE_Y = 5;
    private static final int TRANSFORM_PIVOT_TARGET = 12;
    private static final int TRANSFORM_PIVOT_X = 6;
    private static final int TRANSFORM_PIVOT_Y = 7;
    private static final int TRANSLATION_X = 8;
    private static final int TRANSLATION_Y = 9;
    private static final int TRANSLATION_Z = 10;
    private static SparseIntArray mapToConstant;
    public boolean applyElevation;
    public float elevation;
    public boolean mApply = false;
    public float rotation = 0.0F;
    public float rotationX = 0.0F;
    public float rotationY = 0.0F;
    public float scaleX = 1.0F;
    public float scaleY = 1.0F;
    public int transformPivotTarget;
    public float transformPivotX = Float.NaN;
    public float transformPivotY = Float.NaN;
    public float translationX;
    public float translationY;
    public float translationZ;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mapToConstant = sparseIntArray;
        sparseIntArray.append(styleable.Transform_android_rotation, 1);
        mapToConstant.append(styleable.Transform_android_rotationX, 2);
        mapToConstant.append(styleable.Transform_android_rotationY, 3);
        mapToConstant.append(styleable.Transform_android_scaleX, 4);
        mapToConstant.append(styleable.Transform_android_scaleY, 5);
        mapToConstant.append(styleable.Transform_android_transformPivotX, 6);
        mapToConstant.append(styleable.Transform_android_transformPivotY, 7);
        mapToConstant.append(styleable.Transform_android_translationX, 8);
        mapToConstant.append(styleable.Transform_android_translationY, 9);
        mapToConstant.append(styleable.Transform_android_translationZ, 10);
        mapToConstant.append(styleable.Transform_android_elevation, 11);
        mapToConstant.append(styleable.Transform_transformPivotTarget, 12);
    }

    public ConstraintSet$Transform() {
        this.transformPivotTarget = -1;
        this.translationX = 0.0F;
        this.translationY = 0.0F;
        this.translationZ = 0.0F;
        this.applyElevation = false;
        this.elevation = 0.0F;
    }

    public void copyFrom(ConstraintSet$Transform transform) {
        this.mApply = transform.mApply;
        this.rotation = transform.rotation;
        this.rotationX = transform.rotationX;
        this.rotationY = transform.rotationY;
        this.scaleX = transform.scaleX;
        this.scaleY = transform.scaleY;
        this.transformPivotX = transform.transformPivotX;
        this.transformPivotY = transform.transformPivotY;
        this.transformPivotTarget = transform.transformPivotTarget;
        this.translationX = transform.translationX;
        this.translationY = transform.translationY;
        this.translationZ = transform.translationZ;
        this.applyElevation = transform.applyElevation;
        this.elevation = transform.elevation;
    }

    public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.Transform);
        this.mApply = true;
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            switch (mapToConstant.get(index2)) {
                case 1:
                    this.rotation = typedArray.getFloat(index2, this.rotation);
                    break;
                case 2:
                    this.rotationX = typedArray.getFloat(index2, this.rotationX);
                    break;
                case 3:
                    this.rotationY = typedArray.getFloat(index2, this.rotationY);
                    break;
                case 4:
                    this.scaleX = typedArray.getFloat(index2, this.scaleX);
                    break;
                case 5:
                    this.scaleY = typedArray.getFloat(index2, this.scaleY);
                    break;
                case 6:
                    this.transformPivotX = typedArray.getDimension(index2, this.transformPivotX);
                    break;
                case 7:
                    this.transformPivotY = typedArray.getDimension(index2, this.transformPivotY);
                    break;
                case 8:
                    this.translationX = typedArray.getDimension(index2, this.translationX);
                    break;
                case 9:
                    this.translationY = typedArray.getDimension(index2, this.translationY);
                    break;
                case 10:
                    this.translationZ = typedArray.getDimension(index2, this.translationZ);
                    break;
                case 11:
                    this.applyElevation = true;
                    this.elevation = typedArray.getDimension(index2, this.elevation);
                    break;
                case 12:
                    this.transformPivotTarget = ConstraintSet.access$100(typedArray, index2, this.transformPivotTarget);
            }
        }

        typedArray.recycle();
    }
}
