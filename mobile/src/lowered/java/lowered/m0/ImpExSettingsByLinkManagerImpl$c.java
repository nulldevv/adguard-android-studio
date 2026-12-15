package lowered.m0;

/** ImpExSettingsByLinkManagerImpl.kt (m0.c$c) */
public final class ImpExSettingsByLinkManagerImpl$c {
    /** Lm0/c; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(Lm0/c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).e = arg1;
        ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).i = arg2;
        ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).e;
                        o1 = ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).i;
                        o0 = ((api.m0.ImpExSettingsByLinkManagerImpl) o0).d(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o1 = ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).e;
                    o1 = api.m0.ImpExSettingsByLinkManagerImpl.f(o1);
                    o1 = ((api.m3.Threading) o1).getMain();
                    o2 = api.m0.ImpExSettingsByLinkManagerImpl$c$a.$allocate();
                    o3 = ((api.m0.ImpExSettingsByLinkManagerImpl$c) self).j;
                    ((api.m0.ImpExSettingsByLinkManagerImpl$c$a) o2).$init(o3, o0);
                    api.m3.SerialWorkExecutor$M.a(o1, o2);
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = api.m0.ImpExSettingsByLinkManagerImpl.e();
                    o2 = "Failed to generate the settings export link";
                    ((api.C3.Logger) o1).error(o2, o0);
                    return;
            }
        }
    }
}
