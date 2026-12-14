package lowered.com.google.android.material.textview;

/** com.google.android.material.textview.MaterialTextView */
public final class MaterialTextView {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textview.MaterialTextView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 0x1010084;
        ((api.com.google.android.material.textview.MaterialTextView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2, arg3);
        ((api.com.google.android.material.textview.MaterialTextView) self).initialize(arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, arg4);
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2, arg3);
        ((api.com.google.android.material.textview.MaterialTextView) self).initialize(arg2, arg3, arg4);
        return;
    }

    /** applyLineHeightFromViewAppearance(Landroid/content/res/Resources$Theme;I)V */
    public static void applyLineHeightFromViewAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.R$styleable.MaterialTextAppearance;
                    arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0);
                    oA2 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.R$styleable.MaterialTextAppearance_android_lineHeight;
                    i1 = api.com.google.android.material.R$styleable.MaterialTextAppearance_lineHeight;
                    o0 = new int[] {i0, i1};
                    arg2 = api.com.google.android.material.textview.MaterialTextView.readFirstAvailableDimension(oA2, arg1, o0);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).setLineHeight(arg2);
                case 2:
                    return;
            }
        }
    }

    /** canApplyTextAppearanceLineHeight(Landroid/content/Context;)Z */
    public static int canApplyTextAppearanceLineHeight(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = api.com.google.android.material.R$attr.textAppearanceLineHeightEnabled;
        i1 = 1;
        iA0 = api.com.google.android.material.resources.MaterialAttributes.resolveBoolean(arg1, i0, i1);
        return iA0;
    }

    /** findViewAppearanceResourceId(Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;II)I */
    public static int findViewAppearanceResourceId(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.google.android.material.R$styleable.MaterialTextView;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
        iA1 = api.com.google.android.material.R$styleable.MaterialTextView_android_textAppearance;
        arg3 = -1;
        iA1 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA1, arg3);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return iA1;
    }

    /** initialize(Landroid/util/AttributeSet;II)V */
    public static void initialize$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.textview.MaterialTextView.canApplyTextAppearanceLineHeight(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.android.content.Context) o0).getTheme();
                    i0 = api.com.google.android.material.textview.MaterialTextView.viewAttrsHasLineHeight(o0, o1, arg1, arg2, arg3);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    iA1 = api.com.google.android.material.textview.MaterialTextView.findViewAppearanceResourceId(o1, arg1, arg2, arg3);
                    arg2 = -1;
                    if (iA1 == arg2) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.textview.MaterialTextView) self).applyLineHeightFromViewAppearance(o1, iA1);
                case 4:
                    return;
            }
        }
    }

    /** readFirstAvailableDimension(Landroid/content/Context;Landroid/content/res/TypedArray;[I)I */
    public static int readFirstAvailableDimension(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    i2 = i0;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg3);
                    if (i1 >= i3) { block = 4; continue; }
                case 2:
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    i2 = ((int[]) arg3)[i1];
                    i2 = api.com.google.android.material.resources.MaterialResources.getDimensionPixelSize(arg1, arg2, i2, i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    return i2;
            }
        }
    }

    /** viewAttrsHasLineHeight(Landroid/content/Context;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;II)Z */
    public static int viewAttrsHasLineHeight(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.R$styleable.MaterialTextView;
                    arg2 = ((api.android.content.res.Resources$Theme) arg2).obtainStyledAttributes(arg3, o0, arg4, arg5);
                    iA2 = api.com.google.android.material.R$styleable.MaterialTextView_android_lineHeight;
                    arg4 = api.com.google.android.material.R$styleable.MaterialTextView_lineHeight;
                    arg3 = new int[] {iA2, arg4};
                    iA0 = api.com.google.android.material.textview.MaterialTextView.readFirstAvailableDimension(arg1, arg2, arg3);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    iA1 = -1;
                    if (iA0 == iA1) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** setTextAppearance(Landroid/content/Context;I)V */
    public static void setTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).$parent$setTextAppearance(arg1, arg2);
                    i0 = api.com.google.android.material.textview.MaterialTextView.canApplyTextAppearanceLineHeight(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    ((api.com.google.android.material.textview.MaterialTextView) self).applyLineHeightFromViewAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
