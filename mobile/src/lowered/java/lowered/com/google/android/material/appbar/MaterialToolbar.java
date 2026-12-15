package lowered.com.google.android.material.appbar;

/** MaterialToolbar.java (com.google.android.material.appbar.MaterialToolbar) */
public final class MaterialToolbar {
    public static int DEF_STYLE_RES;
    /** [Landroid/widget/ImageView$ScaleType; */
    public static Object[] LOGO_SCALE_TYPE_ARRAY;
    /** Ljava/lang/Boolean; */
    public Object logoAdjustViewBounds;
    /** Landroid/widget/ImageView$ScaleType; */
    public Object logoScaleType;
    /** Ljava/lang/Integer; */
    public Object navigationIconTint;
    public boolean subtitleCentered;
    public boolean titleCentered;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Toolbar;
        api.com.google.android.material.appbar.MaterialToolbar.DEF_STYLE_RES = i0;
        o1 = api.android.widget.ImageView$ScaleType.MATRIX;
        o2 = api.android.widget.ImageView$ScaleType.FIT_XY;
        o3 = api.android.widget.ImageView$ScaleType.FIT_START;
        o4 = api.android.widget.ImageView$ScaleType.FIT_CENTER;
        o5 = api.android.widget.ImageView$ScaleType.FIT_END;
        o6 = api.android.widget.ImageView$ScaleType.CENTER;
        o7 = api.android.widget.ImageView$ScaleType.CENTER_CROP;
        o8 = api.android.widget.ImageView$ScaleType.CENTER_INSIDE;
        o0 = new api.android.widget.ImageView$ScaleType[] {(api.android.widget.ImageView$ScaleType) o1, (api.android.widget.ImageView$ScaleType) o2, (api.android.widget.ImageView$ScaleType) o3, (api.android.widget.ImageView$ScaleType) o4, (api.android.widget.ImageView$ScaleType) o5, (api.android.widget.ImageView$ScaleType) o6, (api.android.widget.ImageView$ScaleType) o7, (api.android.widget.ImageView$ScaleType) o8};
        api.com.google.android.material.appbar.MaterialToolbar.LOGO_SCALE_TYPE_ARRAY = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.appbar.MaterialToolbar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.toolbarStyle;
        ((api.com.google.android.material.appbar.MaterialToolbar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.appbar.MaterialToolbar.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.androidx.appcompat.widget.Toolbar) self).$init(arg1, arg2, arg3);
                    arg1 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.MaterialToolbar;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_navigationIconTint;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    i0 = -1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_navigationIconTint;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getColor(arg3, i0);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).setNavigationIconTint(arg3);
                case 2:
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_titleCentered;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered = arg3;
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_subtitleCentered;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered = arg3;
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_logoScaleType;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i0);
                    if (arg3 < 0) { block = 5; continue; }
                case 3:
                    o0 = api.com.google.android.material.appbar.MaterialToolbar.LOGO_SCALE_TYPE_ARRAY;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg3 >= i1) { block = 5; continue; }
                case 4:
                    oA3 = ((Object[]) o0)[arg3];
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).logoScaleType = oA3;
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_logoAdjustViewBounds;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    arg3 = api.com.google.android.material.R$styleable.MaterialToolbar_logoAdjustViewBounds;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    oA3 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).logoAdjustViewBounds = oA3;
                case 7:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).initBackground(arg1);
                    return;
            }
        }
    }

    /** calculateTitleBoundLimits(Landroid/widget/TextView;Landroid/widget/TextView;)Landroid/util/Pair; */
    public static Object calculateTitleBoundLimits(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    i1 = i0 / 2;
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i0 = i0 - i3;
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i3 >= i4) { block = 12; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    i5 = ((api.android.view.View) o4).getVisibility();
                    i6 = 8;
                    if (i5 == i6) { block = 11; continue; }
                case 3:
                    if (o4 == arg1) { block = 11; continue; }
                case 4:
                    if (o4 == arg2) { block = 11; continue; }
                case 5:
                    i5 = ((api.android.view.View) o4).getRight();
                    if (i5 >= i1) { block = 8; continue; }
                case 6:
                    i5 = ((api.android.view.View) o4).getRight();
                    if (i5 <= i2) { block = 8; continue; }
                case 7:
                    i2 = ((api.android.view.View) o4).getRight();
                case 8:
                    i5 = ((api.android.view.View) o4).getLeft();
                    if (i5 <= i1) { block = 11; continue; }
                case 9:
                    i5 = ((api.android.view.View) o4).getLeft();
                    if (i5 >= i0) { block = 11; continue; }
                case 10:
                    i0 = ((api.android.view.View) o4).getLeft();
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    arg1 = api.android.util.Pair.$allocate();
                    arg2 = api.java.lang.Integer.valueOf(i2);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.android.util.Pair) arg1).$init(arg2, o0);
                    return arg1;
            }
        }
    }

    /** initBackground(Landroid/content/Context;)V */
    public static void initBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getBackground();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.ColorDrawable.class);
                    i0 = ((api.android.graphics.drawable.ColorDrawable) o0).getColor();
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(o0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).initializeElevationOverlay(arg1);
                    iA1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(self));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setElevation(Float.intBitsToFloat(iA1));
                    api.androidx.core.view.ViewCompat.setBackground(self, o1);
                    return;
            }
        }
    }

    /** layoutTitleCenteredHorizontally(Landroid/view/View;Landroid/util/Pair;)V */
    public static void layoutTitleCenteredHorizontally(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    i1 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i0 = i0 / 2;
                    i2 = i1 / 2;
                    i0 = i0 - i2;
                    i1 = i1 + i0;
                    o2 = ((api.android.util.Pair) arg2).first;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = i2 - i0;
                    i3 = 0;
                    o3 = null;
                    i2 = api.java.lang.Math.max(i2, i3);
                    arg2 = ((api.android.util.Pair) arg2).second;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    iA2 = i1 - iA2;
                    iA2 = api.java.lang.Math.max(iA2, i3);
                    iA2 = api.java.lang.Math.max(i2, iA2);
                    if (iA2 <= 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + iA2;
                    i1 = i1 - iA2;
                    iA2 = i1 - i0;
                    i2 = 0x40000000;
                    iA2 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA2, i2);
                    i2 = ((api.android.view.View) arg1).getMeasuredHeightAndState();
                    ((api.android.view.View) arg1).measure(iA2, i2);
                case 2:
                    iA2 = ((api.android.view.View) arg1).getTop();
                    i2 = ((api.android.view.View) arg1).getBottom();
                    ((api.android.view.View) arg1).layout(i0, iA2, i1, i2);
                    return;
            }
        }
    }

    /** maybeCenterTitleViews()V */
    public static void maybeCenterTitleViews(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getTitleTextView(self);
                    o1 = api.com.google.android.material.internal.ToolbarUtils.getSubtitleTextView(self);
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = ((api.com.google.android.material.appbar.MaterialToolbar) self).calculateTitleBoundLimits(o0, o1);
                    i3 = ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered;
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).layoutTitleCenteredHorizontally(o0, o2);
                case 9:
                    i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered;
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).layoutTitleCenteredHorizontally(o1, o2);
                case 12:
                    return;
            }
        }
    }

    /** maybeTintNavigationIcon(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object maybeTintNavigationIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).navigationIconTint;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).navigationIconTint;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** updateLogoImageView()V */
    public static void updateLogoImageView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getLogoImageView(self);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoAdjustViewBounds;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.android.widget.ImageView) o0).setAdjustViewBounds(i1);
                case 3:
                    o1 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoScaleType;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.ImageView) o0).setScaleType(o1);
                case 5:
                    return;
            }
        }
    }

    /** clearNavigationIconTint()V */
    public static void clearNavigationIconTint(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).navigationIconTint = o0;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.graphics.drawable.Drawable) o1).mutate();
                    o2 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o2);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o2, o0);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).setNavigationIcon(o1);
                case 2:
                    return;
            }
        }
    }

    /** getLogoScaleType()Landroid/widget/ImageView$ScaleType; */
    public static Object getLogoScaleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoScaleType;
        return o0;
    }

    /** getNavigationIconTint()Ljava/lang/Integer; */
    public static Object getNavigationIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).navigationIconTint;
        return o0;
    }

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
                    i1 = (o0 instanceof api.androidx.appcompat.view.menu.MenuBuilder ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o2).stopDispatchingItemsChanged();
                case 2:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$inflateMenu(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).startDispatchingItemsChanged();
                case 4:
                    return;
            }
        }
    }

    /** isLogoAdjustViewBounds()Z */
    public static int isLogoAdjustViewBounds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoAdjustViewBounds;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isSubtitleCentered()Z */
    public static int isSubtitleCentered(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered;
        return i0;
    }

    /** isTitleCentered()Z */
    public static int isTitleCentered(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$onAttachedToWindow();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        ((api.com.google.android.material.appbar.MaterialToolbar) self).maybeCenterTitleViews();
        ((api.com.google.android.material.appbar.MaterialToolbar) self).updateLogoImageView();
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.MaterialShapeUtils.setElevation(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setLogoAdjustViewBounds(Z)V */
    public static void setLogoAdjustViewBounds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoAdjustViewBounds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).logoAdjustViewBounds = oA1;
                    ((api.android.view.View) self).requestLayout();
                case 3:
                    return;
            }
        }
    }

    /** setLogoScaleType(Landroid/widget/ImageView$ScaleType;)V */
    public static void setLogoScaleType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).logoScaleType;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).logoScaleType = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNavigationIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.MaterialToolbar) self).maybeTintNavigationIcon(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$setNavigationIcon(arg1);
        return;
    }

    /** setNavigationIconTint(I)V */
    public static void setNavigationIconTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).navigationIconTint = oA1;
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).setNavigationIcon(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setSubtitleCentered(Z)V */
    public static void setSubtitleCentered(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).subtitleCentered = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTitleCentered(Z)V */
    public static void setTitleCentered(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.MaterialToolbar) self).titleCentered = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }
}
