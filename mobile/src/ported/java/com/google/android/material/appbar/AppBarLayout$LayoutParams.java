package com.google.android.material.appbar;

/** AppBarLayout.java */
public class AppBarLayout$LayoutParams extends android.widget.LinearLayout.LayoutParams {
    static final int COLLAPSIBLE_FLAGS = 10;
    static final int FLAG_QUICK_RETURN = 5;
    static final int FLAG_SNAP = 17;
    public static final int SCROLL_EFFECT_COMPRESS = 1;
    public static final int SCROLL_EFFECT_NONE = 0;
    public static final int SCROLL_FLAG_ENTER_ALWAYS = 4;
    public static final int SCROLL_FLAG_ENTER_ALWAYS_COLLAPSED = 8;
    public static final int SCROLL_FLAG_EXIT_UNTIL_COLLAPSED = 2;
    public static final int SCROLL_FLAG_NO_SCROLL = 0;
    public static final int SCROLL_FLAG_SCROLL = 1;
    public static final int SCROLL_FLAG_SNAP = 16;
    public static final int SCROLL_FLAG_SNAP_MARGINS = 32;
    private com.google.android.material.appbar.AppBarLayout$ChildScrollEffect scrollEffect;
    int scrollFlags;
    android.view.animation.Interpolator scrollInterpolator;

    public AppBarLayout$LayoutParams(int value, int value2) {
        super(value, value2);
        this.scrollFlags = 1;
    }

    public AppBarLayout$LayoutParams(int value, int value2, float value3) {
        super(value, value2, value3);
        this.scrollFlags = 1;
    }

    public AppBarLayout$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.scrollFlags = 1;
        int[] array = com.google.android.material.R.styleable.AppBarLayout_Layout;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = com.google.android.material.R.styleable.AppBarLayout_Layout_layout_scrollFlags;
        int value2 = typedArray.getInt(value, 0);
        this.scrollFlags = value2;
        int value3 = com.google.android.material.R.styleable.AppBarLayout_Layout_layout_scrollEffect;
        int value4 = typedArray.getInt(value3, 0);
        this.setScrollEffect(value4);
        int value5 = com.google.android.material.R.styleable.AppBarLayout_Layout_layout_scrollInterpolator;
        boolean flag = typedArray.hasValue(value5);
        if (!flag) {
            typedArray.recycle();
            return;
        }
        int value6 = com.google.android.material.R.styleable.AppBarLayout_Layout_layout_scrollInterpolator;
        int value7 = typedArray.getResourceId(value6, 0);
        android.view.animation.Interpolator interpolator = android.view.animation.AnimationUtils.loadInterpolator(context, value7);
        this.scrollInterpolator = interpolator;
        typedArray.recycle();
    }

    public AppBarLayout$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.scrollFlags = 1;
    }

    public AppBarLayout$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.scrollFlags = 1;
    }

    public AppBarLayout$LayoutParams(android.widget.LinearLayout.LayoutParams layoutParams) {
        super(layoutParams);
        this.scrollFlags = 1;
    }

    public AppBarLayout$LayoutParams(com.google.android.material.appbar.AppBarLayout$LayoutParams layoutParams) {
        super((android.widget.LinearLayout.LayoutParams) layoutParams);
        this.scrollFlags = 1;
        int value = layoutParams.scrollFlags;
        this.scrollFlags = value;
        com.google.android.material.appbar.AppBarLayout$ChildScrollEffect childScrollEffect = layoutParams.scrollEffect;
        this.scrollEffect = childScrollEffect;
        android.view.animation.Interpolator interpolator = layoutParams.scrollInterpolator;
        this.scrollInterpolator = interpolator;
    }

    private com.google.android.material.appbar.AppBarLayout$ChildScrollEffect createScrollEffectFromInt(int value) {
        if (value == 1) {
            com.google.android.material.appbar.AppBarLayout$CompressChildScrollEffect compressChildScrollEffect = new com.google.android.material.appbar.AppBarLayout$CompressChildScrollEffect();
            return compressChildScrollEffect;
        }
        return null;
    }

    public com.google.android.material.appbar.AppBarLayout$ChildScrollEffect getScrollEffect() {
        return this.scrollEffect;
    }

    public int getScrollFlags() {
        return this.scrollFlags;
    }

    public android.view.animation.Interpolator getScrollInterpolator() {
        return this.scrollInterpolator;
    }

    public boolean isCollapsible() {
        int value = this.scrollFlags;
        int value2 = (value & 1);
        if (value2 != 1) {
            return false;
        }
        int value3 = (value & 10);
        if (value3 == 0) {
            return false;
        }
        return true;
    }

    public void setScrollEffect(int value) {
        com.google.android.material.appbar.AppBarLayout$ChildScrollEffect childScrollEffect = this.createScrollEffectFromInt(value);
        this.scrollEffect = childScrollEffect;
    }

    public void setScrollEffect(com.google.android.material.appbar.AppBarLayout$ChildScrollEffect childScrollEffect) {
        this.scrollEffect = childScrollEffect;
    }

    public void setScrollFlags(int value) {
        this.scrollFlags = value;
    }

    public void setScrollInterpolator(android.view.animation.Interpolator interpolator) {
        this.scrollInterpolator = interpolator;
    }
}
