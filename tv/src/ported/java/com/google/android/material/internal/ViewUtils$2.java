package com.google.android.material.internal;

/** ViewUtils.java */
class ViewUtils$2 implements com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener {
    final com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener val$listener;
    final boolean val$paddingBottomSystemWindowInsets;
    final boolean val$paddingLeftSystemWindowInsets;
    final boolean val$paddingRightSystemWindowInsets;

    public ViewUtils$2(boolean flag, boolean flag2, boolean flag3, com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.val$paddingBottomSystemWindowInsets = flag;
        this.val$paddingLeftSystemWindowInsets = flag2;
        this.val$paddingRightSystemWindowInsets = flag3;
        this.val$listener = onApplyWindowInsetsListener;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        boolean flag = this.val$paddingBottomSystemWindowInsets;
        if (!flag) {
            boolean flag2 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
            boolean flag3 = this.val$paddingLeftSystemWindowInsets;
            if (!flag3) {
                boolean flag4 = this.val$paddingRightSystemWindowInsets;
                if (!flag4) {
                    relativePadding.applyToView(view);
                    com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.val$listener;
                    if (onApplyWindowInsetsListener == null) {
                        return windowInsetsCompat;
                    }
                    return onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
                }
                if (!flag2) {
                    int value = relativePadding.end;
                    int value2 = windowInsetsCompat.getSystemWindowInsetRight();
                    int value3 = (value + value2);
                    relativePadding.end = value3;
                    relativePadding.applyToView(view);
                    com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener2 = this.val$listener;
                    if (onApplyWindowInsetsListener2 == null) {
                        return windowInsetsCompat;
                    }
                    return onApplyWindowInsetsListener2.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
                }
                int value4 = relativePadding.start;
                int value5 = windowInsetsCompat.getSystemWindowInsetRight();
                int value6 = (value4 + value5);
                relativePadding.start = value6;
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener3 = this.val$listener;
                if (onApplyWindowInsetsListener3 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener3.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            if (!flag2) {
                int value7 = relativePadding.start;
                int value8 = windowInsetsCompat.getSystemWindowInsetLeft();
                int value9 = (value7 + value8);
                relativePadding.start = value9;
                boolean flag5 = this.val$paddingRightSystemWindowInsets;
                if (!flag5) {
                    relativePadding.applyToView(view);
                    com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener4 = this.val$listener;
                    if (onApplyWindowInsetsListener4 == null) {
                        return windowInsetsCompat;
                    }
                    return onApplyWindowInsetsListener4.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
                }
                if (!flag2) {
                    int value10 = relativePadding.end;
                    int value11 = windowInsetsCompat.getSystemWindowInsetRight();
                    int value12 = (value10 + value11);
                    relativePadding.end = value12;
                    relativePadding.applyToView(view);
                    com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener5 = this.val$listener;
                    if (onApplyWindowInsetsListener5 == null) {
                        return windowInsetsCompat;
                    }
                    return onApplyWindowInsetsListener5.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
                }
                int value13 = relativePadding.start;
                int value14 = windowInsetsCompat.getSystemWindowInsetRight();
                int value15 = (value13 + value14);
                relativePadding.start = value15;
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener6 = this.val$listener;
                if (onApplyWindowInsetsListener6 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener6.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            int value16 = relativePadding.end;
            int value17 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value18 = (value16 + value17);
            relativePadding.end = value18;
            boolean flag6 = this.val$paddingRightSystemWindowInsets;
            if (!flag6) {
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener7 = this.val$listener;
                if (onApplyWindowInsetsListener7 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener7.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            if (!flag2) {
                int value19 = relativePadding.end;
                int value20 = windowInsetsCompat.getSystemWindowInsetRight();
                int value21 = (value19 + value20);
                relativePadding.end = value21;
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener8 = this.val$listener;
                if (onApplyWindowInsetsListener8 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener8.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            int value22 = relativePadding.start;
            int value23 = windowInsetsCompat.getSystemWindowInsetRight();
            int value24 = (value22 + value23);
            relativePadding.start = value24;
            relativePadding.applyToView(view);
            com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener9 = this.val$listener;
            if (onApplyWindowInsetsListener9 == null) {
                return windowInsetsCompat;
            }
            return onApplyWindowInsetsListener9.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
        }
        int value25 = relativePadding.bottom;
        int value26 = windowInsetsCompat.getSystemWindowInsetBottom();
        int value27 = (value25 + value26);
        relativePadding.bottom = value27;
        boolean flag7 = com.google.android.material.internal.ViewUtils.isLayoutRtl(view);
        boolean flag8 = this.val$paddingLeftSystemWindowInsets;
        if (!flag8) {
            boolean flag9 = this.val$paddingRightSystemWindowInsets;
            if (!flag9) {
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener10 = this.val$listener;
                if (onApplyWindowInsetsListener10 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener10.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            if (!flag7) {
                int value28 = relativePadding.end;
                int value29 = windowInsetsCompat.getSystemWindowInsetRight();
                int value30 = (value28 + value29);
                relativePadding.end = value30;
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener11 = this.val$listener;
                if (onApplyWindowInsetsListener11 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener11.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            int value31 = relativePadding.start;
            int value32 = windowInsetsCompat.getSystemWindowInsetRight();
            int value33 = (value31 + value32);
            relativePadding.start = value33;
            relativePadding.applyToView(view);
            com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener12 = this.val$listener;
            if (onApplyWindowInsetsListener12 == null) {
                return windowInsetsCompat;
            }
            return onApplyWindowInsetsListener12.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
        }
        if (!flag7) {
            int value34 = relativePadding.start;
            int value35 = windowInsetsCompat.getSystemWindowInsetLeft();
            int value36 = (value34 + value35);
            relativePadding.start = value36;
            boolean flag10 = this.val$paddingRightSystemWindowInsets;
            if (!flag10) {
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener13 = this.val$listener;
                if (onApplyWindowInsetsListener13 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener13.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            if (!flag7) {
                int value37 = relativePadding.end;
                int value38 = windowInsetsCompat.getSystemWindowInsetRight();
                int value39 = (value37 + value38);
                relativePadding.end = value39;
                relativePadding.applyToView(view);
                com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener14 = this.val$listener;
                if (onApplyWindowInsetsListener14 == null) {
                    return windowInsetsCompat;
                }
                return onApplyWindowInsetsListener14.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
            }
            int value40 = relativePadding.start;
            int value41 = windowInsetsCompat.getSystemWindowInsetRight();
            int value42 = (value40 + value41);
            relativePadding.start = value42;
            relativePadding.applyToView(view);
            com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener15 = this.val$listener;
            if (onApplyWindowInsetsListener15 == null) {
                return windowInsetsCompat;
            }
            return onApplyWindowInsetsListener15.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
        }
        int value43 = relativePadding.end;
        int value44 = windowInsetsCompat.getSystemWindowInsetLeft();
        int value45 = (value43 + value44);
        relativePadding.end = value45;
        boolean flag11 = this.val$paddingRightSystemWindowInsets;
        if (!flag11) {
            relativePadding.applyToView(view);
            com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener16 = this.val$listener;
            if (onApplyWindowInsetsListener16 == null) {
                return windowInsetsCompat;
            }
            return onApplyWindowInsetsListener16.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
        }
        if (!flag7) {
            int value46 = relativePadding.end;
            int value47 = windowInsetsCompat.getSystemWindowInsetRight();
            int value48 = (value46 + value47);
            relativePadding.end = value48;
            relativePadding.applyToView(view);
            com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener17 = this.val$listener;
            if (onApplyWindowInsetsListener17 == null) {
                return windowInsetsCompat;
            }
            return onApplyWindowInsetsListener17.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
        }
        int value49 = relativePadding.start;
        int value50 = windowInsetsCompat.getSystemWindowInsetRight();
        int value51 = (value49 + value50);
        relativePadding.start = value51;
        relativePadding.applyToView(view);
        com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener18 = this.val$listener;
        if (onApplyWindowInsetsListener18 == null) {
            return windowInsetsCompat;
        }
        return onApplyWindowInsetsListener18.onApplyWindowInsets(view, windowInsetsCompat, relativePadding);
    }
}
