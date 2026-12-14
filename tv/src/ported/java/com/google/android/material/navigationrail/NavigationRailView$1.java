package com.google.android.material.navigationrail;

/** NavigationRailView.java */
class NavigationRailView$1 implements com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener {
    final com.google.android.material.navigationrail.NavigationRailView this$0;

    public NavigationRailView$1(com.google.android.material.navigationrail.NavigationRailView navigationRailView) {
        this.this$0 = navigationRailView;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        com.google.android.material.navigationrail.NavigationRailView navigationRailView = this.this$0;
        Boolean item = com.google.android.material.navigationrail.NavigationRailView.access$000(navigationRailView);
        boolean flag = com.google.android.material.navigationrail.NavigationRailView.access$100(navigationRailView, item);
        if (!flag) {
            com.google.android.material.navigationrail.NavigationRailView navigationRailView2 = this.this$0;
            Boolean item2 = com.google.android.material.navigationrail.NavigationRailView.access$200(navigationRailView2);
            boolean flag2 = com.google.android.material.navigationrail.NavigationRailView.access$100(navigationRailView2, item2);
            if (!flag2) {
                int value = androidx.core.view.ViewCompat.getLayoutDirection(view);
                if (value != 1) {
                    int value2 = windowInsetsCompat.getSystemWindowInsetLeft();
                    int value3 = windowInsetsCompat.getSystemWindowInsetRight();
                    int value4 = relativePadding.start;
                    if (0 == 0) {
                        int value5 = (value4 + value2);
                        relativePadding.start = value5;
                        relativePadding.applyToView(view);
                        return windowInsetsCompat;
                    }
                    int value6 = (value4 + value3);
                    relativePadding.start = value6;
                    relativePadding.applyToView(view);
                    return windowInsetsCompat;
                }
                int value7 = windowInsetsCompat.getSystemWindowInsetLeft();
                int value8 = windowInsetsCompat.getSystemWindowInsetRight();
                int value9 = relativePadding.start;
                if (1 == 0) {
                    int value10 = (value9 + value7);
                    relativePadding.start = value10;
                    relativePadding.applyToView(view);
                    return windowInsetsCompat;
                }
                int value11 = (value9 + value8);
                relativePadding.start = value11;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value12 = relativePadding.bottom;
            int value13 = androidx.core.view.WindowInsetsCompat$Type.systemBars();
            androidx.core.graphics.Insets insets = windowInsetsCompat.getInsets(value13);
            int value14 = insets.bottom;
            int value15 = (value12 + value14);
            relativePadding.bottom = value15;
            int value16 = androidx.core.view.ViewCompat.getLayoutDirection(view);
            if (value16 != 1) {
                int value17 = windowInsetsCompat.getSystemWindowInsetLeft();
                int value18 = windowInsetsCompat.getSystemWindowInsetRight();
                int value19 = relativePadding.start;
                if (0 == 0) {
                    int value20 = (value19 + value17);
                    relativePadding.start = value20;
                    relativePadding.applyToView(view);
                    return windowInsetsCompat;
                }
                int value21 = (value19 + value18);
                relativePadding.start = value21;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value22 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value23 = windowInsetsCompat.getSystemWindowInsetRight();
            int value24 = relativePadding.start;
            if (1 == 0) {
                int value25 = (value24 + value22);
                relativePadding.start = value25;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value26 = (value24 + value23);
            relativePadding.start = value26;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value27 = relativePadding.top;
        int value28 = androidx.core.view.WindowInsetsCompat$Type.systemBars();
        androidx.core.graphics.Insets insets2 = windowInsetsCompat.getInsets(value28);
        int value29 = insets2.top;
        int value30 = (value27 + value29);
        relativePadding.top = value30;
        com.google.android.material.navigationrail.NavigationRailView navigationRailView3 = this.this$0;
        Boolean item3 = com.google.android.material.navigationrail.NavigationRailView.access$200(navigationRailView3);
        boolean flag3 = com.google.android.material.navigationrail.NavigationRailView.access$100(navigationRailView3, item3);
        if (!flag3) {
            int value31 = androidx.core.view.ViewCompat.getLayoutDirection(view);
            if (value31 != 1) {
                int value32 = windowInsetsCompat.getSystemWindowInsetLeft();
                int value33 = windowInsetsCompat.getSystemWindowInsetRight();
                int value34 = relativePadding.start;
                if (0 == 0) {
                    int value35 = (value34 + value32);
                    relativePadding.start = value35;
                    relativePadding.applyToView(view);
                    return windowInsetsCompat;
                }
                int value36 = (value34 + value33);
                relativePadding.start = value36;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value37 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value38 = windowInsetsCompat.getSystemWindowInsetRight();
            int value39 = relativePadding.start;
            if (1 == 0) {
                int value40 = (value39 + value37);
                relativePadding.start = value40;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value41 = (value39 + value38);
            relativePadding.start = value41;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value42 = relativePadding.bottom;
        int value43 = androidx.core.view.WindowInsetsCompat$Type.systemBars();
        androidx.core.graphics.Insets insets3 = windowInsetsCompat.getInsets(value43);
        int value44 = insets3.bottom;
        int value45 = (value42 + value44);
        relativePadding.bottom = value45;
        int value46 = androidx.core.view.ViewCompat.getLayoutDirection(view);
        if (value46 != 1) {
            int value47 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value48 = windowInsetsCompat.getSystemWindowInsetRight();
            int value49 = relativePadding.start;
            if (0 == 0) {
                int value50 = (value49 + value47);
                relativePadding.start = value50;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
            int value51 = (value49 + value48);
            relativePadding.start = value51;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value52 = windowInsetsCompat.getSystemWindowInsetLeft();
        int value53 = windowInsetsCompat.getSystemWindowInsetRight();
        int value54 = relativePadding.start;
        if (1 == 0) {
            int value55 = (value54 + value52);
            relativePadding.start = value55;
            relativePadding.applyToView(view);
            return windowInsetsCompat;
        }
        int value56 = (value54 + value53);
        relativePadding.start = value56;
        relativePadding.applyToView(view);
        return windowInsetsCompat;
    }
}
