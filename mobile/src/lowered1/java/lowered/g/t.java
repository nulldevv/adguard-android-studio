package lowered.g;

/** g.t */
public final class t {

    /** a(Lkotlin/jvm/internal/E;ILt7/a;Landroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.g.t.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Landroid/view/View;ILt7/a;)V */
    public static void b(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "payload";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.kotlin.jvm.internal.E.$allocate();
        ((api.kotlin.jvm.internal.E) o0).$init();
        o1 = api.g.s.$allocate();
        ((api.g.s) o1).$init(o0, arg2, arg3);
        ((api.android.view.View) arg1).setOnClickListener(o1);
        return;
    }

    /** c(Landroid/view/View;ILt7/a;ILjava/lang/Object;)V */
    public static void c(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 7;
                case 2:
                    api.g.t.b(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** d(Lkotlin/jvm/internal/E;ILt7/a;Landroid/view/View;)V */
    public static void d(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$counter";
                    api.kotlin.jvm.internal.p.g(arg1, arg4);
                    arg4 = "$payload";
                    api.kotlin.jvm.internal.p.g(arg3, arg4);
                    iA3 = ((api.kotlin.jvm.internal.E) arg1).e;
                    iA3 = iA3 + 1;
                    ((api.kotlin.jvm.internal.E) arg1).e = iA3;
                    if (iA3 < arg2) { block = 2; continue; }
                case 1:
                    ((api.t7.a) arg3).invoke();
                    arg2 = 0;
                    oA1 = null;
                    ((api.kotlin.jvm.internal.E) arg1).e = arg2;
                case 2:
                    return;
            }
        }
    }

    /** e(Landroid/view/View;III)V */
    public static void e(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.a5.h.$allocate();
        ((api.a5.h) o0).$init(arg1);
        oA1 = ((api.a5.b) o0).r(arg2);
        oA1 = bridge.Runtime.cast(oA1, api.a5.h.class);
        o0 = api.g.t$a.$allocate();
        ((api.g.t$a) o0).$init(arg1, arg4);
        arg1 = ((api.a5.e) oA1).D(arg3, o0);
        arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
        ((api.a5.b) arg1).y();
        return;
    }
}
