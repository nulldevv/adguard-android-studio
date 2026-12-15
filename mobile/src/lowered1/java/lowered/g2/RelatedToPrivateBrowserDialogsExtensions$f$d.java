package lowered.g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt (g2.b$f$d) */
public final class RelatedToPrivateBrowserDialogsExtensions$f$d {
    public String e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;

    /** <init>(Ljava/lang/String;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d) self).e = arg1;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Ljava/lang/String;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$field";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA3 = (arg3 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = "";
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setText(arg1);
                    iA0 = api.e.l.Ns;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setHint(iA0);
                    arg1 = api.g2.InputExtensions$f$d$a.$allocate();
                    ((api.g2.InputExtensions$f$d$a) arg1).$init(arg2);
                    ((api.p5.Edit) arg3).k(arg1);
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d) self).e;
        o1 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d) self).i;
        o2 = api.g2.q.$allocate();
        ((api.g2.q) o2).$init(o0, o1);
        ((api.D4.ViewConfiguration$s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f$d) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
