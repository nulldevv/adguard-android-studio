package lowered.androidx.preference.internal;

/** androidx.preference.internal.PreferenceImageView */
public final class PreferenceImageView {
    public int mMaxHeight;
    public int mMaxWidth;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.internal.PreferenceImageView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.internal.PreferenceImageView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        ((api.android.widget.ImageView) self).$init(arg1, arg2, arg3);
        i0 = 0x7fffffff;
        ((api.androidx.preference.internal.PreferenceImageView) self).mMaxWidth = i0;
        ((api.androidx.preference.internal.PreferenceImageView) self).mMaxHeight = i0;
        o1 = api.androidx.preference.R$styleable.PreferenceImageView;
        i2 = 0;
        o2 = null;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i2);
        iA2 = api.androidx.preference.R$styleable.PreferenceImageView_maxWidth;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i0);
        ((api.androidx.preference.internal.PreferenceImageView) self).setMaxWidth(iA2);
        iA2 = api.androidx.preference.R$styleable.PreferenceImageView_maxHeight;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i0);
        ((api.androidx.preference.internal.PreferenceImageView) self).setMaxHeight(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** getMaxHeight()I */
    public static int getMaxHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.internal.PreferenceImageView) self).mMaxHeight;
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.internal.PreferenceImageView) self).mMaxWidth;
        return i0;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = 0x7fffffff;
                    i2 = -2147483648;
                    if (i0 == i2) { block = 2; continue; }
                case 1:
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i3 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i4 = ((api.androidx.preference.internal.PreferenceImageView) self).getMaxWidth();
                    if (i4 == i1) { block = 6; continue; }
                case 3:
                    if (i4 < i3) { block = 5; continue; }
                case 4:
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i2);
                case 6:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    i3 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i4 = ((api.androidx.preference.internal.PreferenceImageView) self).getMaxHeight();
                    if (i4 == i1) { block = 12; continue; }
                case 9:
                    if (i4 < i3) { block = 11; continue; }
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i2);
                case 12:
                    ((api.android.widget.ImageView) self).$parent$onMeasure(arg1, arg2);
                    return;
            }
        }
    }

    /** setMaxHeight(I)V */
    public static void setMaxHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.internal.PreferenceImageView) self).mMaxHeight = arg1;
        ((api.android.widget.ImageView) self).$parent$setMaxHeight(arg1);
        return;
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.internal.PreferenceImageView) self).mMaxWidth = arg1;
        ((api.android.widget.ImageView) self).$parent$setMaxWidth(arg1);
        return;
    }
}
