package com.google.android.material.bottomsheet;

/** BottomSheetDialog.java */
class BottomSheetDialog$EdgeToEdgeCallback extends com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback {
    private final androidx.core.view.WindowInsetsCompat insetsCompat;
    private final Boolean lightBottomSheet;
    private boolean lightStatusBar;
    private android.view.Window window;

    private BottomSheetDialog$EdgeToEdgeCallback(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        super();
        this.insetsCompat = windowInsetsCompat;
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = com.google.android.material.bottomsheet.BottomSheetBehavior.from(view);
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = bottomSheetBehavior.getMaterialShapeDrawable();
        if (materialShapeDrawable == null) {
            android.content.res.ColorStateList colorStateList = androidx.core.view.ViewCompat.getBackgroundTintList(view);
            if (colorStateList == null) {
                android.graphics.drawable.Drawable drawable = view.getBackground();
                boolean flag = drawable instanceof android.graphics.drawable.ColorDrawable;
                if (!flag) {
                    this.lightBottomSheet = null;
                    return;
                }
                android.graphics.drawable.Drawable drawable2 = view.getBackground();
                android.graphics.drawable.ColorDrawable colorDrawable = (android.graphics.drawable.ColorDrawable) drawable2;
                int value = colorDrawable.getColor();
                boolean flag2 = com.google.android.material.color.MaterialColors.isColorLight(value);
                Boolean item = Boolean.valueOf(flag2);
                this.lightBottomSheet = item;
                return;
            }
            int value2 = colorStateList.getDefaultColor();
            boolean flag3 = com.google.android.material.color.MaterialColors.isColorLight(value2);
            Boolean item2 = Boolean.valueOf(flag3);
            this.lightBottomSheet = item2;
            return;
        }
        android.content.res.ColorStateList colorStateList2 = materialShapeDrawable.getFillColor();
        if (colorStateList2 == null) {
            android.graphics.drawable.Drawable drawable3 = view.getBackground();
            boolean flag4 = drawable3 instanceof android.graphics.drawable.ColorDrawable;
            if (!flag4) {
                this.lightBottomSheet = null;
                return;
            }
            android.graphics.drawable.Drawable drawable4 = view.getBackground();
            android.graphics.drawable.ColorDrawable colorDrawable2 = (android.graphics.drawable.ColorDrawable) drawable4;
            int value3 = colorDrawable2.getColor();
            boolean flag5 = com.google.android.material.color.MaterialColors.isColorLight(value3);
            Boolean item3 = Boolean.valueOf(flag5);
            this.lightBottomSheet = item3;
            return;
        }
        int value4 = colorStateList2.getDefaultColor();
        boolean flag6 = com.google.android.material.color.MaterialColors.isColorLight(value4);
        Boolean item4 = Boolean.valueOf(flag6);
        this.lightBottomSheet = item4;
    }

    public BottomSheetDialog$EdgeToEdgeCallback(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, com.google.android.material.bottomsheet.BottomSheetDialog$1 item) {
        this(view, windowInsetsCompat);
    }

    private void setPaddingForPosition(android.view.View view) {
        int value = view.getTop();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = this.insetsCompat;
        int value2 = windowInsetsCompat.getSystemWindowInsetTop();
        if (value >= value2) {
            int value3 = view.getTop();
            if (value3 == 0) {
                return;
            }
            android.view.Window window2 = this.window;
            if (window2 == null) {
                int value4 = view.getPaddingLeft();
                int value5 = view.getPaddingRight();
                int value6 = view.getPaddingBottom();
                view.setPadding(value4, 0, value5, value6);
                return;
            }
            boolean flag = this.lightStatusBar;
            com.google.android.material.internal.EdgeToEdgeUtils.setLightStatusBar(window2, flag);
            int value7 = view.getPaddingLeft();
            int value8 = view.getPaddingRight();
            int value9 = view.getPaddingBottom();
            view.setPadding(value7, 0, value8, value9);
            return;
        }
        android.view.Window window3 = this.window;
        if (window3 == null) {
            int value10 = view.getPaddingLeft();
            androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = this.insetsCompat;
            int value11 = windowInsetsCompat2.getSystemWindowInsetTop();
            int value12 = view.getTop();
            int value13 = (value11 - value12);
            int value14 = view.getPaddingRight();
            int value15 = view.getPaddingBottom();
            view.setPadding(value10, value13, value14, value15);
            return;
        }
        Boolean item = this.lightBottomSheet;
        if (item != null) {
            boolean flag2 = item.booleanValue();
            com.google.android.material.internal.EdgeToEdgeUtils.setLightStatusBar(window3, flag2);
            int value16 = view.getPaddingLeft();
            androidx.core.view.WindowInsetsCompat windowInsetsCompat3 = this.insetsCompat;
            int value17 = windowInsetsCompat3.getSystemWindowInsetTop();
            int value18 = view.getTop();
            int value19 = (value17 - value18);
            int value20 = view.getPaddingRight();
            int value21 = view.getPaddingBottom();
            view.setPadding(value16, value19, value20, value21);
            return;
        }
        boolean flag3 = this.lightStatusBar;
        com.google.android.material.internal.EdgeToEdgeUtils.setLightStatusBar(window3, flag3);
        int value22 = view.getPaddingLeft();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat4 = this.insetsCompat;
        int value23 = windowInsetsCompat4.getSystemWindowInsetTop();
        int value24 = view.getTop();
        int value25 = (value23 - value24);
        int value26 = view.getPaddingRight();
        int value27 = view.getPaddingBottom();
        view.setPadding(value22, value25, value26, value27);
    }

    public void onLayout(android.view.View view) {
        this.setPaddingForPosition(view);
    }

    public void onSlide(android.view.View view, float value) {
        this.setPaddingForPosition(view);
    }

    public void onStateChanged(android.view.View view, int value) {
        this.setPaddingForPosition(view);
    }

    public void setWindow(android.view.Window window) {
        android.view.Window window2 = this.window;
        if (window2 != window) {
            this.window = window;
            if (window == null) {
                return;
            }
            android.view.View view = window.getDecorView();
            androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat = androidx.core.view.WindowCompat.getInsetsController(window, view);
            boolean flag = windowInsetsControllerCompat.isAppearanceLightStatusBars();
            this.lightStatusBar = flag;
            return;
        }
    }
}
