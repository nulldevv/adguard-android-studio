package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.DialogTitle */
public final class DialogTitle {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2, arg3);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).$parent$onMeasure(arg1, arg2);
                    o0 = ((api.android.widget.TextView) self).getLayout();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.text.Layout) o0).getLineCount();
                    if (i1 <= 0) { block = 6; continue; }
                case 2:
                    i1 = i1 + -1;
                    i0 = ((api.android.text.Layout) o0).getEllipsisCount(i1);
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.TextView) self).setSingleLine(i0);
                    i1 = 2;
                    ((api.android.widget.TextView) self).setMaxLines(i1);
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = api.androidx.appcompat.R$styleable.TextAppearance;
                    i3 = 0x1010041;
                    i4 = 0x1030044;
                    i5 = 0;
                    o5 = null;
                    o1 = ((api.android.content.Context) o1).obtainStyledAttributes(o5, o2, i3, i4);
                    i2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i2 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(i2, i0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).setTextSize(i0, Float.intBitsToFloat(i2));
                case 5:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).$parent$onMeasure(arg1, arg2);
                case 6:
                    return;
            }
        }
    }
}
