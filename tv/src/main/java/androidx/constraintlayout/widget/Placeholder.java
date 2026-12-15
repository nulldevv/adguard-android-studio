package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Paint.Align;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.R.styleable;

public class Placeholder extends View {
    private View mContent;
    private int mContentId = -1;
    private int mEmptyVisibility;

    public Placeholder(Context context) {
        super(context);
        this.mContent = null;
        this.mEmptyVisibility = 4;
        this.init(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContent = null;
        this.mEmptyVisibility = 4;
        this.init(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mContent = null;
        this.mEmptyVisibility = 4;
        this.init(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number);
        this.mContent = null;
        this.mEmptyVisibility = 4;
        this.init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        super.setVisibility(this.mEmptyVisibility);
        this.mContentId = -1;
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_placeholder);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_placeholder_content) {
                    this.mContentId = context.getResourceId(index2, this.mContentId);
                } else if (index2 == styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.mEmptyVisibility = context.getInt(index2, this.mEmptyVisibility);
                }
            }

            context.recycle();
        }
    }

    public View getContent() {
        return this.mContent;
    }

    public int getEmptyVisibility() {
        return this.mEmptyVisibility;
    }

    public void onDraw(Canvas canvas) {
        if (this.isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int number = rect.height();
            int number2 = rect.width();
            paint.setTextAlign(Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", number2 / 2.0F - rect.width() / 2.0F - rect.left, number / 2.0F + rect.height() / 2.0F - rect.bottom, paint);
        }
    }

    public void setContentId(int mContentId) {
        if (this.mContentId != mContentId) {
            View mContent = this.mContent;
            if (mContent != null) {
                mContent.setVisibility(0);
                ((ConstraintLayout$LayoutParams)this.mContent.getLayoutParams()).isInPlaceholder = false;
                this.mContent = null;
            }

            this.mContentId = mContentId;
            if (mContentId != -1) {
                mContent = ((View)this.getParent()).findViewById(mContentId);
                if (mContent != null) {
                    mContent.setVisibility(8);
                }
            }
        }
    }

    public void setEmptyVisibility(int mEmptyVisibility) {
        this.mEmptyVisibility = mEmptyVisibility;
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
        if (this.mContent != null) {
            ConstraintLayout$LayoutParams layoutParams = (ConstraintLayout$LayoutParams)this.getLayoutParams();
            ConstraintLayout$LayoutParams layoutParams2 = (ConstraintLayout$LayoutParams)this.mContent.getLayoutParams();
            layoutParams2.widget.setVisibility(0);
            ConstraintWidget$DimensionBehaviour horizontalDimensionBehaviour = layoutParams.widget.getHorizontalDimensionBehaviour();
            ConstraintWidget$DimensionBehaviour dimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
            if (horizontalDimensionBehaviour != dimensionBehaviour) {
                layoutParams.widget.setWidth(layoutParams2.widget.getWidth());
            }

            if (layoutParams.widget.getVerticalDimensionBehaviour() != dimensionBehaviour) {
                layoutParams.widget.setHeight(layoutParams2.widget.getHeight());
            }

            layoutParams2.widget.setVisibility(8);
        }
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (this.mContentId == -1 && !this.isInEditMode()) {
            this.setVisibility(this.mEmptyVisibility);
        }

        View view = constraintLayout.findViewById(this.mContentId);
        this.mContent = view;
        if (view != null) {
            ((ConstraintLayout$LayoutParams)view.getLayoutParams()).isInPlaceholder = true;
            this.mContent.setVisibility(0);
            this.setVisibility(0);
        }
    }
}
