package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$2 implements Runnable {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$2(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void run() {
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.view;
        if (snackbarBaseLayout == null) {
            return;
        }
        android.content.Context context = com.google.android.material.snackbar.BaseTransientBottomBar.access$000(baseTransientBottomBar);
        if (context != null) {
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
            android.content.Context context2 = com.google.android.material.snackbar.BaseTransientBottomBar.access$000(baseTransientBottomBar2);
            android.graphics.Rect rect = com.google.android.material.internal.WindowUtils.getCurrentWindowBounds(context2);
            int value = rect.height();
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar3 = this.this$0;
            int value2 = com.google.android.material.snackbar.BaseTransientBottomBar.access$100(baseTransientBottomBar3);
            int value3 = (value - value2);
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar4 = this.this$0;
            com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout2 = baseTransientBottomBar4.view;
            float value4 = ((android.view.View) snackbarBaseLayout2).getTranslationY();
            int value5 = (int) value4;
            int value6 = (value3 + value5);
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar5 = this.this$0;
            int value7 = com.google.android.material.snackbar.BaseTransientBottomBar.access$200(baseTransientBottomBar5);
            if (value6 < value7) {
                com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar6 = this.this$0;
                com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout3 = baseTransientBottomBar6.view;
                android.view.ViewGroup.LayoutParams layoutParams = ((android.view.View) snackbarBaseLayout3).getLayoutParams();
                boolean flag = layoutParams instanceof android.view.ViewGroup.MarginLayoutParams;
                if (flag) {
                    com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar7 = this.this$0;
                    int value8 = com.google.android.material.snackbar.BaseTransientBottomBar.access$200(baseTransientBottomBar7);
                    com.google.android.material.snackbar.BaseTransientBottomBar.access$302(baseTransientBottomBar7, value8);
                    android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams;
                    int value9 = marginLayoutParams.bottomMargin;
                    com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar8 = this.this$0;
                    int value10 = com.google.android.material.snackbar.BaseTransientBottomBar.access$200(baseTransientBottomBar8);
                    int value11 = (value10 - value6);
                    int value12 = (value9 + value11);
                    marginLayoutParams.bottomMargin = value12;
                    com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar9 = this.this$0;
                    com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout4 = baseTransientBottomBar9.view;
                    ((android.view.View) snackbarBaseLayout4).requestLayout();
                    return;
                }
                String text = com.google.android.material.snackbar.BaseTransientBottomBar.access$400();
                io.sentry.android.core.w0.f(text, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar10 = this.this$0;
            int value13 = com.google.android.material.snackbar.BaseTransientBottomBar.access$200(baseTransientBottomBar10);
            com.google.android.material.snackbar.BaseTransientBottomBar.access$302(baseTransientBottomBar10, value13);
            return;
        }
    }
}
