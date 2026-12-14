package androidx.core.view;

/** SoftwareKeyboardControllerCompat.java */
class SoftwareKeyboardControllerCompat$Impl30 extends androidx.core.view.SoftwareKeyboardControllerCompat$Impl20 {
    private android.view.View mView;
    private android.view.WindowInsetsController mWindowInsetsController;

    public SoftwareKeyboardControllerCompat$Impl30(android.view.View view) {
        super(view);
        this.mView = view;
    }

    public SoftwareKeyboardControllerCompat$Impl30(android.view.WindowInsetsController windowInsetsController) {
        super((android.view.View) null);
        this.mWindowInsetsController = windowInsetsController;
    }

    public static void b(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, android.view.WindowInsetsController windowInsetsController, int value) {
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl30.lambda$hide$0(atomicBoolean, windowInsetsController, value);
    }

    private static void lambda$hide$0(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, android.view.WindowInsetsController windowInsetsController, int value) {
        int value2 = (value & 8);
        if (value2 == 0) {
            atomicBoolean.set(false);
            return;
        }
        atomicBoolean.set(true);
    }

    public void hide() {
        android.view.WindowInsetsController windowInsetsController = this.mWindowInsetsController;
        if (windowInsetsController == null) {
            android.view.View view = this.mView;
            if (view == null) {
                if (0 == 0) {
                    super.hide();
                    return;
                }
                java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
                androidx.core.view.C item = new androidx.core.view.C(atomicBoolean);
                androidx.core.view.z.a((android.view.WindowInsetsController) null, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item);
                boolean flag = atomicBoolean.get();
                if (flag) {
                    androidx.core.view.A.a((android.view.WindowInsetsController) null, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item);
                    int value = androidx.core.view.x.a();
                    androidx.core.view.B.a((android.view.WindowInsetsController) null, value);
                    return;
                }
                android.view.View view2 = this.mView;
                if (view2 == null) {
                    androidx.core.view.A.a((android.view.WindowInsetsController) null, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item);
                    int value2 = androidx.core.view.x.a();
                    androidx.core.view.B.a((android.view.WindowInsetsController) null, value2);
                    return;
                }
                android.content.Context context = view2.getContext();
                Object object = context.getSystemService("input_method");
                android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
                android.view.View view3 = this.mView;
                android.os.IBinder iBinder = view3.getWindowToken();
                inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
                androidx.core.view.A.a((android.view.WindowInsetsController) null, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item);
                int value3 = androidx.core.view.x.a();
                androidx.core.view.B.a((android.view.WindowInsetsController) null, value3);
                return;
            }
            android.view.WindowInsetsController windowInsetsController2 = androidx.core.splashscreen.p.a(view);
            if (windowInsetsController2 == null) {
                super.hide();
                return;
            }
            java.util.concurrent.atomic.AtomicBoolean atomicBoolean2 = new java.util.concurrent.atomic.AtomicBoolean(false);
            androidx.core.view.C item2 = new androidx.core.view.C(atomicBoolean2);
            androidx.core.view.z.a(windowInsetsController2, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item2);
            boolean flag2 = atomicBoolean2.get();
            if (flag2) {
                androidx.core.view.A.a(windowInsetsController2, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item2);
                int value4 = androidx.core.view.x.a();
                androidx.core.view.B.a(windowInsetsController2, value4);
                return;
            }
            android.view.View view4 = this.mView;
            if (view4 == null) {
                androidx.core.view.A.a(windowInsetsController2, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item2);
                int value5 = androidx.core.view.x.a();
                androidx.core.view.B.a(windowInsetsController2, value5);
                return;
            }
            android.content.Context context2 = view4.getContext();
            Object object2 = context2.getSystemService("input_method");
            android.view.inputmethod.InputMethodManager inputMethodManager2 = (android.view.inputmethod.InputMethodManager) object2;
            android.view.View view5 = this.mView;
            android.os.IBinder iBinder2 = view5.getWindowToken();
            inputMethodManager2.hideSoftInputFromWindow(iBinder2, 0);
            androidx.core.view.A.a(windowInsetsController2, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item2);
            int value6 = androidx.core.view.x.a();
            androidx.core.view.B.a(windowInsetsController2, value6);
            return;
        }
        if (windowInsetsController == null) {
            super.hide();
            return;
        }
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean3 = new java.util.concurrent.atomic.AtomicBoolean(false);
        androidx.core.view.C item3 = new androidx.core.view.C(atomicBoolean3);
        androidx.core.view.z.a(windowInsetsController, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item3);
        boolean flag3 = atomicBoolean3.get();
        if (flag3) {
            androidx.core.view.A.a(windowInsetsController, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item3);
            int value7 = androidx.core.view.x.a();
            androidx.core.view.B.a(windowInsetsController, value7);
            return;
        }
        android.view.View view6 = this.mView;
        if (view6 == null) {
            androidx.core.view.A.a(windowInsetsController, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item3);
            int value8 = androidx.core.view.x.a();
            androidx.core.view.B.a(windowInsetsController, value8);
            return;
        }
        android.content.Context context3 = view6.getContext();
        Object object3 = context3.getSystemService("input_method");
        android.view.inputmethod.InputMethodManager inputMethodManager3 = (android.view.inputmethod.InputMethodManager) object3;
        android.view.View view7 = this.mView;
        android.os.IBinder iBinder3 = view7.getWindowToken();
        inputMethodManager3.hideSoftInputFromWindow(iBinder3, 0);
        androidx.core.view.A.a(windowInsetsController, (android.view.WindowInsetsController.OnControllableInsetsChangedListener) item3);
        int value9 = androidx.core.view.x.a();
        androidx.core.view.B.a(windowInsetsController, value9);
    }

