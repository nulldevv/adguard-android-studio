package lowered.y;

/** DnsFilteringManagerImpl.kt (y.d$r) */
public final class DnsFilteringManagerImpl$r {
    /** Ly/d; */
    public Object e;
    /** Lo1/b; */
    public Object i;

    /** <init>(Ly/d;Lo1/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.y.DnsFilteringManagerImpl$r) self).e = arg1;
        ((api.y.DnsFilteringManagerImpl$r) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.y.DnsFilteringManagerImpl$r) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y.d.c2();
                    o0 = ((api.y.DnsFilteringManagerImpl$b) o0).a();
                    o1 = ((api.y.DnsFilteringManagerImpl$r) self).e;
                    o2 = ((api.y.DnsFilteringManagerImpl$r) self).i;
                case 1:
                    try {
                        o3 = api.y.d.A5(o1);
                        i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o4 = api.f7.q.e(o2);
                        i8 = 12;
                        i9 = 0;
                        o9 = null;
                        i5 = 1;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        api.E.FlmUpdateDelegate.f(o3, o4, i5, i6, i7, i8, o9);
                        api.y.d.N6(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Error occurred while method running safe";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 4:
                    return;
            }
        }
    }
}
