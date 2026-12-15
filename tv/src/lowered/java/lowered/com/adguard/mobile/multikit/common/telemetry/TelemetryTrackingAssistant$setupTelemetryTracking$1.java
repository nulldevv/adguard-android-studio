package lowered.com.adguard.mobile.multikit.common.telemetry;

/** TelemetryTrackingAssistant.kt (com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1) */
public final class TelemetryTrackingAssistant$setupTelemetryTracking$1 {
    /** Lp2/e; */
    public Object e;
    /** LM2/j; */
    public Object i;

    /** onDestroy(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onDestroy(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
        owner = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1) self).e;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b.$allocate();
        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1) self).i;
        ((api.java.lang.Object) o1).$getClass();
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b) o0).$init(o1);
        o1 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.p2.Bus) owner).b(o1, o0);
        return;
    }

    /** onResume(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void onResume(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
        owner = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1) self).e;
        o0 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b.$allocate();
        o1 = ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1) self).i;
        ((api.java.lang.Object) o1).$getClass();
        ((api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b) o0).$init(o1);
        o1 = api.com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.p2.Bus) owner).b(o1, o0);
        return;
    }
}
