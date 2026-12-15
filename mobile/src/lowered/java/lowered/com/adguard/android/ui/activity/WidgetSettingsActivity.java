package lowered.com.adguard.android.ui.activity;

/** WidgetSettingsActivity.kt (com.adguard.android.ui.activity.WidgetSettingsActivity) */
public final class WidgetSettingsActivity {
    /** Le7/g; */
    public Object widgetManager;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.T4.SymbioticActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).widgetManager = o0;
        return;
    }

    /** I(Lcom/adguard/android/ui/activity/WidgetSettingsActivity;ILcom/adguard/android/ui/activity/WidgetSettingsActivity$a;Landroid/view/View;)V */
    public static void I(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.activity.WidgetSettingsActivity.J(arg1, arg2, arg3, arg4);
        return;
    }

    /** J(Lcom/adguard/android/ui/activity/WidgetSettingsActivity;ILcom/adguard/android/ui/activity/WidgetSettingsActivity$a;Landroid/view/View;)V */
    public static void J(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$watcher";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg4 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$b.$allocate();
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity$b) arg4).$init(arg3);
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) arg1).M(arg2, arg4);
        return;
    }

    /** K()Lm1/b; */
    public static Object getWidgetManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).widgetManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m1.WidgetManager.class);
        return o0;
    }

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.e.b.b;
                    i3 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(i0);
                    return i3;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** M(ILt7/a;)V */
    public static void M(Object self, int widgetId, Object alpha) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        o0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).getWidgetManager();
        alpha = ((api.t7.Functions$a) alpha).invoke();
        alpha = bridge.Runtime.cast(alpha, api.java.lang.Number.class);
        iA2 = ((api.java.lang.Number) alpha).intValue();
        ((api.m1.WidgetManager) o0).m(widgetId, iA2);
        alpha = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).getWidgetManager();
        ((api.m1.WidgetManager) alpha).v();
        alpha = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) alpha).$init();
        o0 = "appWidgetId";
        oA1 = ((api.android.content.Intent) alpha).putExtra(o0, widgetId);
        iA2 = -1;
        ((api.android.app.Activity) self).setResult(iA2, oA1);
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    iA1 = 0;
                    savedInstanceState = null;
                    ((api.android.app.Activity) self).setResult(iA1);
                    i0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).L();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                case 2:
                    i0 = api.e.g.i;
                    ((api.T4.SymbioticActivity) self).setContentView(i0);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = "appWidgetId";
                    iA1 = ((api.android.content.Intent) o0).getIntExtra(o1, iA1);
                    savedInstanceState = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) savedInstanceState).intValue();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    savedInstanceState = null;
                case 6:
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) savedInstanceState).intValue();
                    o0 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$a.$allocate();
                    i1 = api.e.f.D8;
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.activity.WidgetSettingsActivity$a) o0).$init(o1);
                    i1 = api.e.f.C8;
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.SeekBar.class);
                    ((api.android.widget.SeekBar) o1).setOnSeekBarChangeListener(o0);
                    i1 = api.e.f.a7;
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    o2 = api.N1.u.$allocate();
                    ((api.N1.u) o2).$init(self, iA1, o0);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                    return;
                case 8:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }
}
