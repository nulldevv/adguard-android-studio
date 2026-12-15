package androidx.preference.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import androidx.preference.R.styleable;

public class PreferenceImageView extends ImageView {
    private int mMaxHeight;
    private int mMaxWidth = Integer.MAX_VALUE;

    public PreferenceImageView(Context context) {
        this(context, null);
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.mMaxHeight = Integer.MAX_VALUE;
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.PreferenceImageView, number, 0);
        this.setMaxWidth(typedArray.getDimensionPixelSize(styleable.PreferenceImageView_maxWidth, Integer.MAX_VALUE));
        this.setMaxHeight(typedArray.getDimensionPixelSize(styleable.PreferenceImageView_maxHeight, Integer.MAX_VALUE));
        typedArray.recycle();
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public void onMeasure(int number, int number2) {
        int number3;
        label35: {
            int mode = MeasureSpec.getMode(number);
            if (mode != Integer.MIN_VALUE) {
                number3 = number;
                if (mode != 0) {
                    break label35;
                }
            }

            int size = MeasureSpec.getSize(number);
            int maxWidth = this.getMaxWidth();
            number3 = number;
            label31:
            if (maxWidth != Integer.MAX_VALUE) {
                if (maxWidth >= size) {
                    number3 = number;
                    if (mode != 0) {
                        break label31;
                    }
                }

                number3 = MeasureSpec.makeMeasureSpec(maxWidth, Integer.MIN_VALUE);
            }
        }

        label25: {
            int mode2 = MeasureSpec.getMode(number2);
            if (mode2 != Integer.MIN_VALUE) {
                number = number2;
                if (mode2 != 0) {
                    break label25;
                }
            }

            int size2 = MeasureSpec.getSize(number2);
            int maxHeight = this.getMaxHeight();
            number = number2;
            label21:
            if (maxHeight != Integer.MAX_VALUE) {
                if (maxHeight >= size2) {
                    number = number2;
                    if (mode2 != 0) {
                        break label21;
                    }
                }

                number = MeasureSpec.makeMeasureSpec(maxHeight, Integer.MIN_VALUE);
            }
        }

        super.onMeasure(number3, number);
    }

    public void setMaxHeight(int mMaxHeight) {
        this.mMaxHeight = mMaxHeight;
        super.setMaxHeight(mMaxHeight);
    }

    public void setMaxWidth(int mMaxWidth) {
        this.mMaxWidth = mMaxWidth;
        super.setMaxWidth(mMaxWidth);
    }
}
