package lowered.w;

/** DnsFilteringManagerImpl.kt (w.c$g) */
public final class DnsFilteringManagerImpl$g {
    /** Lw/c; */
    public Object e;
    /** Lg1/b; */
    public Object i;

    /** <init>(Lw/c;Lg1/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.w.DnsFilteringManagerImpl$g) self).e = arg1;
        ((api.w.DnsFilteringManagerImpl$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.w.DnsFilteringManagerImpl$g) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = api.w.c.T1();
                    o0 = ((api.w.DnsFilteringManagerImpl$b) o0).a();
                    o1 = ((api.w.DnsFilteringManagerImpl$g) self).e;
                    o2 = ((api.w.DnsFilteringManagerImpl$g) self).i;
                case 1:
                    try {
                        o3 = api.w.c.W1(o1);
                        i2 = ((api.g1.DnsFilterWithMeta) o2).b();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o4 = api.n6.q.e(o2);
                        i8 = 12;
                        i9 = 0;
                        o9 = null;
                        i5 = 1;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        api.C.FlmUpdateDelegate.f(o3, o4, i5, i6, i7, i8, o9);
                        api.w.c.Y1(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Error occurred while method running safe";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 4:
                    return;
            }
        }
    }
}
