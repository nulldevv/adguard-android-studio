package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$b$b$a) */
public final class RelatedToLicenseExtensions$b$b$a {
    /** Lw2/i$b$b$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.w2.RelatedToLicenseExtensions$b$b$a.$allocate();
        ((api.w2.RelatedToLicenseExtensions$b$b$a) o0).$init();
        api.w2.RelatedToLicenseExtensions$b$b$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.w2.RelatedToLicenseExtensions$b$b$a.c(arg1, arg2);
        return;
    }

    /** c(Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        iA1 = api.e.f.X5;
        arg1 = ((api.android.view.View) arg1).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
        iA1 = api.e.e.V;
        ((api.android.widget.ImageView) arg1).setImageResource(iA1);
        return;
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$this$preview";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.w2.m.$allocate();
        ((api.w2.m) o0).$init();
        ((api.E4.ActViewConfiguration$e) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.w2.RelatedToLicenseExtensions$b$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
