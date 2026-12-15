package lowered.com.adguard.mobile.multikit.common.telemetry;

/** TelemetryAssistant.kt (com.adguard.mobile.multikit.common.telemetry.a) */
public final class TelemetryAssistant {
    /** Le7/g; */
    public Object bus;
    /** LJ3/k; */
    public Object currentRefererPage;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Ljava/lang/Object; */
    public Object sync;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.a$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.telemetry.a$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).bus = o0;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$a.e;
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).currentRefererPage = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).subscriptions = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).sync = o0;
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/telemetry/a;Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) arg1).e(arg2);
        return;
    }

    /** b()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).currentRefererPage;
                        o1 = ((api.J3.EventRefPage) o1).getTitle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).subscriptions;
        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).getBus();
        o6 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$c) o6).$init(self);
        o2 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V */
    public static void e(Object self, Object event) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        event = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b) event).a();
                        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant) self).currentRefererPage = event;
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    event = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }
}
