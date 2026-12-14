package com.google.android.material.appbar;

/** CollapsingToolbarLayout.java */
public class CollapsingToolbarLayout$LayoutParams extends android.widget.FrameLayout.LayoutParams {
    public static final int COLLAPSE_MODE_OFF = 0;
    public static final int COLLAPSE_MODE_PARALLAX = 2;
    public static final int COLLAPSE_MODE_PIN = 1;
    private static final float DEFAULT_PARALLAX_MULTIPLIER = 0.5f;
    int collapseMode;
    float parallaxMult;

    public CollapsingToolbarLayout$LayoutParams(int value, int value2) {
        super(value, value2);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
    }

    public CollapsingToolbarLayout$LayoutParams(int value, int value2, int value3) {
        super(value, value2, value3);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
    }

    public CollapsingToolbarLayout$LayoutParams(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
        int[] array = com.google.android.material.R.styleable.CollapsingToolbarLayout_Layout;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        int value = com.google.android.material.R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode;
        int value2 = typedArray.getInt(value, 0);
        this.collapseMode = value2;
        int value3 = com.google.android.material.R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier;
        float value4 = typedArray.getFloat(value3, 0.5f);
        this.setParallaxMultiplier(value4);
        typedArray.recycle();
    }

    public CollapsingToolbarLayout$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
    }

    public CollapsingToolbarLayout$LayoutParams(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
    }

    public CollapsingToolbarLayout$LayoutParams(android.widget.FrameLayout.LayoutParams layoutParams) {
        super(layoutParams);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
    }

    public CollapsingToolbarLayout$LayoutParams(com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams layoutParams) {
        super((android.widget.FrameLayout.LayoutParams) layoutParams);
        this.collapseMode = 0;
        this.parallaxMult = 0.5f;
        int value = layoutParams.collapseMode;
        this.collapseMode = value;
        float value2 = layoutParams.parallaxMult;
        this.parallaxMult = value2;
    }

    public int getCollapseMode() {
        return this.collapseMode;
    }

    public float getParallaxMultiplier() {
        return this.parallaxMult;
    }

    public void setCollapseMode(int value) {
        this.collapseMode = value;
    }

    public void setParallaxMultiplier(float value) {
        this.parallaxMult = value;
    }
}
