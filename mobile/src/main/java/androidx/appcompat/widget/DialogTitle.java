package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.R.styleable;

public class DialogTitle extends AppCompatTextView {
    public DialogTitle(Context context) {
        super(context);
    }

    public DialogTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DialogTitle(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
    }

    public void onMeasure(int number, int number2) {
        super.onMeasure(number, number2);
        Layout layout = this.getLayout();
        if (layout != null) {
            int lineCount = layout.getLineCount();
            if (lineCount > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
                this.setSingleLine(false);
                this.setMaxLines(2);
                TypedArray context = this.getContext().obtainStyledAttributes(null, styleable.TextAppearance, 16842817, 16973892);
                lineCount = context.getDimensionPixelSize(styleable.TextAppearance_android_textSize, 0);
                if (lineCount != 0) {
                    this.setTextSize(0, lineCount);
                }

                context.recycle();
                super.onMeasure(number, number2);
            }
        }
    }
}
