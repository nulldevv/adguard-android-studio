package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.R.styleable;

public class Layer extends ConstraintHelper {
    private static final String TAG = "Layer";
    private boolean mApplyElevationOnAttach;
    private boolean mApplyVisibilityOnAttach;
    protected float mComputedCenterX;
    protected float mComputedCenterY;
    protected float mComputedMaxX;
    protected float mComputedMaxY;
    protected float mComputedMinX;
    protected float mComputedMinY;
    ConstraintLayout mContainer;
    private float mGroupRotateAngle;
    boolean mNeedBounds;
    private float mRotationCenterX = Float.NaN;
    private float mRotationCenterY = Float.NaN;
    private float mScaleX;
    private float mScaleY;
    private float mShiftX;
    private float mShiftY;
    View[] mViews;

    public Layer(Context context) {
        super(context);
        this.mGroupRotateAngle = Float.NaN;
        this.mScaleX = 1.0F;
        this.mScaleY = 1.0F;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.mShiftX = 0.0F;
        this.mShiftY = 0.0F;
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mGroupRotateAngle = Float.NaN;
        this.mScaleX = 1.0F;
        this.mScaleY = 1.0F;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.mShiftX = 0.0F;
        this.mShiftY = 0.0F;
    }

    public Layer(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mGroupRotateAngle = Float.NaN;
        this.mScaleX = 1.0F;
        this.mScaleY = 1.0F;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.mNeedBounds = true;
        this.mViews = null;
        this.mShiftX = 0.0F;
        this.mShiftY = 0.0F;
    }

    private void reCacheViews() {
        if (this.mContainer != null) {
            int number = super.mCount;
            if (number != 0) {
                View[] mViews = this.mViews;
                if (mViews == null || mViews.length != number) {
                    this.mViews = new View[number];
                }

                for (int index = 0; index < super.mCount; index++) {
                    int number2 = super.mIds[index];
                    this.mViews[index] = this.mContainer.getViewById(number2);
                }
            }
        }
    }

    private void transform() {
        if (this.mContainer != null) {
            if (this.mViews == null) {
                this.reCacheViews();
            }

            this.calcCenters();
            double amount;
            if (Float.isNaN(this.mGroupRotateAngle)) {
                amount = 0.0;
            } else {
                amount = Math.toRadians(this.mGroupRotateAngle);
            }

            float amount2 = (float)Math.sin(amount);
            float amount3 = (float)Math.cos(amount);
            float mScaleX = this.mScaleX;
            float mScaleY = this.mScaleY;
            float amount4 = -mScaleY;

            for (int index = 0; index < super.mCount; index++) {
                View view = this.mViews[index];
                int number = (view.getLeft() + view.getRight()) / 2;
                int number2 = (view.getTop() + view.getBottom()) / 2;
                float amount5 = number - this.mComputedCenterX;
                float amount6 = number2 - this.mComputedCenterY;
                float mShiftX = this.mShiftX;
                float mShiftY = this.mShiftY;
                view.setTranslationX(mScaleX * amount3 * amount5 + amount4 * amount2 * amount6 - amount5 + mShiftX);
                view.setTranslationY(amount5 * (mScaleX * amount2) + mScaleY * amount3 * amount6 - amount6 + mShiftY);
                view.setScaleY(this.mScaleY);
                view.setScaleX(this.mScaleX);
                if (!Float.isNaN(this.mGroupRotateAngle)) {
                    view.setRotation(this.mGroupRotateAngle);
                }
            }
        }
    }

    public void applyLayoutFeaturesInConstraintSet(ConstraintLayout constraintLayout) {
        this.applyLayoutFeatures(constraintLayout);
    }

