package com.google.android.material.internal;

/** CollapsingTextHelper.java */
class CollapsingTextHelper$2 implements com.google.android.material.resources.CancelableFontCallback$ApplyFont {
    final com.google.android.material.internal.CollapsingTextHelper this$0;

    public CollapsingTextHelper$2(com.google.android.material.internal.CollapsingTextHelper collapsingTextHelper) {
        this.this$0 = collapsingTextHelper;
    }

    public void apply(android.graphics.Typeface typeface) {
        com.google.android.material.internal.CollapsingTextHelper collapsingTextHelper = this.this$0;
        collapsingTextHelper.setExpandedTypeface(typeface);
    }
}
