package com.google.android.material.datepicker;

/** MaterialDatePicker.java */
class MaterialDatePicker$4 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.datepicker.MaterialDatePicker this$0;
    final android.view.View val$headerLayout;
    final int val$originalHeaderHeight;
    final int val$originalPaddingTop;

    public MaterialDatePicker$4(com.google.android.material.datepicker.MaterialDatePicker materialDatePicker, int value, android.view.View view, int value2) {
        this.this$0 = materialDatePicker;
        this.val$originalHeaderHeight = value;
        this.val$headerLayout = view;
        this.val$originalPaddingTop = value2;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        int value = androidx.core.view.WindowInsetsCompat$Type.systemBars();
        androidx.core.graphics.Insets insets = windowInsetsCompat.getInsets(value);
        int value2 = insets.top;
        int value3 = this.val$originalHeaderHeight;
        if (value3 < 0) {
            android.view.View view2 = this.val$headerLayout;
            int value4 = view2.getPaddingLeft();
            int value5 = this.val$originalPaddingTop;
            int value6 = (value5 + value2);
            android.view.View view3 = this.val$headerLayout;
            int value7 = view3.getPaddingRight();
            android.view.View view4 = this.val$headerLayout;
            int value8 = view4.getPaddingBottom();
            view2.setPadding(value4, value6, value7, value8);
            return windowInsetsCompat;
        }
        android.view.View view5 = this.val$headerLayout;
        android.view.ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
        int value9 = this.val$originalHeaderHeight;
        int value10 = (value9 + value2);
        layoutParams.height = value10;
        android.view.View view6 = this.val$headerLayout;
        android.view.ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
        view6.setLayoutParams(layoutParams2);
        android.view.View view7 = this.val$headerLayout;
        int value11 = view7.getPaddingLeft();
        int value12 = this.val$originalPaddingTop;
        int value13 = (value12 + value2);
        android.view.View view8 = this.val$headerLayout;
        int value14 = view8.getPaddingRight();
        android.view.View view9 = this.val$headerLayout;
        int value15 = view9.getPaddingBottom();
        view7.setPadding(value11, value13, value14, value15);
        return windowInsetsCompat;
    }
}
