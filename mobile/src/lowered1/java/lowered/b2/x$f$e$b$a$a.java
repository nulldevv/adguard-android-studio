package lowered.b2;

/** b2.x$f$e$b$a$a */
public final class x$f$e$b$a$a {
    /** Landroidx/activity/ComponentActivity; */
    public Object e;

    /** <init>(Landroidx/activity/ComponentActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.x$f$e$b$a$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.x$f$e$b$a$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.x$f$e$b$a$a) self).e;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o0 = ((api.android.view.View) o0).getRootView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    i0 = api.e.l.mk;
                    o0 = ((api.a5.b) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    ((api.a5.b) o0).y();
                case 2:
                    return;
            }
        }
    }
}
