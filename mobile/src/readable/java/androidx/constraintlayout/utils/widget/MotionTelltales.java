package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R.styleable;

public class MotionTelltales extends MockView {
    private static final String TAG = "MotionTelltales";
    Matrix mInvertMatrix;
    MotionLayout mMotionLayout;
    private Paint mPaintTelltales = new Paint();
    int mTailColor;
    float mTailScale;
    int mVelocityMode;
    float[] velocity = new float[2];

    public MotionTelltales(Context context) {
        super(context);
        this.mInvertMatrix = new Matrix();
        this.mVelocityMode = 0;
        this.mTailColor = -65281;
        this.mTailScale = 0.25F;
        this.init(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInvertMatrix = new Matrix();
        this.mVelocityMode = 0;
        this.mTailColor = -65281;
        this.mTailScale = 0.25F;
        this.init(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mInvertMatrix = new Matrix();
        this.mVelocityMode = 0;
        this.mTailColor = -65281;
        this.mTailScale = 0.25F;
        this.init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.MotionTelltales);
            int indexCount = typedArray.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = typedArray.getIndex(index);
                if (index2 == styleable.MotionTelltales_telltales_tailColor) {
                    this.mTailColor = typedArray.getColor(index2, this.mTailColor);
                } else if (index2 == styleable.MotionTelltales_telltales_velocityMode) {
                    this.mVelocityMode = typedArray.getInt(index2, this.mVelocityMode);
                } else if (index2 == styleable.MotionTelltales_telltales_tailScale) {
                    this.mTailScale = typedArray.getFloat(index2, this.mTailScale);
                }
            }

            typedArray.recycle();
        }

        this.mPaintTelltales.setColor(this.mTailColor);
        this.mPaintTelltales.setStrokeWidth(5.0F);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.getMatrix().invert(this.mInvertMatrix);
        if (this.mMotionLayout == null) {
            ViewParent parent = this.getParent();
            if (parent instanceof MotionLayout) {
                this.mMotionLayout = (MotionLayout)parent;
            }
        } else {
            int width = this.getWidth();
            int height = this.getHeight();
            float[] values = new float[]{0.1F, 0.25F, 0.5F, 0.75F, 0.9F};

            for (int index = 0; index < 5; index++) {
                float amount = values[index];

                for (int index2 = 0; index2 < 5; index2++) {
                    float amount2 = values[index2];
                    this.mMotionLayout.getViewVelocity(this, amount2, amount, this.velocity, this.mVelocityMode);
                    this.mInvertMatrix.mapVectors(this.velocity);
                    float amount3 = width * amount2;
                    float amount4 = height * amount;
                    float[] velocity = this.velocity;
                    amount2 = velocity[0];
                    float mTailScale = this.mTailScale;
                    float amount5 = velocity[1];
                    this.mInvertMatrix.mapVectors(velocity);
                    canvas.drawLine(amount3, amount4, amount3 - amount2 * mTailScale, amount4 - amount5 * mTailScale, this.mPaintTelltales);
                }
            }
        }
    }

    public void onLayout(boolean flag, int number, int number2, int number3, int number4) {
        super.onLayout(flag, number, number2, number3, number4);
        this.postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        super.mText = charSequence.toString();
        this.requestLayout();
    }
}
