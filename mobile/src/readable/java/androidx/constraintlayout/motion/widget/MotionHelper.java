package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R.styleable;
import java.util.HashMap;

public class MotionHelper extends ConstraintHelper implements MotionHelperInterface {
    private float mProgress;
    private boolean mUseOnHide;
    private boolean mUseOnShow = false;
    protected View[] views;

    public MotionHelper(Context context) {
        super(context);
        this.mUseOnHide = false;
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mUseOnHide = false;
        this.init(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mUseOnHide = false;
        this.init(attributeSet);
    }

    public float getProgress() {
        return this.mProgress;
    }

    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.MotionHelper);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.MotionHelper_onShow) {
                    this.mUseOnShow = context.getBoolean(index2, this.mUseOnShow);
                } else if (index2 == styleable.MotionHelper_onHide) {
                    this.mUseOnHide = context.getBoolean(index2, this.mUseOnHide);
                }
            }

            context.recycle();
        }
    }

    public boolean isDecorator() {
        return false;
    }

    public boolean isUseOnHide() {
        return this.mUseOnHide;
    }

    public boolean isUsedOnShow() {
        return this.mUseOnShow;
    }

    public void onFinishedMotionScene(MotionLayout motionLayout) {
    }

    public void onPostDraw(Canvas canvas) {
    }

    public void onPreDraw(Canvas canvas) {
    }

    public void onPreSetup(MotionLayout motionLayout, HashMap hashMap) {
    }

    public void onTransitionChange(MotionLayout motionLayout, int number, int number2, float amount) {
    }

    public void onTransitionCompleted(MotionLayout motionLayout, int number) {
    }

    public void onTransitionStarted(MotionLayout motionLayout, int number, int number2) {
    }

    public void onTransitionTrigger(MotionLayout motionLayout, int number, boolean flag, float amount) {
    }

    public void setProgress(float mProgress) {
        this.mProgress = mProgress;
        int number = super.mCount;
        int number2 = 0;
        byte octet = 0;
        if (number > 0) {
            this.views = this.getViews((ConstraintLayout)this.getParent());

            for (int index = octet; index < super.mCount; index++) {
                this.setProgress(this.views[index], mProgress);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup)this.getParent();

            for (int childCount = viewGroup.getChildCount(); number2 < childCount; number2++) {
                View childAt = viewGroup.getChildAt(number2);
                if (!(childAt instanceof MotionHelper)) {
                    this.setProgress(childAt, mProgress);
                }
            }
        }
    }

    public void setProgress(View view, float amount) {
    }
}
