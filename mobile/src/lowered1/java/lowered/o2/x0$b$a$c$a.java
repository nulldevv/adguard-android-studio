package lowered.o2;

/** o2.x0$b$a$c$a */
public final class x0$b$a$c$a {
    /** Lo2/x0; */
    public Object e;
    public int i;
    /** Lp1/d; */
    public Object j;
    /** Lo2/z0; */
    public Object k;

    /** <init>(Lo2/x0;ILp1/d;Lo2/z0;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.x0$b$a$c$a) self).e = arg1;
        ((api.o2.x0$b$a$c$a) self).i = arg2;
        ((api.o2.x0$b$a$c$a) self).j = arg3;
        ((api.o2.x0$b$a$c$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.x0$b$a$c$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.o2.x0$b$a$c$a) self).e;
                        o0 = api.o2.x0.c(o0);
                        i1 = ((api.o2.x0$b$a$c$a) self).i;
                        o1 = api.java.lang.Integer.valueOf(i1);
                        o1 = api.f7.q.e(o1);
                        ((api.com.adguard.android.management.filtering.a) o0).L9(o1);
                        o0 = ((api.o2.x0$b$a$c$a) self).e;
                        o0 = api.o2.x0.c(o0);
                        o1 = ((api.o2.x0$b$a$c$a) self).j;
                        i2 = 1;
                        ((api.com.adguard.android.management.filtering.a) o0).Y9(o1, i2);
                        o0 = ((api.o2.x0$b$a$c$a) self).e;
                        o0 = api.o2.x0.i(o0);
                        o0 = ((api.m3.N) o0).a();
                        o1 = api.o2.x0$b$a$c$a$a.$allocate();
                        i2 = ((api.o2.x0$b$a$c$a) self).i;
                        o3 = ((api.o2.x0$b$a$c$a) self).k;
                        ((api.o2.x0$b$a$c$a$a) o1).$init(i2, o3);
                        api.m3.M.a(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.o2.x0$b$a$c$a) self).e;
                    o1 = api.o2.x0.i(o1);
                    o1 = ((api.m3.N) o1).a();
                    o2 = api.o2.x0$b$a$c$a$b.$allocate();
                    i3 = ((api.o2.x0$b$a$c$a) self).i;
                    o4 = ((api.o2.x0$b$a$c$a) self).k;
                    ((api.o2.x0$b$a$c$a$b) o2).$init(o0, i3, o4);
                    api.m3.M.a(o1, o2);
                case 3:
                    return;
            }
        }
    }
}
