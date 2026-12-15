package lowered.m3;

/** ChannelReceiver.kt (m3.i$b) */
public final class ChannelReceiver$b {
    /** Lt7/a; */
    public Object e;
    /** Lm3/i; */
    public Object i;

    /** <init>(Lt7/a;Lm3/i;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.m3.ChannelReceiver$b) self).e = arg1;
        ((api.m3.ChannelReceiver$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.m3.ChannelReceiver$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.m3.ChannelReceiver$b) self).e;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        ((api.t7.Functions$a) o0).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.m3.ChannelReceiver$b) self).i;
                    api.m3.ChannelReceiver.b(o1, o0);
                case 4:
                    return;
            }
        }
    }
}
