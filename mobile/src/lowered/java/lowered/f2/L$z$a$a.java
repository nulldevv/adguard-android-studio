package lowered.f2;

/** f2.L$z$a$a */
public final class L$z$a$a {
    /** Lf2/L; */
    public Object e;
    /** Ls1/d; */
    public Object i;

    /** <init>(Lf2/L;Ls1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.L$z$a$a) self).e = arg1;
        ((api.f2.L$z$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lf2/L;Ls1/d;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.L$z$a$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lf2/L;Ls1/d;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$tab";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    iA3 = api.e.f.V5;
                    arg3 = ((api.android.view.View) arg3).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.ImageView.class);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.f2.L.t0(arg1, arg2);
                    ((api.android.widget.ImageView) arg3).setImageDrawable(arg1);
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
        o0 = ((api.f2.L$z$a$a) self).e;
        o1 = ((api.f2.L$z$a$a) self).i;
        o2 = api.f2.i0.$allocate();
        ((api.f2.i0) o2).$init(o0, o1);
        ((api.E4.e) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.e.class);
        ((api.f2.L$z$a$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
