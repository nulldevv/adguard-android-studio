package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppCompatDialog */
public final class AppCompatDialog {
    /** Landroidx/appcompat/app/AppCompatDelegate; */
    public Object mDelegate;
    /** Landroidx/core/view/KeyEventDispatcher$Component; */
    public Object mKeyDispatcher;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AppCompatDialog) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = api.androidx.appcompat.app.AppCompatDialog.getThemeResId(arg1, arg2);
        ((api.androidx.activity.ComponentDialog) self).$init(arg1, i0);
        o0 = api.androidx.appcompat.app.j.$allocate();
        ((api.androidx.appcompat.app.j) o0).$init(self);
        ((api.androidx.appcompat.app.AppCompatDialog) self).mKeyDispatcher = o0;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        iA1 = api.androidx.appcompat.app.AppCompatDialog.getThemeResId(arg1, arg2);
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setTheme(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onCreate(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;ZLandroid/content/DialogInterface$OnCancelListener;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.activity.ComponentDialog) self).$init(arg1);
        arg1 = api.androidx.appcompat.app.j.$allocate();
        ((api.androidx.appcompat.app.j) arg1).$init(self);
        ((api.androidx.appcompat.app.AppCompatDialog) self).mKeyDispatcher = arg1;
        ((api.android.app.Dialog) self).setCancelable(arg2);
        ((api.android.app.Dialog) self).setOnCancelListener(arg3);
        return;
    }

    /** getThemeResId(Landroid/content/Context;I)I */
    public static int getThemeResId(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) oA1).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i0 = api.androidx.appcompat.R$attr.dialogTheme;
                    i1 = 1;
                    ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i0, oA1, i1);
                    arg2 = ((api.android.util.TypedValue) oA1).resourceId;
                case 2:
                    return arg2;
            }
        }
    }

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addContentView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).addContentView(arg1, arg2);
        return;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Dialog) self).$parent$dismiss();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onDestroy();
        return;
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.android.app.Dialog) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        o1 = ((api.androidx.appcompat.app.AppCompatDialog) self).mKeyDispatcher;
        iA1 = api.androidx.core.view.KeyEventDispatcher.dispatchKeyEvent(o1, o0, self, arg1);
        return iA1;
    }

    /** findViewById(I)Landroid/view/View; */
    public static Object findViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        oA1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).findViewById(arg1);
        return oA1;
    }

    /** getDelegate()Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).mDelegate;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.create$2(self, self);
                    ((api.androidx.appcompat.app.AppCompatDialog) self).mDelegate = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).mDelegate;
                    return o0;
            }
        }
    }

    /** getSupportActionBar()Landroidx/appcompat/app/ActionBar; */
    public static Object getSupportActionBar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).getSupportActionBar();
        return o0;
    }

    /** invalidateOptionsMenu()V */
    public static void invalidateOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).invalidateOptionsMenu();
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).installViewFactory();
        ((api.androidx.activity.ComponentDialog) self).$parent$onCreate(arg1);
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onCreate(arg1);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentDialog) self).$parent$onStop();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onStop();
        return;
    }

    /** onSupportActionModeFinished(Landroidx/appcompat/view/ActionMode;)V */
    public static void onSupportActionModeFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSupportActionModeStarted(Landroidx/appcompat/view/ActionMode;)V */
    public static void onSupportActionModeStarted(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onWindowStartingSupportActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object onWindowStartingSupportActionMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentDialog) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1, arg2);
        return;
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        ((api.android.app.Dialog) self).$parent$setTitle(arg1);
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        o1 = ((api.android.app.Dialog) self).getContext();
        oA1 = ((api.android.content.Context) o1).getString(arg1);
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setTitle(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.app.Dialog) self).$parent$setTitle(arg1);
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setTitle(arg1);
        return;
    }

    /** superDispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int superDispatchKeyEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.app.Dialog) self).$parent$dispatchKeyEvent(arg1);
        return iA1;
    }

    /** supportRequestWindowFeature(I)Z */
    public static int supportRequestWindowFeature(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDialog) self).getDelegate();
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).requestWindowFeature(arg1);
        return arg1;
    }
}
