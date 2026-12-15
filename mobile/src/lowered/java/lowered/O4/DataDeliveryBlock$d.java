package lowered.O4;

/** DataDeliveryBlock.kt (O4.a$d) */
public final class DataDeliveryBlock$d {
    /** LO4/a; */
    public Object e;
    public boolean i;

    /** <init>(LO4/a;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.O4.DataDeliveryBlock$d) self).e = arg1;
        ((api.O4.DataDeliveryBlock$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.DataDeliveryBlock$d) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O4.DataDeliveryBlock$d) self).e;
                    i1 = ((api.O4.DataDeliveryBlock$d) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.O4.DataDeliveryBlock.e(o0);
                        ((api.j3.CacheBox) o2).g();
                        o2 = api.O4.DataDeliveryBlock.d(o0);
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        api.O4.DataDeliveryBlock.g(o0, o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        o1 = api.O4.DataDeliveryBlock.c();
                        o3 = "Primary entities don\'t exist for the \'Get Primary\' strategy";
                        ((api.C3.AsyncLoggerDecorator) o1).n(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
