package lowered.G3;

/** G3.d$c$b */
public final class d$c$b {
    /** Landroid/app/Activity; */
    public Object e;
    /** Landroid/content/Intent; */
    public Object i;
    /** Lp2/e; */
    public Object j;
    public long k;

    /** <init>(Landroid/app/Activity;Landroid/content/Intent;Lp2/e;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        int iA1 = 0;
        ((api.G3.d$c$b) self).e = arg1;
        ((api.G3.d$c$b) self).i = arg2;
        ((api.G3.d$c$b) self).j = arg3;
        ((api.G3.d$c$b) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G3.d$c$b) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.G3.d$c$b) self).e;
                        o1 = ((api.G3.d$c$b) self).i;
                        i2 = 0;
                        o2 = null;
                        ((api.android.app.Activity) o0).startActivity(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.G3.d.a();
                    o2 = "Failed to execute the \'startActivity\' function";
                    ((api.F2.n) o1).error(o2, o0);
                    o0 = ((api.G3.d$c$b) self).j;
                    o1 = api.H3.a.$allocate();
                    l2 = ((api.G3.d$c$b) self).k;
                    ((api.H3.a) o1).$init(l2);
                    o2 = api.H3.a.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    ((api.p2.e) o0).b(o2, o1);
                case 3:
                    return;
            }
        }
    }
}
