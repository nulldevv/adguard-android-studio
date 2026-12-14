package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.WidgetSettingsActivity */
public final class WidgetSettingsActivity {
    /** Le7/g; */
    public Object q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.T4.d) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).q = o0;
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
        api.kotlin.jvm.internal.p.g(arg1, arg4);
        arg4 = "$watcher";
        api.kotlin.jvm.internal.p.g(arg3, arg4);
        arg4 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$b.$allocate();
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity$b) arg4).$init(arg3);
        ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) arg1).M(arg2, arg4);
        return;
    }

    /** K()Lm1/b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m1.b.class);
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
    public static void M(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        o0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).K();
        arg2 = ((api.t7.a) arg2).invoke();
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA2 = ((api.java.lang.Number) arg2).intValue();
        ((api.m1.b) o0).m(arg1, iA2);
        arg2 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).K();
        ((api.m1.b) arg2).v();
        arg2 = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) arg2).$init();
        o0 = "appWidgetId";
        oA1 = ((api.android.content.Intent) arg2).putExtra(o0, arg1);
        iA2 = -1;
        ((api.android.app.Activity) self).setResult(iA2, oA1);
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.d) self).$parent$r(arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.app.Activity) self).setResult(iA1);
                    i0 = ((api.com.adguard.android.ui.activity.WidgetSettingsActivity) self).L();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                case 2:
                    i0 = api.e.g.i;
                    ((api.T4.d) self).setContentView(i0);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = "appWidgetId";
                    iA1 = ((api.android.content.Intent) o0).getIntExtra(o1, iA1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) arg1).intValue();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    o0 = api.com.adguard.android.ui.activity.WidgetSettingsActivity$a.$allocate();
                    i1 = api.e.f.D8;
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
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
