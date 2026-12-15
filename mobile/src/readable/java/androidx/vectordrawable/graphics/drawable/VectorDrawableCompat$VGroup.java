package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.Theme;
import android.graphics.Matrix;
import android.util.AttributeSet;
import androidx.collection.ArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VGroup extends VectorDrawableCompat$VObject {
    int mChangingConfigurations;
    final ArrayList mChildren;
    private String mGroupName;
    final Matrix mLocalMatrix;
    private float mPivotX;
    private float mPivotY;
    float mRotate;
    private float mScaleX;
    private float mScaleY;
    final Matrix mStackedMatrix = new Matrix();
    private int[] mThemeAttrs;
    private float mTranslateX;
    private float mTranslateY;

    public VectorDrawableCompat$VGroup() {
        super(null);
        this.mChildren = new ArrayList();
        this.mRotate = 0.0F;
        this.mPivotX = 0.0F;
        this.mPivotY = 0.0F;
        this.mScaleX = 1.0F;
        this.mScaleY = 1.0F;
        this.mTranslateX = 0.0F;
        this.mTranslateY = 0.0F;
        this.mLocalMatrix = new Matrix();
        this.mGroupName = null;
    }

    public VectorDrawableCompat$VGroup(VectorDrawableCompat$VGroup vGroup, ArrayMap arrayMap) {
        super(null);
        this.mChildren = new ArrayList();
        this.mRotate = 0.0F;
        this.mPivotX = 0.0F;
        this.mPivotY = 0.0F;
        this.mScaleX = 1.0F;
        this.mScaleY = 1.0F;
        this.mTranslateX = 0.0F;
        this.mTranslateY = 0.0F;
        Matrix matrix = new Matrix();
        this.mLocalMatrix = matrix;
        this.mGroupName = null;
        this.mRotate = vGroup.mRotate;
        this.mPivotX = vGroup.mPivotX;
        this.mPivotY = vGroup.mPivotY;
        this.mScaleX = vGroup.mScaleX;
        this.mScaleY = vGroup.mScaleY;
        this.mTranslateX = vGroup.mTranslateX;
        this.mTranslateY = vGroup.mTranslateY;
        this.mThemeAttrs = vGroup.mThemeAttrs;
        String text = vGroup.mGroupName;
        this.mGroupName = text;
        this.mChangingConfigurations = vGroup.mChangingConfigurations;
        if (text != null) {
            arrayMap.put(text, this);
        }

        matrix.set(vGroup.mLocalMatrix);
        ArrayList arrayList = vGroup.mChildren;

        for (int index = 0; index < arrayList.size(); index++) {
            Object value = arrayList.get(index);
            if (value instanceof VectorDrawableCompat$VGroup) {
                value = (VectorDrawableCompat$VGroup)value;
                this.mChildren.add(new VectorDrawableCompat$VGroup((VectorDrawableCompat$VGroup)value, arrayMap));
            } else {
                if (value instanceof VectorDrawableCompat$VFullPath) {
                    value = new VectorDrawableCompat$VFullPath((VectorDrawableCompat$VFullPath)value);
                } else {
                    if (!(value instanceof VectorDrawableCompat$VClipPath)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }

                    value = new VectorDrawableCompat$VClipPath((VectorDrawableCompat$VClipPath)value);
                }

                this.mChildren.add(value);
                String text2 = ((VectorDrawableCompat$VPath)value).mPathName;
                if (text2 != null) {
                    arrayMap.put(text2, value);
                }
            }
        }
    }

    private void updateLocalMatrix() {
        this.mLocalMatrix.reset();
        this.mLocalMatrix.postTranslate(-this.mPivotX, -this.mPivotY);
        this.mLocalMatrix.postScale(this.mScaleX, this.mScaleY);
        this.mLocalMatrix.postRotate(this.mRotate, 0.0F, 0.0F);
        this.mLocalMatrix.postTranslate(this.mTranslateX + this.mPivotX, this.mTranslateY + this.mPivotY);
    }

    private void updateStateFromTypedArray(TypedArray typedArray, XmlPullParser xmlPullParser) {
        this.mThemeAttrs = null;
        this.mRotate = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "rotation", 5, this.mRotate);
        this.mPivotX = typedArray.getFloat(1, this.mPivotX);
        this.mPivotY = typedArray.getFloat(2, this.mPivotY);
        this.mScaleX = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "scaleX", 3, this.mScaleX);
        this.mScaleY = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "scaleY", 4, this.mScaleY);
        this.mTranslateX = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "translateX", 6, this.mTranslateX);
        this.mTranslateY = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "translateY", 7, this.mTranslateY);
        String string = typedArray.getString(0);
        if (string != null) {
            this.mGroupName = string;
        }

        this.updateLocalMatrix();
    }

    public String getGroupName() {
        return this.mGroupName;
    }

    public Matrix getLocalMatrix() {
        return this.mLocalMatrix;
    }

    public float getPivotX() {
        return this.mPivotX;
    }

    public float getPivotY() {
        return this.mPivotY;
    }

    public float getRotation() {
        return this.mRotate;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    public float getTranslateX() {
        return this.mTranslateX;
    }

    public float getTranslateY() {
        return this.mTranslateY;
    }

    public void inflate(Resources resources, AttributeSet attributeSet, Theme theme, XmlPullParser xmlPullParser) {
        TypedArray typedArray = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, AndroidResources.STYLEABLE_VECTOR_DRAWABLE_GROUP);
        this.updateStateFromTypedArray(typedArray, xmlPullParser);
        typedArray.recycle();
    }

    public boolean isStateful() {
        for (int index = 0; index < this.mChildren.size(); index++) {
            if (((VectorDrawableCompat$VObject)this.mChildren.get(index)).isStateful()) {
                return true;
            }
        }

        return false;
    }

    public boolean onStateChanged(int[] indices) {
        int number = 0;

        boolean flag;
        for (flag = false; number < this.mChildren.size(); number++) {
            flag |= ((VectorDrawableCompat$VObject)this.mChildren.get(number)).onStateChanged(indices);
        }

        return flag;
    }

    public void setPivotX(float mPivotX) {
        if (mPivotX != this.mPivotX) {
            this.mPivotX = mPivotX;
            this.updateLocalMatrix();
        }
    }

    public void setPivotY(float mPivotY) {
        if (mPivotY != this.mPivotY) {
            this.mPivotY = mPivotY;
            this.updateLocalMatrix();
        }
    }

    public void setRotation(float mRotate) {
        if (mRotate != this.mRotate) {
            this.mRotate = mRotate;
            this.updateLocalMatrix();
        }
    }

    public void setScaleX(float mScaleX) {
        if (mScaleX != this.mScaleX) {
            this.mScaleX = mScaleX;
            this.updateLocalMatrix();
        }
    }

    public void setScaleY(float mScaleY) {
        if (mScaleY != this.mScaleY) {
            this.mScaleY = mScaleY;
            this.updateLocalMatrix();
        }
    }

    public void setTranslateX(float mTranslateX) {
        if (mTranslateX != this.mTranslateX) {
            this.mTranslateX = mTranslateX;
            this.updateLocalMatrix();
        }
    }

    public void setTranslateY(float mTranslateY) {
        if (mTranslateY != this.mTranslateY) {
            this.mTranslateY = mTranslateY;
            this.updateLocalMatrix();
        }
    }
}
