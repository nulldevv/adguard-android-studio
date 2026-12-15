package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R.styleable;

public class MockView extends View {
    private int mDiagonalsColor;
    private boolean mDrawDiagonals;
    private boolean mDrawLabel;
    private int mMargin;
    private Paint mPaintDiagonals = new Paint();
    private Paint mPaintText = new Paint();
    private Paint mPaintTextBackground = new Paint();
    protected String mText;
    private int mTextBackgroundColor;
    private Rect mTextBounds;
    private int mTextColor;

    public MockView(Context context) {
        super(context);
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        this.init(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        this.init(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        this.init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.MockView);
            int indexCount = typedArray.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = typedArray.getIndex(index);
                if (index2 == styleable.MockView_mock_label) {
                    this.mText = typedArray.getString(index2);
                } else if (index2 == styleable.MockView_mock_showDiagonals) {
                    this.mDrawDiagonals = typedArray.getBoolean(index2, this.mDrawDiagonals);
                } else if (index2 == styleable.MockView_mock_diagonalsColor) {
                    this.mDiagonalsColor = typedArray.getColor(index2, this.mDiagonalsColor);
                } else if (index2 == styleable.MockView_mock_labelBackgroundColor) {
                    this.mTextBackgroundColor = typedArray.getColor(index2, this.mTextBackgroundColor);
                } else if (index2 == styleable.MockView_mock_labelColor) {
                    this.mTextColor = typedArray.getColor(index2, this.mTextColor);
                } else if (index2 == styleable.MockView_mock_showLabel) {
                    this.mDrawLabel = typedArray.getBoolean(index2, this.mDrawLabel);
                }
            }

            typedArray.recycle();
        }

        if (this.mText == null) {
            try {
                this.mText = context.getResources().getResourceEntryName(this.getId());
            } catch (Exception error) {
            }
        }

        this.mPaintDiagonals.setColor(this.mDiagonalsColor);
        this.mPaintDiagonals.setAntiAlias(true);
        this.mPaintText.setColor(this.mTextColor);
        this.mPaintText.setAntiAlias(true);
        this.mPaintTextBackground.setColor(this.mTextBackgroundColor);
        this.mMargin = Math.round(this.mMargin * (this.getResources().getDisplayMetrics().xdpi / 160.0F));
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = this.getWidth();
        int height = this.getHeight();
        int mMargin = width;
        int number = height;
        if (this.mDrawDiagonals) {
            mMargin = width - 1;
            number = height - 1;
            float amount = mMargin;
            float amount2 = number;
            canvas.drawLine(0.0F, 0.0F, amount, amount2, this.mPaintDiagonals);
            canvas.drawLine(0.0F, amount2, amount, 0.0F, this.mPaintDiagonals);
            canvas.drawLine(0.0F, 0.0F, amount, 0.0F, this.mPaintDiagonals);
            canvas.drawLine(amount, 0.0F, amount, amount2, this.mPaintDiagonals);
            canvas.drawLine(amount, amount2, 0.0F, amount2, this.mPaintDiagonals);
            canvas.drawLine(0.0F, amount2, 0.0F, 0.0F, this.mPaintDiagonals);
        }

        String mText = this.mText;
        if (mText != null && this.mDrawLabel) {
            this.mPaintText.getTextBounds(mText, 0, mText.length(), this.mTextBounds);
            float amount3 = (mMargin - this.mTextBounds.width()) / 2.0F;
            float amount4 = (number - this.mTextBounds.height()) / 2.0F + this.mTextBounds.height();
            this.mTextBounds.offset((int)amount3, (int)amount4);
            Rect mTextBounds = this.mTextBounds;
            number = mTextBounds.left;
            mMargin = this.mMargin;
            mTextBounds.set(number - mMargin, mTextBounds.top - mMargin, mTextBounds.right + mMargin, mTextBounds.bottom + mMargin);
            canvas.drawRect(this.mTextBounds, this.mPaintTextBackground);
            canvas.drawText(this.mText, amount3, amount4, this.mPaintText);
        }
    }
}
