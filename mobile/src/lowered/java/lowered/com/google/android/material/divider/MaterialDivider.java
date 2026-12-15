package lowered.com.google.android.material.divider;

/** MaterialDivider.java (com.google.android.material.divider.MaterialDivider) */
public final class MaterialDivider {
    public static int DEF_STYLE_RES;
    public int color;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object dividerDrawable;
    public int insetEnd;
    public int insetStart;
    public int thickness;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_MaterialDivider;
        api.com.google.android.material.divider.MaterialDivider.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.divider.MaterialDivider) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialDividerStyle;
        ((api.com.google.android.material.divider.MaterialDivider) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        i4 = api.com.google.android.material.divider.MaterialDivider.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
        ((api.com.google.android.material.divider.MaterialDivider) self).dividerDrawable = o0;
        o2 = api.com.google.android.material.R$styleable.MaterialDivider;
        i6 = 0;
        o6 = null;
        o5 = new int[i6];
        o0 = arg1;
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerThickness;
        o0 = ((api.android.view.View) self).getResources();
        i1 = api.com.google.android.material.R$dimen.material_divider_thickness;
        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i0);
        ((api.com.google.android.material.divider.MaterialDivider) self).thickness = arg3;
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerInsetStart;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(arg3, i6);
        ((api.com.google.android.material.divider.MaterialDivider) self).insetStart = arg3;
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerInsetEnd;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(arg3, i6);
        ((api.com.google.android.material.divider.MaterialDivider) self).insetEnd = arg3;
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerColor;
        arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
        iA1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
        ((api.com.google.android.material.divider.MaterialDivider) self).setDividerColor(iA1);
        ((api.android.content.res.TypedArray) arg2).recycle();
        return;
    }

    /** getDividerColor()I */
    public static int getDividerColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDivider) self).color;
        return i0;
    }

    /** getDividerInsetEnd()I */
    public static int getDividerInsetEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDivider) self).insetEnd;
        return i0;
    }

    /** getDividerInsetStart()I */
    public static int getDividerInsetStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDivider) self).insetStart;
        return i0;
    }

    /** getDividerThickness()I */
    public static int getDividerThickness(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDivider) self).thickness;
        return i0;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.divider.MaterialDivider) self).insetEnd;
                    block = 6; continue;
                case 5:
                    i0 = ((api.com.google.android.material.divider.MaterialDivider) self).insetStart;
                case 6:
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.com.google.android.material.divider.MaterialDivider) self).insetStart;
                case 8:
                    i2 = i2 - i3;
                    block = 10; continue;
                case 9:
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.com.google.android.material.divider.MaterialDivider) self).insetEnd;
                    block = 8; continue;
                case 10:
                    o3 = ((api.com.google.android.material.divider.MaterialDivider) self).dividerDrawable;
                    i4 = ((api.android.view.View) self).getBottom();
                    i5 = ((api.android.view.View) self).getTop();
                    i4 = i4 - i5;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(i0, i1, i2, i4);
                    o0 = ((api.com.google.android.material.divider.MaterialDivider) self).dividerDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    i0 = -2147483648;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    if (arg1 != 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.divider.MaterialDivider) self).thickness;
                    if (arg1 <= 0) { block = 5; continue; }
                case 3:
                    if (arg2 == arg1) { block = 5; continue; }
                case 4:
                    arg2 = arg1;
                case 5:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** setDividerColor(I)V */
    public static void setDividerColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.divider.MaterialDivider) self).color;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.divider.MaterialDivider) self).color = arg1;
                    o0 = ((api.com.google.android.material.divider.MaterialDivider) self).dividerDrawable;
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(oA1);
                    ((api.android.view.View) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setDividerColorResource(I)V */
    public static void setDividerColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        arg1 = api.androidx.core.content.ContextCompat.getColor(o0, arg1);
        ((api.com.google.android.material.divider.MaterialDivider) self).setDividerColor(arg1);
        return;
    }

    /** setDividerInsetEnd(I)V */
    public static void setDividerInsetEnd(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDivider) self).insetEnd = arg1;
        return;
    }

    /** setDividerInsetEndResource(I)V */
    public static void setDividerInsetEndResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        ((api.com.google.android.material.divider.MaterialDivider) self).setDividerInsetEnd(arg1);
        return;
    }

    /** setDividerInsetStart(I)V */
    public static void setDividerInsetStart(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDivider) self).insetStart = arg1;
        return;
    }

    /** setDividerInsetStartResource(I)V */
    public static void setDividerInsetStartResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        ((api.com.google.android.material.divider.MaterialDivider) self).setDividerInsetStart(arg1);
        return;
    }

    /** setDividerThickness(I)V */
    public static void setDividerThickness(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.divider.MaterialDivider) self).thickness;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.divider.MaterialDivider) self).thickness = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setDividerThicknessResource(I)V */
    public static void setDividerThicknessResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.divider.MaterialDivider) self).setDividerThickness(arg1);
        return;
    }
}
