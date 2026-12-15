package lowered.com.google.android.material.bottomsheet;

/** BottomSheetDialog.java (com.google.android.material.bottomsheet.BottomSheetDialog) */
public final class BottomSheetDialog {
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public Object behavior;
    /** Landroid/widget/FrameLayout; */
    public Object bottomSheet;
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback; */
    public Object bottomSheetCallback;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    /** Landroid/widget/FrameLayout; */
    public Object container;
    /** Landroidx/coordinatorlayout/widget/CoordinatorLayout; */
    public Object coordinator;
    public boolean dismissWithAnimation;
    /** Lcom/google/android/material/bottomsheet/BottomSheetDialog$EdgeToEdgeCallback; */
    public Object edgeToEdgeCallback;
    public boolean edgeToEdgeEnabled;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).$init(arg1, i0);
        arg1 = ((api.android.app.Dialog) self).getContext();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        i1 = api.com.google.android.material.R$attr.enableEdgeToEdge;
        o1 = new int[] {i1};
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(o1);
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i0, i0);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        arg2 = api.com.google.android.material.bottomsheet.BottomSheetDialog.getThemeResId(arg1, arg2);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$init(arg1, arg2);
        iA1 = 1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable = iA1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutside = iA1;
        oA2 = api.com.google.android.material.bottomsheet.BottomSheetDialog$5.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog$5) oA2).$init(self);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheetCallback = oA2;
        ((api.androidx.appcompat.app.AppCompatDialog) self).supportRequestWindowFeature(iA1);
        arg1 = ((api.android.app.Dialog) self).getContext();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        arg2 = api.com.google.android.material.R$attr.enableEdgeToEdge;
        oA2 = new int[] {arg2};
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(oA2);
        arg2 = 0;
        oA2 = null;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, arg2);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        ((api.androidx.appcompat.app.AppCompatDialog) self).$init(arg1, arg2, arg3);
        iA1 = 1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable = iA1;
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutside = iA1;
        arg3 = api.com.google.android.material.bottomsheet.BottomSheetDialog$5.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog$5) arg3).$init(self);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheetCallback = arg3;
        ((api.androidx.appcompat.app.AppCompatDialog) self).supportRequestWindowFeature(iA1);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable = arg2;
        arg1 = ((api.android.app.Dialog) self).getContext();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        arg2 = api.com.google.android.material.R$attr.enableEdgeToEdge;
        oA2 = new int[] {arg2};
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(oA2);
        arg2 = 0;
        oA2 = null;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, arg2);
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled = iA1;
        return;
    }

    /** access$000(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)Lcom/google/android/material/bottomsheet/BottomSheetDialog$EdgeToEdgeCallback; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).edgeToEdgeCallback;
        return arg1;
    }

    /** access$002(Lcom/google/android/material/bottomsheet/BottomSheetDialog;Lcom/google/android/material/bottomsheet/BottomSheetDialog$EdgeToEdgeCallback;)Lcom/google/android/material/bottomsheet/BottomSheetDialog$EdgeToEdgeCallback; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).edgeToEdgeCallback = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).behavior;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)Landroid/widget/FrameLayout; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).bottomSheet;
        return arg1;
    }

    /** ensureContainerAndBehavior()Landroid/widget/FrameLayout; */
    public static Object ensureContainerAndBehavior(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.app.Dialog) self).getContext();
                    i1 = api.com.google.android.material.R$layout.design_bottom_sheet_dialog;
                    i2 = 0;
                    o2 = null;
                    o0 = api.android.view.View.inflate(o0, i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container = o0;
                    i1 = api.com.google.android.material.R$id.coordinator;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).coordinator = o0;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    i1 = api.com.google.android.material.R$id.design_bottom_sheet;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet = o0;
                    o0 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.from(o0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior = o0;
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheetCallback;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).addBottomSheetCallback(o1);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setHideable(i1);
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    return o0;
            }
        }
    }

    /** getThemeResId(Landroid/content/Context;I)I */
    public static int getThemeResId(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    oA1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) oA1).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i0 = api.com.google.android.material.R$attr.bottomSheetDialogTheme;
                    i1 = 1;
                    iA0 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i0, oA1, i1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.android.util.TypedValue) oA1).resourceId;
                    block = 4; continue;
                case 3:
                    arg2 = api.com.google.android.material.R$style.Theme_Design_Light_BottomSheetDialog;
                case 4:
                    return arg2;
            }
        }
    }

    /** setLightStatusBar(Landroid/view/View;Z)V */
    public static void setLightStatusBar(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getSystemUiVisibility();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0 | 8192;
                    block = 3; continue;
                case 2:
                    arg2 = i0 & -8193;
                case 3:
                    ((api.android.view.View) arg1).setSystemUiVisibility(arg2);
                    return;
            }
        }
    }

    /** wrapInBottomSheet(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View; */
    public static Object wrapInBottomSheet(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).ensureContainerAndBehavior();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    i1 = api.com.google.android.material.R$id.coordinator;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.android.app.Dialog) self).getLayoutInflater();
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.android.view.LayoutInflater) arg2).inflate(arg1, o0, i1);
                case 3:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    o1 = api.com.google.android.material.bottomsheet.BottomSheetDialog$1.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$1) o1).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(oA1, o1);
                case 5:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    ((api.android.view.ViewGroup) oA1).removeAllViews();
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    ((api.android.view.ViewGroup) oA1).addView(arg2);
                    block = 8; continue;
                case 7:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    ((api.android.view.ViewGroup) oA1).addView(arg2, arg3);
                case 8:
                    arg1 = api.com.google.android.material.R$id.touch_outside;
                    oA1 = ((api.android.view.View) o0).findViewById(arg1);
                    arg2 = api.com.google.android.material.bottomsheet.BottomSheetDialog$2.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$2) arg2).$init(self);
                    ((api.android.view.View) oA1).setOnClickListener(arg2);
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    arg2 = api.com.google.android.material.bottomsheet.BottomSheetDialog$3.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$3) arg2).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA1, arg2);
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheet;
                    arg2 = api.com.google.android.material.bottomsheet.BottomSheetDialog$4.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$4) arg2).$init(self);
                    ((api.android.view.View) oA1).setOnTouchListener(arg2);
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    return oA1;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).getBehavior();
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).dismissWithAnimation;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).getState();
                    i2 = 5;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setState(i2);
                    block = 5; continue;
                case 4:
                    ((api.android.app.Dialog) self).$parent$cancel();
                case 5:
                    return;
            }
        }
    }

    /** getBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).ensureContainerAndBehavior();
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    return o0;
            }
        }
    }

    /** getDismissWithAnimation()Z */
    public static int getDismissWithAnimation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).dismissWithAnimation;
        return i0;
    }

    /** getEdgeToEdgeEnabled()Z */
    public static int getEdgeToEdgeEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Dialog) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.app.Dialog) self).getWindow();
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeEnabled;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.android.view.Window) o0).getNavigationBarColor();
                    i1 = api.android.graphics.Color.alpha(i1);
                    i3 = 255;
                    if (i1 >= i3) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).container;
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    i4 = i1 ^ 1;
                    ((api.android.view.View) o3).setFitsSystemWindows(i4);
                case 7:
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).coordinator;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    i4 = i1 ^ 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o3).setFitsSystemWindows(i4);
                case 9:
                    i1 = i1 ^ i2;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(o0, i1);
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeCallback;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback) o1).setWindow(o0);
                case 11:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$onCreate(arg1);
                    arg1 = ((api.android.app.Dialog) self).getWindow();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.Window) arg1).setStatusBarColor(i0);
                    i0 = -2147483648;
                    ((api.android.view.Window) arg1).addFlags(i0);
                    i0 = -1;
                    ((api.android.view.Window) arg1).setLayout(i0, i0);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).edgeToEdgeCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback) o0).setWindow(o1);
                case 2:
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.ComponentDialog) self).onStart();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).getState();
                    i1 = 5;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    i1 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setState(i1);
                case 3:
                    return;
            }
        }
    }

    /** removeDefaultCallback()V */
    public static void removeDefaultCallback(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
        o1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).bottomSheetCallback;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).removeBottomSheetCallback(o1);
        return;
    }

    /** setCancelable(Z)V */
    public static void setCancelable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Dialog) self).$parent$setCancelable(arg1);
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable = arg1;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).behavior;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) o0).setHideable(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setCanceledOnTouchOutside(Z)V */
    public static void setCanceledOnTouchOutside(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Dialog) self).$parent$setCanceledOnTouchOutside(arg1);
                    i0 = 1;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).cancelable = i0;
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutside = arg1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutsideSet = i0;
                    return;
            }
        }
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).wrapInBottomSheet(arg1, o0, o0);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setContentView(oA1);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).wrapInBottomSheet(i0, arg1, o1);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).wrapInBottomSheet(i0, arg1, arg2);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setDismissWithAnimation(Z)V */
    public static void setDismissWithAnimation(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).dismissWithAnimation = arg1;
        return;
    }

    /** shouldWindowCloseOnTouchOutside()Z */
    public static int shouldWindowCloseOnTouchOutside(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutsideSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.app.Dialog) self).getContext();
                    i1 = 0x101035b;
                    o1 = new int[] {i1};
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutside = i1;
                    ((api.android.content.res.TypedArray) o0).recycle();
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutsideSet = i2;
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) self).canceledOnTouchOutside;
                    return i0;
            }
        }
    }
}
