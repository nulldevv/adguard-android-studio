package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$e) */
public final class RelatedToImportExportSettingsExtensions$e {
    /** Ly4/p; */
    public Object e;
    /** LC5/c; */
    public Object i;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object j;
    /** Lt7/a; */
    public Object k;

    /** <init>(Ly4/p;LC5/c;Landroidx/recyclerview/widget/RecyclerView;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$e) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$e) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$e) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$e) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$e) self).e;
                    i0 = (arg1 instanceof api.androidx.activity.ComponentActivity ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.activity.ComponentActivity.class);
                    i0 = api.i3.f.y;
                    arg1 = ((api.android.app.Activity) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.LinearLayout.class);
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    i2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 8; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i3 = i1;
                case 11:
                    if (i3 >= i2) { block = 15; continue; }
                case 12:
                    o4 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    i5 = (o4 instanceof api.android.widget.Button ? 1 : 0);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 15:
                    o4 = o0;
                case 16:
                    o4 = bridge.Runtime.cast(o4, api.android.widget.Button.class);
                    if (o4 != null) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i3 = i1;
                case 19:
                    if (i3 >= i2) { block = 23; continue; }
                case 20:
                    o5 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    i6 = (o5 instanceof api.android.widget.ProgressBar ? 1 : 0);
                    if (i6 == 0) { block = 22; continue; }
                case 21:
                    o0 = o5;
                    block = 23; continue;
                case 22:
                    i3 = i3 + 1;
                    block = 19; continue;
                case 23:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ProgressBar.class);
                    if (o0 != null) { block = 25; continue; }
                case 24:
                    return;
                case 25:
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$e) self).i;
                    o2 = api.b2.RelatedToImportExportSettingsExtensions$r.$allocate();
                    o3 = ((api.b2.RelatedToImportExportSettingsExtensions$e) self).j;
                    ((api.b2.RelatedToImportExportSettingsExtensions$r) o2).$init(o0, o4, o3);
                    ((api.C5.WeakHolder) arg1).b(o2);
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$e) self).k;
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i1 = 8;
                case 28:
                    ((api.android.view.View) o0).setVisibility(i1);
                    iA1 = iA1 ^ 1;
                    ((api.android.view.View) o4).setEnabled(iA1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$e) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
