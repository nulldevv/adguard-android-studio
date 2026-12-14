package lowered.b2;

/** b2.x$h$b$a */
public final class x$h$b$a {
    /** Landroid/app/Activity; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Landroid/app/Activity;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.x$h$b$a) self).e = arg1;
        ((api.b2.x$h$b$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Landroid/app/Activity;Landroid/view/View;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.b2.x$h$b$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Landroid/app/Activity;Landroid/view/View;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$view";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                case 1:
                    try {
                        arg4 = api.g5.k.a;
                        ((api.g5.k) arg4).z(arg1);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.a5.h.$allocate();
                    ((api.a5.h) arg1).$init(arg2);
                    iA1 = api.e.l.nk;
                    arg1 = ((api.a5.b) arg1).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 4:
                    ((api.y4.d) arg3).dismiss();
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.D4.e) arg1).d();
        i1 = api.e.l.Nj;
        ((api.i5.d) o0).h(i1);
        o0 = ((api.b2.x$h$b$a) self).e;
        o1 = ((api.b2.x$h$b$a) self).i;
        o2 = api.b2.j0.$allocate();
        ((api.b2.j0) o2).$init(o0, o1);
        ((api.D4.e) arg1).e(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.e.class);
        ((api.b2.x$h$b$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
