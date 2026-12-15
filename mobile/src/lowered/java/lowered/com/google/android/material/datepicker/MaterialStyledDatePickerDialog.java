package lowered.com.google.android.material.datepicker;

/** MaterialStyledDatePickerDialog.java (com.google.android.material.datepicker.MaterialStyledDatePickerDialog) */
public final class MaterialStyledDatePickerDialog {
    public static final int DEF_STYLE_ATTR = 16843612;
    public static int DEF_STYLE_RES;
    /** Landroid/graphics/drawable/Drawable; */
    public Object background;
    /** Landroid/graphics/Rect; */
    public Object backgroundInsets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.MaterialAlertDialog_MaterialComponents_Picker_Date_Spinner;
        api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = -1;
        i6 = -1;
        i3 = 0;
        o3 = null;
        i4 = -1;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) o0).$init(o1, i2, o3, i4, i5, i6);
        return;
    }

    /** <init>(Landroid/content/Context;ILandroid/app/DatePickerDialog$OnDateSetListener;III)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA2 = null, oA4 = null, oA5 = null;
        int iA3 = 0;
        ((api.android.app.DatePickerDialog) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
        arg1 = ((api.android.app.Dialog) self).getContext();
        oA2 = ((api.android.app.Dialog) self).getContext();
        iA3 = api.com.google.android.material.R$attr.colorSurface;
        oA4 = ((api.java.lang.Object) self).$getClass();
        oA4 = ((api.java.lang.Class) oA4).getCanonicalName();
        arg2 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(oA2, iA3, oA4);
        arg3 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        arg4 = api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog.DEF_STYLE_RES;
        arg5 = 0;
        oA5 = null;
        arg6 = 0x101035c;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg3).$init(arg1, oA5, arg6, arg4);
        oA2 = api.android.content.res.ColorStateList.valueOf(arg2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg3).setFillColor(oA2);
        arg1 = api.com.google.android.material.dialog.MaterialDialogs.getDialogBackgroundInsets(arg1, arg6, arg4);
        ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) self).backgroundInsets = arg1;
        arg1 = api.com.google.android.material.dialog.MaterialDialogs.insetDrawable(arg3, arg1);
        ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) self).background = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/app/DatePickerDialog$OnDateSetListener;III)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        i2 = 0;
        o2 = null;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        i6 = arg5;
        ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) o0).$init(o1, i2, o3, i4, i5, i6);
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.app.Dialog) self).$parent$onCreate(arg1);
        arg1 = ((api.android.app.Dialog) self).getWindow();
        o0 = ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) self).background;
        ((api.android.view.Window) arg1).setBackgroundDrawable(o0);
        arg1 = ((api.android.app.Dialog) self).getWindow();
        arg1 = ((api.android.view.Window) arg1).getDecorView();
        o0 = api.com.google.android.material.dialog.InsetDialogOnTouchListener.$allocate();
        o1 = ((api.com.google.android.material.datepicker.MaterialStyledDatePickerDialog) self).backgroundInsets;
        ((api.com.google.android.material.dialog.InsetDialogOnTouchListener) o0).$init(self, o1);
        ((api.android.view.View) arg1).setOnTouchListener(o0);
        return;
    }
}
