package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AlertDialog */
public final class AlertDialog {
    public static final int LAYOUT_HINT_NONE = 0;
    public static final int LAYOUT_HINT_SIDE = 1;
    /** Landroidx/appcompat/app/AlertController; */
    public Object mAlert;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertDialog) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        arg2 = api.androidx.appcompat.app.AlertDialog.resolveDialogTheme(arg1, arg2);
        ((api.androidx.appcompat.app.AppCompatDialog) self).$init(arg1, arg2);
        arg1 = api.androidx.appcompat.app.AlertController.$allocate();
        oA2 = ((api.android.app.Dialog) self).getContext();
        o0 = ((api.android.app.Dialog) self).getWindow();
        ((api.androidx.appcompat.app.AlertController) arg1).$init(oA2, self, o0);
        ((api.androidx.appcompat.app.AlertDialog) self).mAlert = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertDialog) self).$init(arg1, i0);
        ((api.android.app.Dialog) self).setCancelable(arg2);
        ((api.android.app.Dialog) self).setOnCancelListener(arg3);
        return;
    }

    /** resolveDialogTheme(Landroid/content/Context;I)I */
    public static int resolveDialogTheme(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 >>> 24;
                    i0 = i0 & 255;
                    i1 = 1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    oA1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) oA1).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i0 = api.androidx.appcompat.R$attr.alertDialogTheme;
                    ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i0, oA1, i1);
                    iA0 = ((api.android.util.TypedValue) oA1).resourceId;
                    return iA0;
            }
        }
    }

    /** getButton(I)Landroid/widget/Button; */
    public static Object getButton(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        oA1 = ((api.androidx.appcompat.app.AlertController) o0).getButton(arg1);
        return oA1;
    }

    /** getListView()Landroid/widget/ListView; */
    public static Object getListView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        o0 = ((api.androidx.appcompat.app.AlertController) o0).getListView();
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$onCreate(arg1);
        arg1 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) arg1).installContent();
        return;
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
                    i0 = ((api.androidx.appcompat.app.AlertController) o0).onKeyDown(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.android.app.Dialog) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
                    i0 = ((api.androidx.appcompat.app.AlertController) o0).onKeyUp(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.android.app.Dialog) self).$parent$onKeyUp(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** setButton(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V */
    public static void setButton(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i1 = arg1;
        o2 = arg2;
        o3 = arg3;
        ((api.androidx.appcompat.app.AlertController) o0).setButton(i1, o2, o3, o4, o5);
        return;
    }

    /** setButton(ILjava/lang/CharSequence;Landroid/graphics/drawable/Drawable;Landroid/content/DialogInterface$OnClickListener;)V */
    public static void setButton$2(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        i4 = 0;
        o4 = null;
        i1 = arg1;
        o2 = arg2;
        o3 = arg4;
        o5 = arg3;
        ((api.androidx.appcompat.app.AlertController) o0).setButton(i1, o2, o3, o4, o5);
        return;
    }

    /** setButton(ILjava/lang/CharSequence;Landroid/os/Message;)V */
    public static void setButton$3(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i1 = arg1;
        o2 = arg2;
        o4 = arg3;
        ((api.androidx.appcompat.app.AlertController) o0).setButton(i1, o2, o3, o4, o5);
        return;
    }

    /** setButtonPanelLayoutHint(I)V */
    public static void setButtonPanelLayoutHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setButtonPanelLayoutHint(arg1);
        return;
    }

    /** setCustomTitle(Landroid/view/View;)V */
    public static void setCustomTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setCustomTitle(arg1);
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setIcon(arg1);
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setIcon(arg1);
        return;
    }

    /** setIconAttribute(I)V */
    public static void setIconAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        o0 = api.android.util.TypedValue.$allocate();
        ((api.android.util.TypedValue) o0).$init();
        o1 = ((api.android.app.Dialog) self).getContext();
        o1 = ((api.android.content.Context) o1).getTheme();
        i2 = 1;
        ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg1, o0, i2);
        oA1 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        i0 = ((api.android.util.TypedValue) o0).resourceId;
        ((api.androidx.appcompat.app.AlertController) oA1).setIcon(i0);
        return;
    }

    /** setMessage(Ljava/lang/CharSequence;)V */
    public static void setMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setMessage(arg1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.app.AppCompatDialog) self).$parent$setTitle(arg1);
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setTitle(arg1);
        return;
    }

    /** setView(Landroid/view/View;)V */
    public static void setView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        ((api.androidx.appcompat.app.AlertController) o0).setView(arg1);
        return;
    }

    /** setView(Landroid/view/View;IIII)V */
    public static void setView$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog) self).mAlert;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        ((api.androidx.appcompat.app.AlertController) o0).setView(o1, i2, i3, i4, i5);
        return;
    }
}
