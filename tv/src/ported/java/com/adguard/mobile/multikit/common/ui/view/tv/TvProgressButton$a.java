package com.adguard.mobile.multikit.common.ui.view.tv;

/** TvProgressButton.kt */
public final class TvProgressButton$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton e;

    public TvProgressButton$a(com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton) {
        super(1);
        this.e = tvProgressButton;
    }

    public final android.widget.ProgressBar a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton = this.e;
        android.widget.FrameLayout frameLayout = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.d(tvProgressButton);
        int value = l2.i.S6;
        int value2 = typedArray.getDimensionPixelSize(value, 0);
        ((android.view.View) frameLayout).setMinimumWidth(value2);
        int value3 = l2.i.P6;
        int value4 = typedArray.getResourceId(value3, 0);
        if (value4 == 0) {
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton2 = this.e;
            android.widget.TextView textView = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.f(tvProgressButton2);
            int value5 = l2.i.R6;
            CharSequence charSequence = typedArray.getText(value5);
            textView.setText(charSequence);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton3 = this.e;
            int value6 = l2.i.Q6;
            android.content.res.ColorStateList colorStateList = typedArray.getColorStateList(value6);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.g(tvProgressButton3, colorStateList);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton4 = this.e;
            android.widget.TextView textView2 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.f(tvProgressButton4);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton5 = this.e;
            android.content.res.ColorStateList colorStateList2 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.e(tvProgressButton5);
            textView2.setTextColor(colorStateList2);
            int value7 = l2.i.U6;
            android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value7);
            int value8 = l2.i.T6;
            int value9 = typedArray.getColor(value8, 0);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton6 = this.e;
            android.widget.ProgressBar progressBar = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.c(tvProgressButton6);
            com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton7 = this.e;
            progressBar.setIndeterminateDrawable(drawable);
            android.graphics.drawable.Drawable drawable2 = progressBar.getIndeterminateDrawable();
            android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.SRC_IN;
            android.graphics.PorterDuffColorFilter porterDuffColorFilter = new android.graphics.PorterDuffColorFilter(value9, mode);
            drawable2.setColorFilter((android.graphics.ColorFilter) porterDuffColorFilter);
            android.widget.ProgressBar progressBar2 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.c(tvProgressButton7);
            ((android.view.View) progressBar2).setAlpha(0.0f);
            ((android.view.View) progressBar).setVisibility(8);
            return progressBar;
        }
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton8 = this.e;
        android.widget.TextView textView3 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.f(tvProgressButton8);
        androidx.core.widget.TextViewCompat.setTextAppearance(textView3, value4);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton9 = this.e;
        android.widget.TextView textView4 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.f(tvProgressButton9);
        int value10 = l2.i.R6;
        CharSequence charSequence2 = typedArray.getText(value10);
        textView4.setText(charSequence2);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton10 = this.e;
        int value11 = l2.i.Q6;
        android.content.res.ColorStateList colorStateList3 = typedArray.getColorStateList(value11);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.g(tvProgressButton10, colorStateList3);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton11 = this.e;
        android.widget.TextView textView5 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.f(tvProgressButton11);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton12 = this.e;
        android.content.res.ColorStateList colorStateList4 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.e(tvProgressButton12);
        textView5.setTextColor(colorStateList4);
        int value12 = l2.i.U6;
        android.graphics.drawable.Drawable drawable3 = typedArray.getDrawable(value12);
        int value13 = l2.i.T6;
        int value14 = typedArray.getColor(value13, 0);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton13 = this.e;
        android.widget.ProgressBar progressBar3 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.c(tvProgressButton13);
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton14 = this.e;
        progressBar3.setIndeterminateDrawable(drawable3);
        android.graphics.drawable.Drawable drawable4 = progressBar3.getIndeterminateDrawable();
        android.graphics.PorterDuff.Mode mode2 = android.graphics.PorterDuff.Mode.SRC_IN;
        android.graphics.PorterDuffColorFilter porterDuffColorFilter2 = new android.graphics.PorterDuffColorFilter(value14, mode2);
        drawable4.setColorFilter((android.graphics.ColorFilter) porterDuffColorFilter2);
        android.widget.ProgressBar progressBar4 = com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.c(tvProgressButton14);
        ((android.view.View) progressBar4).setAlpha(0.0f);
        ((android.view.View) progressBar3).setVisibility(8);
        return progressBar3;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        android.widget.ProgressBar progressBar = this.a(typedArray);
        return progressBar;
    }
}
