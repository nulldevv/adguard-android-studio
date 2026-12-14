package com.google.android.material.color;

/** ThemeUtils.java */
final class ThemeUtils {
    private ThemeUtils() {}

    public static void applyThemeOverlay(android.content.Context context, int value) {
        android.content.res.Resources.Theme theme = context.getTheme();
        theme.applyStyle(value, true);
        boolean flag = context instanceof android.app.Activity;
        if (!flag) {
            return;
        }
        android.app.Activity activity = (android.app.Activity) context;
        android.content.res.Resources.Theme theme2 = com.google.android.material.color.ThemeUtils.getWindowDecorViewTheme(activity);
        if (theme2 == null) {
            return;
        }
        theme2.applyStyle(value, true);
    }

    private static android.content.res.Resources.Theme getWindowDecorViewTheme(android.app.Activity activity) {
        android.view.Window window = activity.getWindow();
        if (window == null) {
            return null;
        }
        android.view.View view = window.peekDecorView();
        if (view == null) {
            return null;
        }
        android.content.Context context = view.getContext();
        if (context == null) {
            return null;
        }
        return context.getTheme();
    }
}
