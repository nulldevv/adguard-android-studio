package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.x$h$a) */
public final class RelatedToImportExportSettingsExtensions$h$a {
    /** Lb2/p0; */
    public Object e;

    /** <init>(Lb2/p0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$h$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lb2/p0;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.b2.RelatedToImportExportSettingsExtensions$h$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lb2/p0;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$warningStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    iA2 = api.e.f.V5;
                    arg2 = ((api.android.view.View) arg2).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    arg3 = api.b2.RelatedToImportExportSettingsExtensions$h$a$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) arg3)[iA0];
                    iA2 = 1;
                    if (iA0 == iA2) { block = 5; continue; }
                case 2:
                    iA2 = 2;
                    if (iA0 == iA2) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    iA0 = api.e.e.S1;
                    ((api.android.widget.ImageView) arg2).setImageResource(iA0);
                    block = 6; continue;
                case 5:
                    iA0 = api.e.e.e1;
                    ((api.android.widget.ImageView) arg2).setImageResource(iA0);
                case 6:
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$this$preview";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.b2.RelatedToImportExportSettingsExtensions$h$a) self).e;
        o1 = api.b2.i0.$allocate();
        ((api.b2.i0) o1).$init(o0);
        ((api.D4.ViewConfiguration$s) arg1).a(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$h$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
