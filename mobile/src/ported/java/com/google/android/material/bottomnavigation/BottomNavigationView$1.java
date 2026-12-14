package com.google.android.material.bottomnavigation;

/** BottomNavigationView.java */
class BottomNavigationView$1 implements com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener {
    final com.google.android.material.bottomnavigation.BottomNavigationView this$0;

    public BottomNavigationView$1(com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigationView) {
        this.this$0 = bottomNavigationView;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        int value = relativePadding.bottom;
        int value2 = windowInsetsCompat.getSystemWindowInsetBottom();
        int value3 = (value + value2);
        relativePadding.bottom = value3;
        int value4 = androidx.core.view.ViewCompat.getLayoutDirection(view);
        if (value4 != 1) {
            int value5 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value6 = windowInsetsCompat.getSystemWindowInsetRight();
            int value7 = relativePadding.start;
            if (0 == 0) {
                int value8 = (value7 + value5);
                relativePadding.start = value8;
                int value9 = relativePadding.end;
                if (0 == 0) {
                    int value10 = (value9 + value6);
                    relativePadding.end = value10;
                    relativePadding.applyToView(view);
                    return windowInsetsCompat;
                }
                int value11 = (value9 + value5);
                relativePadding.end = value11;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value12 = (value7 + value6);
            relativePadding.start = value12;
            int value13 = relativePadding.end;
            if (0 == 0) {
                int value14 = (value13 + value6);
                relativePadding.end = value14;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value15 = (value13 + value5);
            relativePadding.end = value15;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value16 = windowInsetsCompat.getSystemWindowInsetLeft();
        int value17 = windowInsetsCompat.getSystemWindowInsetRight();
        int value18 = relativePadding.start;
        if (1 == 0) {
            int value19 = (value18 + value16);
            relativePadding.start = value19;
            int value20 = relativePadding.end;
            if (1 == 0) {
                int value21 = (value20 + value17);
                relativePadding.end = value21;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value22 = (value20 + value16);
            relativePadding.end = value22;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value23 = (value18 + value17);
        relativePadding.start = value23;
        int value24 = relativePadding.end;
        if (1 == 0) {
            int value25 = (value24 + value17);
            relativePadding.end = value25;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value26 = (value24 + value16);
        relativePadding.end = value26;
        relativePadding.applyToView(view);
        return windowInsetsCompat;
    }
}
