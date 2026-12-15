package lowered.M3;

/** DataDeliveryBlock.kt (M3.a$e) */
public final class DataDeliveryBlock$e {
    /** LM3/a; */
    public Object e;
    public boolean i;

    /** <init>(LM3/a;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.M3.DataDeliveryBlock$e) self).e = arg1;
        ((api.M3.DataDeliveryBlock$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M3.DataDeliveryBlock$e) self).invoke();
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
                    o0 = ((api.M3.DataDeliveryBlock$e) self).e;
                    i1 = ((api.M3.DataDeliveryBlock$e) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.M3.DataDeliveryBlock.b(o0);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.M3.DataDeliveryBlock.f(o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (o2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.M3.DataDeliveryBlock.a(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (o2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        o1 = api.M3.DataDeliveryBlock.c();
                        o3 = "Primary entities don\'t exist for the \'Get Actual\' strategy";
                        ((api.F2.AsyncLoggerDecorator) o1).l(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
