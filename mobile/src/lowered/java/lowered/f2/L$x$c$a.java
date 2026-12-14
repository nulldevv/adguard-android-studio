package lowered.f2;

/** f2.L$x$c$a */
public final class L$x$c$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.L$x$c$a) self).e = arg1;
        ((api.f2.L$x$c$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.L$x$c$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$iconView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    iA3 = api.e.f.V5;
                    arg3 = ((api.android.view.View) arg3).findViewById(iA3);
                    ((api.kotlin.jvm.internal.G) arg1).e = arg3;
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.ImageView.class);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.ImageView) arg3).setImageDrawable(arg2);
                case 2:
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$preview";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.f2.L$x$c$a) self).e;
        o1 = ((api.f2.L$x$c$a) self).i;
        o2 = api.f2.b0.$allocate();
        ((api.f2.b0) o2).$init(o0, o1);
        ((api.E4.e) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.e.class);
        ((api.f2.L$x$c$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
