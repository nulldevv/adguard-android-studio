package com.google.android.material.internal;

/** ViewUtils.java */
public class ViewUtils$RelativePadding {
    public int bottom;
    public int end;
    public int start;
    public int top;

    public ViewUtils$RelativePadding(int value, int value2, int value3, int value4) {
        this.start = value;
        this.top = value2;
        this.end = value3;
        this.bottom = value4;
    }

    public ViewUtils$RelativePadding(com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        int value = relativePadding.start;
        this.start = value;
        int value2 = relativePadding.top;
        this.top = value2;
        int value3 = relativePadding.end;
        this.end = value3;
        int value4 = relativePadding.bottom;
        this.bottom = value4;
    }

    public void applyToView(android.view.View view) {
        int value = this.start;
        int value2 = this.top;
        int value3 = this.end;
        int value4 = this.bottom;
        androidx.core.view.ViewCompat.setPaddingRelative(view, value, value2, value3, value4);
    }
}
