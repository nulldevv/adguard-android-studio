package lowered.g;

/** g.t$a */
public final class t$a {
    /** Landroid/view/View; */
    public Object e;
    public int i;

    /** <init>(Landroid/view/View;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.g.t$a) self).e = arg1;
        ((api.g.t$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        arg1 = api.g5.k.a;
                        o0 = ((api.g.t$a) self).e;
                        o0 = ((api.android.view.View) o0).getContext();
                        o1 = "getContext(...)";
                        api.kotlin.jvm.internal.p.f(o0, o1);
                        ((api.g5.k) arg1).z(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.a5.h.$allocate();
                    o0 = ((api.g.t$a) self).e;
                    ((api.a5.h) arg1).$init(o0);
                    i0 = ((api.g.t$a) self).i;
                    arg1 = ((api.a5.b) arg1).r(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 4:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.g.t$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
