package lowered.com.google.android.material.divider;

/** MaterialDividerItemDecoration.java (com.google.android.material.divider.MaterialDividerItemDecoration) */
public final class MaterialDividerItemDecoration {
    public static final int DEF_STYLE_RES = 0;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    public int color;
    /** Landroid/graphics/drawable/Drawable; */
    public Object dividerDrawable;
    public int insetEnd;
    public int insetStart;
    public boolean lastItemDecorated;
    public int orientation;
    /** Landroid/graphics/Rect; */
    public Object tempRect;
    public int thickness;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_MaterialDivider;
        api.com.google.android.material.divider.MaterialDividerItemDecoration.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).$init(arg1, o0, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialDividerStyle;
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).$init(arg1, arg2, i0, arg3);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).tempRect = o0;
        o3 = api.com.google.android.material.R$styleable.MaterialDivider;
        i5 = api.com.google.android.material.divider.MaterialDividerItemDecoration.DEF_STYLE_RES;
        i0 = 0;
        o0 = null;
        o6 = new int[i0];
        o1 = arg1;
        o2 = arg2;
        i4 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerColor;
        oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
        arg3 = ((api.android.content.res.ColorStateList) oA3).getDefaultColor();
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).color = arg3;
        arg3 = api.com.google.android.material.R$styleable.MaterialDivider_dividerThickness;
        arg1 = ((api.android.content.Context) arg1).getResources();
        i1 = api.com.google.android.material.R$dimen.material_divider_thickness;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i1);
        iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, iA1);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness = iA1;
        iA1 = api.com.google.android.material.R$styleable.MaterialDivider_dividerInsetStart;
        iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(iA1, i0);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart = iA1;
        iA1 = api.com.google.android.material.R$styleable.MaterialDivider_dividerInsetEnd;
        iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(iA1, i0);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd = iA1;
        iA1 = api.com.google.android.material.R$styleable.MaterialDivider_lastItemDecorated;
        arg3 = 1;
        iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, arg3);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).lastItemDecorated = iA1;
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg1 = api.android.graphics.drawable.ShapeDrawable.$allocate();
        ((api.android.graphics.drawable.ShapeDrawable) arg1).$init();
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable = arg1;
        iA1 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).color;
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setDividerColor(iA1);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setOrientation(arg4);
        return;
    }

    /** drawForHorizontalOrientation(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void drawForHorizontalOrientation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getClipToPadding();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getPaddingTop();
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i3 = ((api.android.view.View) arg2).getPaddingBottom();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) arg2).getPaddingLeft();
                    i4 = ((api.android.view.View) arg2).getWidth();
                    i5 = ((api.android.view.View) arg2).getPaddingRight();
                    i4 = i4 - i5;
                    ((api.android.graphics.Canvas) arg1).clipRect(i3, i0, i4, i2);
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i0 = i1;
                case 3:
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart;
                    i0 = i0 + i3;
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd;
                    i2 = i2 - i3;
                    i3 = ((api.android.view.ViewGroup) arg2).getChildCount();
                case 4:
                    if (i1 >= i3) { block = 8; continue; }
                case 5:
                    o4 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    i5 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).shouldDrawDivider(arg2, o4);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o6 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).tempRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).getDecoratedBoundsWithMargins(o4, o6);
                    o5 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).tempRect;
                    i5 = ((api.android.graphics.Rect) o5).right;
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o4).getTranslationX());
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = i5 + i4;
                    i4 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness;
                    i4 = i5 - i4;
                    o6 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable;
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i4, i0, i5, i2);
                    o4 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable;
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** drawForVerticalOrientation(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void drawForVerticalOrientation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getClipToPadding();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getPaddingLeft();
                    i2 = ((api.android.view.View) arg2).getWidth();
                    i3 = ((api.android.view.View) arg2).getPaddingRight();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) arg2).getPaddingTop();
                    i4 = ((api.android.view.View) arg2).getHeight();
                    i5 = ((api.android.view.View) arg2).getPaddingBottom();
                    i4 = i4 - i5;
                    ((api.android.graphics.Canvas) arg1).clipRect(i0, i3, i2, i4);
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.view.View) arg2).getWidth();
                    i0 = i1;
                case 3:
                    i3 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg2);
                    i4 = 1;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = i1;
                case 6:
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd;
                    block = 9; continue;
                case 8:
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart;
                case 9:
                    i0 = i0 + i3;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart;
                    block = 12; continue;
                case 11:
                    i3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd;
                case 12:
                    i2 = i2 - i3;
                    i3 = ((api.android.view.ViewGroup) arg2).getChildCount();
                case 13:
                    if (i1 >= i3) { block = 17; continue; }
                case 14:
                    o4 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    i5 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).shouldDrawDivider(arg2, o4);
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o6 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).tempRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).getDecoratedBoundsWithMargins(o4, o6);
                    o5 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).tempRect;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o4).getTranslationY());
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = i5 + i4;
                    i4 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness;
                    i4 = i5 - i4;
                    o6 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable;
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i0, i4, i2, i5);
                    o4 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable;
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                case 16:
                    i1 = i1 + 1;
                    block = 13; continue;
                case 17:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** shouldDrawDivider(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z */
    public static int shouldDrawDivider(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getChildAdapterPosition(arg2);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getAdapter();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).getItemCount();
                    i2 = i2 - i1;
                    if (iA2 != i2) { block = 3; continue; }
                case 2:
                    i2 = i1;
                    block = 4; continue;
                case 3:
                    i2 = i0;
                case 4:
                    i3 = -1;
                    if (iA2 == i3) { block = 9; continue; }
                case 5:
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    i2 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).lastItemDecorated;
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).shouldDrawDivider(iA2, arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** getDividerColor()I */
    public static int getDividerColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).color;
        return i0;
    }

    /** getDividerInsetEnd()I */
    public static int getDividerInsetEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd;
        return i0;
    }

    /** getDividerInsetStart()I */
    public static int getDividerInsetStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart;
        return i0;
    }

    /** getDividerThickness()I */
    public static int getDividerThickness(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness;
        return i0;
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = 0;
                    arg4 = null;
                    ((api.android.graphics.Rect) arg1).set(iA4, iA4, iA4, iA4);
                    iA2 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).shouldDrawDivider(arg3, arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    iA2 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).orientation;
                    iA3 = 1;
                    if (iA2 != iA3) { block = 3; continue; }
                case 2:
                    iA2 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness;
                    ((api.android.graphics.Rect) arg1).bottom = iA2;
                    block = 4; continue;
                case 3:
                    iA2 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness;
                    ((api.android.graphics.Rect) arg1).right = iA2;
                case 4:
                    return;
            }
        }
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).orientation;
        return i0;
    }

    /** isLastItemDecorated()Z */
    public static int isLastItemDecorated(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).lastItemDecorated;
        return i0;
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA3 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).orientation;
                    i0 = 1;
                    if (iA3 != i0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).drawForVerticalOrientation(arg1, arg2);
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).drawForHorizontalOrientation(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** setDividerColor(I)V */
    public static void setDividerColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).color = arg1;
        o0 = ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable;
        o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).dividerDrawable = o0;
        api.androidx.core.graphics.drawable.DrawableCompat.setTint(o0, arg1);
        return;
    }

    /** setDividerColorResource(Landroid/content/Context;I)V */
    public static void setDividerColorResource(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.core.content.ContextCompat.getColor(arg1, arg2);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setDividerColor(iA1);
        return;
    }

    /** setDividerInsetEnd(I)V */
    public static void setDividerInsetEnd(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetEnd = arg1;
        return;
    }

    /** setDividerInsetEndResource(Landroid/content/Context;I)V */
    public static void setDividerInsetEndResource(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(arg2);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setDividerInsetEnd(iA1);
        return;
    }

    /** setDividerInsetStart(I)V */
    public static void setDividerInsetStart(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).insetStart = arg1;
        return;
    }

    /** setDividerInsetStartResource(Landroid/content/Context;I)V */
    public static void setDividerInsetStartResource(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(arg2);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setDividerInsetStart(iA1);
        return;
    }

    /** setDividerThickness(I)V */
    public static void setDividerThickness(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).thickness = arg1;
        return;
    }

    /** setDividerThicknessResource(Landroid/content/Context;I)V */
    public static void setDividerThicknessResource(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg2);
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).setDividerThickness(iA1);
        return;
    }

    /** setLastItemDecorated(Z)V */
    public static void setLastItemDecorated(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).lastItemDecorated = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid orientation: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ". It should be either HORIZONTAL or VERTICAL";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    ((api.com.google.android.material.divider.MaterialDividerItemDecoration) self).orientation = arg1;
                    return;
            }
        }
    }

    /** shouldDrawDivider(ILandroidx/recyclerview/widget/RecyclerView$Adapter;)Z */
    public static int shouldDrawDivider$2(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = 1;
        return arg1;
    }
}
