package androidx.core.view;

/** SoftwareKeyboardControllerCompat.java */
class SoftwareKeyboardControllerCompat$Impl20 extends androidx.core.view.SoftwareKeyboardControllerCompat$Impl {
    private final android.view.View mView;

    public SoftwareKeyboardControllerCompat$Impl20(android.view.View view) {
        super();
        this.mView = view;
    }

    public static void a(android.view.View view) {
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl20.lambda$show$0(view);
    }

    private static void lambda$show$0(android.view.View view) {
        android.content.Context context = view.getContext();
        Object object = context.getSystemService("input_method");
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
        inputMethodManager.showSoftInput(view, 0);
    }

    public void hide() {
        android.view.View view = this.mView;
        if (view == null) {
            return;
        }
        android.content.Context context = view.getContext();
        Object object = context.getSystemService("input_method");
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
        android.view.View view2 = this.mView;
        android.os.IBinder iBinder = view2.getWindowToken();
        inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
    }

    public void show() {
        android.view.View view = this.mView;
        if (view != null) {
            boolean flag = view.isInEditMode();
            if (flag) {
                view.requestFocus();
                if (view != null) {
                    if (view == null) {
                        return;
                    }
                    boolean flag2 = view.hasWindowFocus();
                    if (!flag2) {
                        return;
                    }
                    androidx.core.view.w item = new androidx.core.view.w(view);
                    view.post((Runnable) item);
                    return;
                }
                android.view.View view2 = this.mView;
                android.view.View view3 = view2.getRootView();
                android.view.View view4 = view3.findViewById(0x1020002);
                if (view4 == null) {
                    return;
                }
                boolean flag3 = view4.hasWindowFocus();
                if (!flag3) {
                    return;
                }
                androidx.core.view.w item2 = new androidx.core.view.w(view4);
                view4.post((Runnable) item2);
                return;
            }
            boolean flag4 = view.onCheckIsTextEditor();
            if (!flag4) {
                android.view.View view5 = view.getRootView();
                android.view.View view6 = view5.findFocus();
                if (view6 != null) {
                    if (view6 == null) {
                        return;
                    }
                    boolean flag5 = view6.hasWindowFocus();
                    if (!flag5) {
                        return;
                    }
                    androidx.core.view.w item3 = new androidx.core.view.w(view6);
                    view6.post((Runnable) item3);
                    return;
                }
                android.view.View view7 = this.mView;
                android.view.View view8 = view7.getRootView();
                android.view.View view9 = view8.findViewById(0x1020002);
                if (view9 == null) {
                    return;
                }
                boolean flag6 = view9.hasWindowFocus();
                if (!flag6) {
                    return;
                }
                androidx.core.view.w item4 = new androidx.core.view.w(view9);
                view9.post((Runnable) item4);
                return;
            }
            view.requestFocus();
            if (view != null) {
                if (view == null) {
                    return;
                }
                boolean flag7 = view.hasWindowFocus();
                if (!flag7) {
                    return;
                }
                androidx.core.view.w item5 = new androidx.core.view.w(view);
                view.post((Runnable) item5);
                return;
            }
            android.view.View view10 = this.mView;
            android.view.View view11 = view10.getRootView();
            android.view.View view12 = view11.findViewById(0x1020002);
            if (view12 == null) {
                return;
            }
            boolean flag8 = view12.hasWindowFocus();
            if (!flag8) {
                return;
            }
            androidx.core.view.w item6 = new androidx.core.view.w(view12);
            view12.post((Runnable) item6);
            return;
        }
    }
}
