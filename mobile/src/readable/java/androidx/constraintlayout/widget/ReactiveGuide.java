package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.R.styleable;
import androidx.constraintlayout.widget.SharedValues$SharedValuesListener;

public class ReactiveGuide extends View implements SharedValues$SharedValuesListener {
    private boolean mAnimateChange;
    private boolean mApplyToAllConstraintSets;
    private int mApplyToConstraintSetId;
    private int mAttributeId = -1;

    public ReactiveGuide(Context context) {
        super(context);
        this.mAnimateChange = false;
        this.mApplyToConstraintSetId = 0;
        this.mApplyToAllConstraintSets = true;
        super.setVisibility(8);
        this.init(null);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAnimateChange = false;
        this.mApplyToConstraintSetId = 0;
        this.mApplyToAllConstraintSets = true;
        super.setVisibility(8);
        this.init(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mAnimateChange = false;
        this.mApplyToConstraintSetId = 0;
        this.mApplyToAllConstraintSets = true;
        super.setVisibility(8);
        this.init(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number);
        this.mAnimateChange = false;
        this.mApplyToConstraintSetId = 0;
        this.mApplyToAllConstraintSets = true;
        super.setVisibility(8);
        this.init(attributeSet);
    }

    private void changeValue(int number, int number2, MotionLayout motionLayout, int number3) {
        ConstraintSet constraintSet = motionLayout.getConstraintSet(number3);
        constraintSet.setGuidelineEnd(number2, number);
        motionLayout.updateState(number3, constraintSet);
    }

    private void init(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_ReactiveGuide);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
                    this.mAttributeId = context.getResourceId(index2, this.mAttributeId);
                } else if (index2 == styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
                    this.mAnimateChange = context.getBoolean(index2, this.mAnimateChange);
                } else if (index2 == styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet) {
                    this.mApplyToConstraintSetId = context.getResourceId(index2, this.mApplyToConstraintSetId);
                } else if (index2 == styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets) {
                    this.mApplyToAllConstraintSets = context.getBoolean(index2, this.mApplyToAllConstraintSets);
                }
            }

            context.recycle();
        }

        if (this.mAttributeId != -1) {
            ConstraintLayout.getSharedValues().addListener(this.mAttributeId, this);
        }
    }

    public void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.mApplyToConstraintSetId;
    }

    public int getAttributeId() {
        return this.mAttributeId;
    }

    public boolean isAnimatingChange() {
        return this.mAnimateChange;
    }

    public void onMeasure(int number, int number2) {
        this.setMeasuredDimension(0, 0);
    }

    public void onNewValue(int currentState, int number, int mApplyToConstraintSetId) {
        this.setGuidelineBegin(number);
        int id = this.getId();
        if (id > 0) {
            if (this.getParent() instanceof MotionLayout) {
                MotionLayout motionLayout = (MotionLayout)this.getParent();
                currentState = motionLayout.getCurrentState();
                mApplyToConstraintSetId = this.mApplyToConstraintSetId;
                if (mApplyToConstraintSetId != 0) {
                    currentState = mApplyToConstraintSetId;
                }

                boolean mAnimateChange = this.mAnimateChange;
                int number2 = 0;
                mApplyToConstraintSetId = 0;
                if (mAnimateChange) {
                    if (this.mApplyToAllConstraintSets) {
                        for (int[] constraintSetIds = motionLayout.getConstraintSetIds(); mApplyToConstraintSetId < constraintSetIds.length; mApplyToConstraintSetId++) {
                            number2 = constraintSetIds[mApplyToConstraintSetId];
                            if (number2 != currentState) {
                                this.changeValue(number, id, motionLayout, number2);
                            }
                        }
                    }

                    ConstraintSet constraintSet = motionLayout.cloneConstraintSet(currentState);
                    constraintSet.setGuidelineEnd(id, number);
                    motionLayout.updateStateAnimate(currentState, constraintSet, 1000);
                } else if (this.mApplyToAllConstraintSets) {
                    int[] constraintSetIds2 = motionLayout.getConstraintSetIds();

                    for (int index = number2; index < constraintSetIds2.length; index++) {
                        this.changeValue(number, id, motionLayout, constraintSetIds2[index]);
                    }
                } else {
                    this.changeValue(number, id, motionLayout, currentState);
                }
            }
        }
    }

    public void setAnimateChange(boolean mAnimateChange) {
        this.mAnimateChange = mAnimateChange;
    }

    public void setApplyToConstraintSetId(int mApplyToConstraintSetId) {
        this.mApplyToConstraintSetId = mApplyToConstraintSetId;
    }

    public void setAttributeId(int mAttributeId) {
        SharedValues sharedValues = ConstraintLayout.getSharedValues();
        int mAttributeId2 = this.mAttributeId;
        if (mAttributeId2 != -1) {
            sharedValues.removeListener(mAttributeId2, this);
        }

        this.mAttributeId = mAttributeId;
        if (mAttributeId != -1) {
            sharedValues.addListener(mAttributeId, this);
        }
    }

    public void setGuidelineBegin(int number) {
        ConstraintLayout$LayoutParams layoutParams = (ConstraintLayout$LayoutParams)this.getLayoutParams();
        layoutParams.guideBegin = number;
        this.setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int number) {
        ConstraintLayout$LayoutParams layoutParams = (ConstraintLayout$LayoutParams)this.getLayoutParams();
        layoutParams.guideEnd = number;
        this.setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float amount) {
        ConstraintLayout$LayoutParams layoutParams = (ConstraintLayout$LayoutParams)this.getLayoutParams();
        layoutParams.guidePercent = amount;
        this.setLayoutParams(layoutParams);
    }

    public void setVisibility(int number) {
    }
}
