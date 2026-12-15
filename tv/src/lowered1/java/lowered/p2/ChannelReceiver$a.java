package lowered.p2;

/** ChannelReceiver.kt (p2.h$a) */
public final class ChannelReceiver$a {
    /** Lp2/j; */
    public Object e;
    /** Lp2/h; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lkotlin/jvm/internal/D; */
    public Object k;

    /** <init>(Lp2/j;Lp2/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.p2.ChannelReceiver$a) self).e = arg1;
        ((api.p2.ChannelReceiver$a) self).i = arg2;
        ((api.p2.ChannelReceiver$a) self).j = arg3;
        ((api.p2.ChannelReceiver$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.p2.ChannelReceiver$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.p2.ChannelReceiver$a) self).e;
                    i0 = ((api.p2.CountDownLatch) o0).d();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p2.ChannelReceiver$a) self).i;
                    o1 = ((api.p2.ChannelReceiver$a) self).j;
                    o2 = ((api.p2.ChannelReceiver$a) self).k;
                    o3 = ((api.p2.ChannelReceiver$a) self).e;
                    bridge.Runtime.lock(o0);
                    if (o1 == null) { block = 9; continue; }
                case 3:
                    try {
                        i4 = ((api.kotlin.jvm.internal.Ref$D) o2).e;
                        if (i4 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = 1;
                        ((api.kotlin.jvm.internal.Ref$D) o2).e = i4;
                        arg1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.p2.CountDownLatch) o3).c();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                        i1 = ((api.java.lang.Boolean) o1).booleanValue();
                        if (i1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        api.p2.ChannelReceiver.a(o0, arg1);
                        ((api.p2.CountDownLatch) o3).c();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        api.p2.ChannelReceiver.a(o0, arg1);
                        ((api.p2.CountDownLatch) o3).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
