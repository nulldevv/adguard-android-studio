package lowered.f2;

/** f2.L$x$a$a */
public final class L$x$a$a {
    /** Lf2/L; */
    public Object e;
    public int i;
    public int j;

    /** <init>(Lf2/L;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.f2.L$x$a$a) self).e = arg1;
        ((api.f2.L$x$a$a) self).i = arg2;
        ((api.f2.L$x$a$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.f2.L$x$a$a) self).e;
                    arg1 = ((api.f2.l) arg1).I();
                    iA1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).Q();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.f2.L$x$a$a) self).i;
                case 2:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 4; continue;
                case 3:
                    iA1 = ((api.f2.L$x$a$a) self).j;
                    block = 2; continue;
                case 4:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        arg1 = ((api.f2.L$x$a$a) self).a(arg1);
        return arg1;
    }
}
