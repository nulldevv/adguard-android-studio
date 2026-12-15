package lowered.com.google.android.material.sidesheet;

/** SheetDialog.java (com.google.android.material.sidesheet.SheetDialog) */
public abstract class SheetDialog {
    public static int COORDINATOR_LAYOUT_ID;
    public static int TOUCH_OUTSIDE_ID;
    /** Lcom/google/android/material/sidesheet/Sheet; */
    public Object behavior;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    /** Landroid/widget/FrameLayout; */
    public Object container;
    public boolean dismissWithAnimation;
    /** Landroid/widget/FrameLayout; */
    public Object sheet;

    /** addSheetCancelOnHideCallback(Lcom/google/android/material/sidesheet/Sheet;)V */
    public abstract void addSheetCancelOnHideCallback(Object arg1);

    /** getBehaviorFromSheet(Landroid/widget/FrameLayout;)Lcom/google/android/material/sidesheet/Sheet; */
    public abstract Object getBehaviorFromSheet(Object arg1);

    /** getDialogId()I */
    public abstract int getDialogId();

    /** getLayoutResId()I */
    public abstract int getLayoutResId();

    /** getStateOnStart()I */
    public abstract int getStateOnStart();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$id.coordinator;
        api.com.google.android.material.sidesheet.SheetDialog.COORDINATOR_LAYOUT_ID = i0;
        i0 = api.com.google.android.material.R$id.touch_outside;
        api.com.google.android.material.sidesheet.SheetDialog.TOUCH_OUTSIDE_ID = i0;
        return;
    }

    /** <init>(Landroid/content/Context;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        arg2 = api.com.google.android.material.sidesheet.SheetDialog.getThemeResId(arg1, arg2, arg3, arg4);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$init(arg1, arg2);
        iA1 = 1;
        ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable = iA1;
        ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutside = iA1;
        ((api.androidx.appcompat.app.AppCompatDialog) self).supportRequestWindowFeature(iA1);
        return;
    }

    /** b(Lcom/google/android/material/sidesheet/SheetDialog;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) arg1).lambda$wrapInSheet$0(arg2);
        return;
    }

    /** ensureContainerAndBehavior()V */
    public static void ensureContainerAndBehavior(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).container;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.app.Dialog) self).getContext();
                    i1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getLayoutResId();
                    i2 = 0;
                    o2 = null;
                    o0 = api.android.view.View.inflate(o0, i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).container = o0;
                    i1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getDialogId();
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).sheet = o0;
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getBehaviorFromSheet(o0);
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).behavior = o0;
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).addSheetCancelOnHideCallback(o0);
                case 2:
                    return;
            }
        }
    }

    /** getContainer()Landroid/widget/FrameLayout; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).container;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).ensureContainerAndBehavior();
                case 2:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).container;
                    return o0;
            }
        }
    }

    /** getSheet()Landroid/widget/FrameLayout; */
    public static Object getSheet(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).sheet;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).ensureContainerAndBehavior();
                case 2:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).sheet;
                    return o0;
            }
        }
    }

    /** getThemeResId(Landroid/content/Context;III)I */
    public static int getThemeResId(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    oA1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) oA1).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i0 = 1;
                    iA0 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(arg3, oA1, i0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.android.util.TypedValue) oA1).resourceId;
                    block = 4; continue;
                case 3:
                    arg2 = arg4;
                case 4:
                    return arg2;
            }
        }
    }

    /** lambda$wrapInSheet$0(Landroid/view/View;)V */
    public static void lambda$wrapInSheet$0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.app.Dialog) self).isShowing();
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).shouldWindowCloseOnTouchOutside();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).cancel();
                case 4:
                    return;
            }
        }
    }

    /** shouldWindowCloseOnTouchOutside()Z */
    public static int shouldWindowCloseOnTouchOutside(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutsideSet;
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
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutside = i1;
                    ((api.android.content.res.TypedArray) o0).recycle();
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutsideSet = i2;
                case 2:
                    i0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutside;
                    return i0;
            }
        }
    }

    /** wrapInSheet(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View; */
    public static Object wrapInSheet(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).ensureContainerAndBehavior();
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getContainer();
                    i1 = api.com.google.android.material.sidesheet.SheetDialog.COORDINATOR_LAYOUT_ID;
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
                    oA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getSheet();
                    ((api.android.view.ViewGroup) oA1).removeAllViews();
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) oA1).addView(arg2);
                    block = 6; continue;
                case 5:
                    ((api.android.view.ViewGroup) oA1).addView(arg2, arg3);
                case 6:
                    arg1 = api.com.google.android.material.sidesheet.SheetDialog.TOUCH_OUTSIDE_ID;
                    oA1 = ((api.android.view.View) o0).findViewById(arg1);
                    arg2 = api.com.google.android.material.sidesheet.a.$allocate();
                    ((api.com.google.android.material.sidesheet.a) arg2).$init(self);
                    ((api.android.view.View) oA1).setOnClickListener(arg2);
                    oA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getSheet();
                    arg2 = api.com.google.android.material.sidesheet.SheetDialog$1.$allocate();
                    ((api.com.google.android.material.sidesheet.SheetDialog$1) arg2).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA1, arg2);
                    oA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).container;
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
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getBehavior();
                    i1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).dismissWithAnimation;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.sidesheet.Sheet) o0).getState();
                    i2 = 5;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.sidesheet.Sheet) o0).setState(i2);
                    block = 5; continue;
                case 4:
                    ((api.android.app.Dialog) self).$parent$cancel();
                case 5:
                    return;
            }
        }
    }

    /** getBehavior()Lcom/google/android/material/sidesheet/Sheet; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).behavior;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).ensureContainerAndBehavior();
                case 2:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).behavior;
                    return o0;
            }
        }
    }

    /** isDismissWithSheetAnimationEnabled()Z */
    public static int isDismissWithSheetAnimationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).dismissWithAnimation;
        return i0;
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

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.ComponentDialog) self).onStart();
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).behavior;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.sidesheet.Sheet) o0).getState();
                    i1 = 5;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).behavior;
                    i1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).getStateOnStart();
                    ((api.com.google.android.material.sidesheet.Sheet) o0).setState(i1);
                case 3:
                    return;
            }
        }
    }

    /** setCancelable(Z)V */
    public static void setCancelable(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Dialog) self).$parent$setCancelable(arg1);
                    i0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable = arg1;
                case 2:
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
                    i1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).cancelable = i0;
                case 3:
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutside = arg1;
                    ((api.com.google.android.material.sidesheet.SheetDialog) self).canceledOnTouchOutsideSet = i0;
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
        oA1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).wrapInSheet(arg1, o0, o0);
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
        arg1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).wrapInSheet(i0, arg1, o1);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.google.android.material.sidesheet.SheetDialog) self).wrapInSheet(i0, arg1, arg2);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setDismissWithSheetAnimationEnabled(Z)V */
    public static void setDismissWithSheetAnimationEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).dismissWithAnimation = arg1;
        return;
    }
}
