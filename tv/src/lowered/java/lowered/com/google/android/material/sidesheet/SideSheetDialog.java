package lowered.com.google.android.material.sidesheet;

/** com.google.android.material.sidesheet.SideSheetDialog */
public final class SideSheetDialog {
    public static int SIDE_SHEET_DIALOG_DEFAULT_THEME_RES;
    public static int SIDE_SHEET_DIALOG_THEME_ATTR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.sideSheetDialogTheme;
        api.com.google.android.material.sidesheet.SideSheetDialog.SIDE_SHEET_DIALOG_THEME_ATTR = i0;
        i0 = api.com.google.android.material.R$style.Theme_Material3_Light_SideSheetDialog;
        api.com.google.android.material.sidesheet.SideSheetDialog.SIDE_SHEET_DIALOG_DEFAULT_THEME_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.sidesheet.SideSheetDialog) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.sidesheet.SideSheetDialog.SIDE_SHEET_DIALOG_THEME_ATTR;
        i1 = api.com.google.android.material.sidesheet.SideSheetDialog.SIDE_SHEET_DIALOG_DEFAULT_THEME_RES;
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$init(arg1, arg2, i0, i1);
        return;
    }

    /** addSheetCancelOnHideCallback(Lcom/google/android/material/sidesheet/Sheet;)V */
    public static void addSheetCancelOnHideCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.sidesheet.SideSheetDialog$1.$allocate();
        ((api.com.google.android.material.sidesheet.SideSheetDialog$1) o0).$init(self);
        ((api.com.google.android.material.sidesheet.Sheet) arg1).addCallback(o0);
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$cancel();
        return;
    }

    /** getBehavior()Lcom/google/android/material/sidesheet/Sheet; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetDialog) self).getBehavior();
        return o0;
    }

    /** getBehavior()Lcom/google/android/material/sidesheet/SideSheetBehavior; */
    public static Object getBehavior$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$getBehavior();
                    i1 = (o0 instanceof api.com.google.android.material.sidesheet.SideSheetBehavior ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.sidesheet.SideSheetBehavior.class);
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The view is not associated with SideSheetBehavior";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getBehaviorFromSheet(Landroid/widget/FrameLayout;)Lcom/google/android/material/sidesheet/Sheet; */
    public static Object getBehaviorFromSheet(Object self, Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.sidesheet.SideSheetBehavior.from(arg1);
        return arg1;
    }

    /** getDialogId()I */
    public static int getDialogId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$id.m3_side_sheet;
        return i0;
    }

    /** getLayoutResId()I */
    public static int getLayoutResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$layout.m3_side_sheet_dialog;
        return i0;
    }

    /** getStateOnStart()I */
    public static int getStateOnStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = 3;
        return i0;
    }

    /** isDismissWithSheetAnimationEnabled()Z */
    public static int isDismissWithSheetAnimationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$isDismissWithSheetAnimationEnabled();
        return i0;
    }

    /** setCancelable(Z)V */
    public static void setCancelable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setCancelable(arg1);
        return;
    }

    /** setCanceledOnTouchOutside(Z)V */
    public static void setCanceledOnTouchOutside(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setCanceledOnTouchOutside(arg1);
        return;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setContentView(arg1, arg2);
        return;
    }

    /** setDismissWithSheetAnimationEnabled(Z)V */
    public static void setDismissWithSheetAnimationEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SheetDialog) self).$parent$setDismissWithSheetAnimationEnabled(arg1);
        return;
    }
}
