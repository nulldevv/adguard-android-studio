package s2;

/** StoryPage.kt */
public final class t$a {
    private t$a() {}

    public static J3.k a(s2.t item) {
        J3.k item2 = item.d();
        if (item2 != null) {
            return item2;
        }
        com.adguard.mobile.multikit.common.telemetry.a$a item3 = com.adguard.mobile.multikit.common.telemetry.a$a.e;
        return item3;
    }

    public static void b(s2.t item, M5.a item2, J3.k item3) {
        kotlin.jvm.internal.p.g((Object) item2, "$receiver");
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) item, item2, item3);
    }

    public static void c(s2.t item, androidx.lifecycle.LifecycleOwner lifecycleOwner, m3.e bus, J3.k item2) {
        kotlin.jvm.internal.p.g((Object) lifecycleOwner, "$receiver");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) item, lifecycleOwner, bus, item2);
    }
}