    public void calcCenters() {
        if (this.mContainer != null) {
            if (this.mNeedBounds || Float.isNaN(this.mComputedCenterX) || Float.isNaN(this.mComputedCenterY)) {
                if (!Float.isNaN(this.mRotationCenterX) && !Float.isNaN(this.mRotationCenterY)) {
                    this.mComputedCenterY = this.mRotationCenterY;
                    this.mComputedCenterX = this.mRotationCenterX;
                } else {
                    View[] views = this.getViews(this.mContainer);
                    int number = 0;
                    int number2 = views[0].getLeft();
                    int number3 = views[0].getTop();
                    int number4 = views[0].getRight();

                    int number5;
                    for (number5 = views[0].getBottom(); number < super.mCount; number++) {
                        View view = views[number];
                        number2 = Math.min(number2, view.getLeft());
                        number3 = Math.min(number3, view.getTop());
                        number4 = Math.max(number4, view.getRight());
                        number5 = Math.max(number5, view.getBottom());
                    }

                    this.mComputedMaxX = number4;
                    this.mComputedMaxY = number5;
                    this.mComputedMinX = number2;
                    this.mComputedMinY = number3;
                    if (Float.isNaN(this.mRotationCenterX)) {
                        this.mComputedCenterX = (number2 + number4) / 2;
                    } else {
                        this.mComputedCenterX = this.mRotationCenterX;
                    }

                    if (Float.isNaN(this.mRotationCenterY)) {
                        this.mComputedCenterY = (number3 + number5) / 2;
                    } else {
                        this.mComputedCenterY = this.mRotationCenterY;
                    }
                }
            }
        }
    }

    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        int number = 0;
        super.mUseViewMeasure = false;
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_Layout);

            for (int indexCount = context.getIndexCount(); number < indexCount; number++) {
                int index = context.getIndex(number);
                if (index == styleable.ConstraintLayout_Layout_android_visibility) {
                    this.mApplyVisibilityOnAttach = true;
                } else if (index == styleable.ConstraintLayout_Layout_android_elevation) {
                    this.mApplyElevationOnAttach = true;
                }
            }

            context.recycle();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mContainer = (ConstraintLayout)this.getParent();
        if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
            int visibility = this.getVisibility();
            float elevation = this.getElevation();

            for (int index = 0; index < super.mCount; index++) {
                int number = super.mIds[index];
                View viewById = this.mContainer.getViewById(number);
                if (viewById != null) {
                    if (this.mApplyVisibilityOnAttach) {
                        viewById.setVisibility(visibility);
                    }

                    if (this.mApplyElevationOnAttach && elevation > 0.0F) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    public void setElevation(float amount) {
        super.setElevation(amount);
        this.applyLayoutFeatures();
    }

    public void setPivotX(float mRotationCenterX) {
        this.mRotationCenterX = mRotationCenterX;
        this.transform();
    }

    public void setPivotY(float mRotationCenterY) {
        this.mRotationCenterY = mRotationCenterY;
        this.transform();
    }

    public void setRotation(float mGroupRotateAngle) {
        this.mGroupRotateAngle = mGroupRotateAngle;
        this.transform();
    }

    public void setScaleX(float mScaleX) {
        this.mScaleX = mScaleX;
        this.transform();
    }

    public void setScaleY(float mScaleY) {
        this.mScaleY = mScaleY;
        this.transform();
    }

    public void setTranslationX(float mShiftX) {
        this.mShiftX = mShiftX;
        this.transform();
    }

    public void setTranslationY(float mShiftY) {
        this.mShiftY = mShiftY;
        this.transform();
    }

    public void setVisibility(int number) {
        super.setVisibility(number);
        this.applyLayoutFeatures();
    }

    public void updatePostLayout(ConstraintLayout constraintLayout) {
        this.reCacheViews();
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout$LayoutParams)this.getLayoutParams()).getConstraintWidget();
        constraintWidget.setWidth(0);
        constraintWidget.setHeight(0);
        this.calcCenters();
        this.layout(
            (int)this.mComputedMinX - this.getPaddingLeft(),
            (int)this.mComputedMinY - this.getPaddingTop(),
            (int)this.mComputedMaxX + this.getPaddingRight(),
            (int)this.mComputedMaxY + this.getPaddingBottom()
        );
        this.transform();
    }

    public void updatePreDraw(ConstraintLayout mContainer) {
        this.mContainer = mContainer;
        float rotation = this.getRotation();
        if (rotation == 0.0F) {
            if (!Float.isNaN(this.mGroupRotateAngle)) {
                this.mGroupRotateAngle = rotation;
            }
        } else {
            this.mGroupRotateAngle = rotation;
        }
    }
}