    public void show() {
        android.view.View view = this.mView;
        if (view == null) {
            android.view.WindowInsetsController windowInsetsController = this.mWindowInsetsController;
            if (windowInsetsController == null) {
                android.view.View view2 = this.mView;
                if (view2 == null) {
                    if (0 == 0) {
                        super.show();
                        return;
                    }
                    int value = androidx.core.view.x.a();
                    androidx.core.view.y.a((android.view.WindowInsetsController) null, value);
                    return;
                }
                android.view.WindowInsetsController windowInsetsController2 = androidx.core.splashscreen.p.a(view2);
                if (windowInsetsController2 == null) {
                    super.show();
                    return;
                }
                int value2 = androidx.core.view.x.a();
                androidx.core.view.y.a(windowInsetsController2, value2);
                return;
            }
            if (windowInsetsController == null) {
                super.show();
                return;
            }
            int value3 = androidx.core.view.x.a();
            androidx.core.view.y.a(windowInsetsController, value3);
            return;
        }
        int value4 = android.os.Build.VERSION.SDK_INT;
        if (value4 >= 33) {
            android.view.WindowInsetsController windowInsetsController3 = this.mWindowInsetsController;
            if (windowInsetsController3 == null) {
                android.view.View view3 = this.mView;
                if (view3 == null) {
                    if (0 == 0) {
                        super.show();
                        return;
                    }
                    int value5 = androidx.core.view.x.a();
                    androidx.core.view.y.a((android.view.WindowInsetsController) null, value5);
                    return;
                }
                android.view.WindowInsetsController windowInsetsController4 = androidx.core.splashscreen.p.a(view3);
                if (windowInsetsController4 == null) {
                    super.show();
                    return;
                }
                int value6 = androidx.core.view.x.a();
                androidx.core.view.y.a(windowInsetsController4, value6);
                return;
            }
            if (windowInsetsController3 == null) {
                super.show();
                return;
            }
            int value7 = androidx.core.view.x.a();
            androidx.core.view.y.a(windowInsetsController3, value7);
            return;
        }
        android.content.Context context = view.getContext();
        Object object = context.getSystemService("input_method");
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
        inputMethodManager.isActive();
        android.view.WindowInsetsController windowInsetsController5 = this.mWindowInsetsController;
        if (windowInsetsController5 == null) {
            android.view.View view4 = this.mView;
            if (view4 == null) {
                if (0 == 0) {
                    super.show();
                    return;
                }
                int value8 = androidx.core.view.x.a();
                androidx.core.view.y.a((android.view.WindowInsetsController) null, value8);
                return;
            }
            android.view.WindowInsetsController windowInsetsController6 = androidx.core.splashscreen.p.a(view4);
            if (windowInsetsController6 == null) {
                super.show();
                return;
            }
            int value9 = androidx.core.view.x.a();
            androidx.core.view.y.a(windowInsetsController6, value9);
            return;
        }
        if (windowInsetsController5 == null) {
            super.show();
            return;
        }
        int value10 = androidx.core.view.x.a();
        androidx.core.view.y.a(windowInsetsController5, value10);
    }
}
