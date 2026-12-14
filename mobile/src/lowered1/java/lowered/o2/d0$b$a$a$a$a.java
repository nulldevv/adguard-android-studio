package lowered.o2;

/** o2.d0$b$a$a$a$a */
public final class d0$b$a$a$a$a {
    public boolean e;
    /** Lo2/d0; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;

    /** <init>(ZLo2/d0;Ljava/lang/Boolean;Landroid/view/View;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        ((api.o2.d0$b$a$a$a$a) self).e = arg1;
        ((api.o2.d0$b$a$a$a$a) self).i = arg2;
        ((api.o2.d0$b$a$a$a$a) self).j = arg3;
        ((api.o2.d0$b$a$a$a$a) self).k = arg4;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.d0$b$a$a$a$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.d0$b$a$a$a$a) self).e;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.o2.d0$b$a$a$a$a) self).i;
                    o0 = api.o2.d0.d(o0);
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.QuitClick;
                    o2 = ((api.z.d) o2).getTitle();
                    o3 = api.z.e.QuitDialog;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o1).$init(o2, o3);
                    ((api.J3.t) o0).c(o1);
                    o0 = ((api.o2.d0$b$a$a$a$a) self).j;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.o2.d0$b$a$a$a$a) self).i;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.o2.d0.f(o1);
                    i0 = i0 ^ 1;
                    ((api.j1.c) o1).a7(i0);
                case 3:
                    o0 = ((api.o2.d0$b$a$a$a$a) self).i;
                    o0 = api.o2.d0.c(o0);
                    o1 = ((api.o2.d0$b$a$a$a$a) self).k;
                    o1 = ((api.android.view.View) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getApplicationContext();
                    o2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    ((api.h.a) o0).a(o1);
                    return;
            }
        }
    }
}
